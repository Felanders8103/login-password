package ru.netology.loginpassword.controller;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.Metrics;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StatusController {
    private final Counter requestCounter = Counter.builder("my.requests.total")
            .register(Metrics.globalRegistry);

    @GetMapping("/200")
    public ResponseEntity<String> ok() {
        requestCounter.increment();
        return ResponseEntity.ok("OK");
    }

    @GetMapping("/404")
    public ResponseEntity<String> notFound() {
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/500")
    public ResponseEntity<String> internalError() {
        return ResponseEntity.internalServerError().build();
    }
}
