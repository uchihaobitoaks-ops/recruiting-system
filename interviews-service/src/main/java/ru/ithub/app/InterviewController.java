package ru.ithub.app;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
public class InterviewController {

    private final InterviewRepository repository;

    public InterviewController(InterviewRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of(
                "status", "ok",
                "service", "interviews-service"
        );
    }

    @GetMapping("/interviews")
    public List<Interview> getAll() {
        return repository.findAll();
    }

    @GetMapping("/interviews/{id}")
    public ResponseEntity<Interview> getById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/interviews/candidate/{candidateId}")
    public List<Interview> getByCandidate(
            @PathVariable Long candidateId) {
        return repository.findByCandidateId(candidateId);
    }

    @PostMapping("/interviews")
    public ResponseEntity<Interview> create(
            @Valid @RequestBody Interview interview) {

        Interview saved = repository.save(interview);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(saved);
    }

    @PutMapping("/interviews/{id}")
    public ResponseEntity<Interview> update(
            @PathVariable Long id,
            @Valid @RequestBody Interview updated) {

        return repository.findById(id)
                .map(existing -> {
                    existing.setCandidateId(updated.getCandidateId());
                    existing.setScheduledAt(updated.getScheduledAt());
                    existing.setInterviewer(updated.getInterviewer());
                    existing.setStatus(updated.getStatus());
                    existing.setNotes(updated.getNotes());

                    return ResponseEntity.ok(repository.save(existing));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/interviews/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
