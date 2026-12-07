package tn.esprit.nomprenomclasse3.activitemaven.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Etudiant;
import tn.esprit.nomprenomclasse3.activitemaven.repository.IEtudiantRepository;

import java.util.*;

@RestController
@CrossOrigin(origins = "${app.cors.allowed-origins:http://localhost}")
public class HomeController {

    @Autowired
    private IEtudiantRepository etudiantRepository;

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

    @GetMapping("/api/etudiants")
    public List<Etudiant> getAllEtudiants() {
        return etudiantRepository.findAll();
    }

    @PostMapping("/api/etudiants")
    public Etudiant addEtudiant(@RequestBody Etudiant etudiant) {
        return etudiantRepository.save(etudiant);
    }

    @DeleteMapping("/api/etudiants/{id}")
    public void deleteEtudiant(@PathVariable Long id) {
        etudiantRepository.deleteById(id);
    }
}
