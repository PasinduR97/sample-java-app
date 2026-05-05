package com.example.javaweb;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
public class WebController {

    @GetMapping("/api/message")
    public Map<String, Object> getMessage() {
        return Map.of(
                "application", "Java Spring Boot Web App",
                "message", "Application is running successfully on OpenShift",
                "time", LocalDateTime.now().toString()
        );
    }

    @GetMapping("/api/health")
    public Map<String, String> health() {
        return Map.of("status", "UP");
    }
}
