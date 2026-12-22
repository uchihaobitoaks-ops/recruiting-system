package ru.ithub.app;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping
public class CandidateController {

    private final CandidateRepository repository;

    public CandidateController(CandidateRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of(
                "status", "ok",
                "service", "candidates-service"
        );
    }

    @GetMapping("/candidates")
    public List<Candidate> all() {
        return repository.findAll();
    }

    @GetMapping("/candidates/{id}")
    public ResponseEntity<Candidate> getById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/candidates")
    public ResponseEntity<?> create(@Valid @RequestBody Candidate candidate) {
        if (repository.findByEmail(candidate.getEmail()).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("error", "Email already exists"));
        }

        candidate.setId(null);
        Candidate saved = repository.save(candidate);

        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/candidates/{id}")
    public ResponseEntity<?> update(
            @PathVariable Long id,
            @Valid @RequestBody Candidate updated) {

        return repository.findById(id)
                .map(existing -> {
                    repository.findByEmail(updated.getEmail())
                            .filter(other -> !other.getId().equals(id))
                            .ifPresent(other -> {
                                throw new IllegalArgumentException(
                                        "Email already exists"
                                );
                            });

                    existing.setFirstName(updated.getFirstName());
                    existing.setLastName(updated.getLastName());
                    existing.setEmail(updated.getEmail());
                    existing.setPhone(updated.getPhone());
                    existing.setPosition(updated.getPosition());

                    return ResponseEntity.ok(repository.save(existing));
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/candidates/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
