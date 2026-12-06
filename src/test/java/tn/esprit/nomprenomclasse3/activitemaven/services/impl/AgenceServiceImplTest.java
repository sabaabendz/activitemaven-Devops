package tn.esprit.nomprenomclasse3.activitemaven.services.impl;

import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Agence;
import tn.esprit.nomprenomclasse3.activitemaven.repository.IAgenceRepository;

import java.util.Optional;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AgenceServiceImplTest {

    @Mock
    private IAgenceRepository repository;

    @InjectMocks
    private AgenceServiceImpl service;

    @Test
    void getById_found() {
        Agence agence = new Agence();
        agence.setIdAgence(1L);
        when(repository.findById(1L)).thenReturn(Optional.of(agence));

        Agence result = service.getById(1L);

        assertEquals(1L, result.getIdAgence());
    }
        @Test
    void getById_notFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> service.getById(99L));
    }
            @Test
    void add_savesAndReturns() {
        Agence agence = new Agence();
        agence.setIdAgence(1L);
        when(repository.save(agence)).thenReturn(agence);

        Agence result = service.add(agence);

        assertEquals(1L, result.getIdAgence());
        verify(repository).save(agence);
    }
        @Test
    void update_withoutId_throws() {
        Agence agence = new Agence();

        assertThrows(IllegalArgumentException.class, () -> service.update(agence));
        verify(repository, never()).save(any());
    }

    @Test
    void update_notFound_throws() {
        Agence agence = new Agence();
        agence.setIdAgence(5L);
        when(repository.existsById(5L)).thenReturn(false);

        assertThrows(EntityNotFoundException.class, () -> service.update(agence));
        verify(repository, never()).save(any());
    }
        @Test
    void update_ok_saves() {
        Agence agence = new Agence();
        agence.setIdAgence(5L);
        when(repository.existsById(5L)).thenReturn(true);
        when(repository.save(agence)).thenReturn(agence);

        Agence result = service.update(agence);

        assertEquals(5L, result.getIdAgence());
        verify(repository).save(agence);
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
        when(repository.findAll()).thenReturn(List.of(new Agence(), new Agence()));

        List<Agence> result = service.findAll();

        assertEquals(2, result.size());
    }
}