package tn.esprit.nomprenomclasse3.activitemaven.services.impl;

import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Paiement;
import tn.esprit.nomprenomclasse3.activitemaven.repository.IPaiementRepository;

import java.util.Optional;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PaiementServiceImplTest {

    @Mock
    private IPaiementRepository repository;

    @InjectMocks
    private PaiementServiceImpl service;

    @Test
    void getById_found() {
        Paiement paiement = new Paiement();
        paiement.setIdPaiement(1L);
        when(repository.findById(1L)).thenReturn(Optional.of(paiement));

        Paiement result = service.getById(1L);

        assertEquals(1L, result.getIdPaiement());
    }
        @Test
    void getById_notFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> service.getById(99L));
    }
            @Test
    void add_savesAndReturns() {
        Paiement paiement = new Paiement();
        paiement.setIdPaiement(1L);
        when(repository.save(paiement)).thenReturn(paiement);

        Paiement result = service.add(paiement);

        assertEquals(1L, result.getIdPaiement());
        verify(repository).save(paiement);
    }
        @Test
    void update_withoutId_throws() {
        Paiement paiement = new Paiement();

        assertThrows(IllegalArgumentException.class, () -> service.update(paiement));
        verify(repository, never()).save(any());
    }

    @Test
    void update_notFound_throws() {
        Paiement paiement = new Paiement();
        paiement.setIdPaiement(5L);
        when(repository.existsById(5L)).thenReturn(false);

        assertThrows(EntityNotFoundException.class, () -> service.update(paiement));
        verify(repository, never()).save(any());
    }
        @Test
    void update_ok_saves() {
        Paiement paiement = new Paiement();
        paiement.setIdPaiement(5L);
        when(repository.existsById(5L)).thenReturn(true);
        when(repository.save(paiement)).thenReturn(paiement);

        Paiement result = service.update(paiement);

        assertEquals(5L, result.getIdPaiement());
        verify(repository).save(paiement);
    }

    @Test
    void deleteById_notFound_throws() {
        when(repository.existsById(7L)).thenReturn(false);

        assertThrows(EntityNotFoundException.class, () -> service.deleteById(7L));
        verify(repository, never()).deleteById(any());
    }

    @Test
    void deleteById_ok_deletes() {
        when(repository.existsById(7L)).thenReturn(true);

        service.deleteById(7L);

        verify(repository).deleteById(7L);
    }

    @Test
    void findAll_returnsList() {
        when(repository.findAll()).thenReturn(List.of(new Paiement(), new Paiement()));

        List<Paiement> result = service.findAll();

        assertEquals(2, result.size());
    }
}