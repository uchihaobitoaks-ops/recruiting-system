
package ru.ithub.app;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NotifyController {

    private static final Logger log =
            LoggerFactory.getLogger(NotifyController.class);

    private final List<String> messages = new CopyOnWriteArrayList<>();

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of(
                "status", "ok",
                "service", "notify-service"
        );
    }

    @PostMapping("/notify")
    public ResponseEntity<Map<String, Object>> send(
            @RequestBody Map<String, String> body) {

        String text = body.getOrDefault("message", "").trim();

        if (text.isEmpty()) {
            return ResponseEntity.badRequest().body(
                    Map.of("error", "Message cannot be empty")
            );
        }

        messages.add(LocalDateTime.now() + " " + text);

        log.info("УВЕДОМЛЕНИЕ для сервиса: {}", text);

        return ResponseEntity.accepted().body(
                Map.of(
                        "status", "sent",
                        "total", messages.size()
                )
        );
    }

    @GetMapping("/notifications")
    public List<String> all() {
        return messages;
    }
}
