package tn.esprit.nomprenomclasse3.activitemaven.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@CrossOrigin(origins = "*")
public class HomeController {

    @GetMapping("/")
    public Map<String, Object> home() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "SUCCESS");
        response.put("service", "Spring Boot Backend API");
        response.put("database", "MySQL 8.0 Connected");
        response.put("message", "Bienvenue sur l'API de l'Atelier DevOps !");
        response.put("timestamp", new Date());
        return response;
    }

    @GetMapping("/api/status")
    public ResponseEntity<Map<String, String>> status() {
        Map<String, String> status = new HashMap<>();
        status.put("backend", "UP");
        status.put("database", "UP");
        status.put("orchestration", "Docker Compose");
        return ResponseEntity.ok(status);
    }
}
