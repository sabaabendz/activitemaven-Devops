package tn.esprit.nomprenomclasse3.activitemaven.controller;

import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class RestExceptionHandlerTest {

    private final RestExceptionHandler handler = new RestExceptionHandler();

    @Test
    void handleNotFound_returns404() {
        ResponseEntity<Map<String, String>> response =
                handler.handleNotFound(new EntityNotFoundException("introuvable"));

        assertEquals(404, response.getStatusCode().value());
        assertEquals("introuvable", response.getBody().get("error"));
    }

    @Test
    void handleBadRequest_returns400() {
        ResponseEntity<Map<String, String>> response =
                handler.handleBadRequest(new IllegalArgumentException("id manquant"));

        assertEquals(400, response.getStatusCode().value());
        assertEquals("id manquant", response.getBody().get("error"));
    }
}