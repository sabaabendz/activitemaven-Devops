package tn.esprit.nomprenomclasse3.activitemaven.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/")
    public String home() {
        return "🚀 Backend Spring Boot opérationnel et connecté à la base de données MySQL !";
    }

    @GetMapping("/api/status")
    public String status() {
        return "Backend Spring Boot en ligne";
    }

    @PostMapping("/test")
    public String test() {
        return "Connexion réussie !";
    }
}
