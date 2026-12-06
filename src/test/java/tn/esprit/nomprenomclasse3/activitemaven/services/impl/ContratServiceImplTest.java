package tn.esprit.nomprenomclasse3.activitemaven.services.impl;

import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Contrat;
import tn.esprit.nomprenomclasse3.activitemaven.repository.IContratRepository;

import java.util.Optional;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ContratServiceImplTest {

    @Mock
    private IContratRepository repository;

    
    @InjectMocks
    private ContratServiceImpl service;

    @Test
    void getById_found() {
        Contrat Contrat = new Contrat();
        Contrat.setIdContrat(1L);
        when(repository.findById(1L)).thenReturn(Optional.of(Contrat));

        Contrat result = service.getById(1L);

        assertEquals(1L, result.getIdContrat());
    }
        @Test
    void getById_notFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> service.getById(99L));
    }
            @Test
    void add_savesAndReturns() {
        Contrat Contrat = new Contrat();
        Contrat.setIdContrat(1L);
        when(repository.save(Contrat)).thenReturn(Contrat);

        Contrat result = service.add(Contrat);

        assertEquals(1L, result.getIdContrat());
        verify(repository).save(Contrat);
    }
        @Test
    void update_withoutId_throws() {
        Contrat Contrat = new Contrat();

        assertThrows(IllegalArgumentException.class, () -> service.update(Contrat));
        verify(repository, never()).save(any());
    }

    @Test
    void update_notFound_throws() {
        Contrat Contrat = new Contrat();
        Contrat.setIdContrat(5L);
        when(repository.existsById(5L)).thenReturn(false);

        assertThrows(EntityNotFoundException.class, () -> service.update(Contrat));
        verify(repository, never()).save(any());
    }
        @Test
    void update_ok_saves() {
        Contrat Contrat = new Contrat();
        Contrat.setIdContrat(5L);
        when(repository.existsById(5L)).thenReturn(true);
        when(repository.save(Contrat)).thenReturn(Contrat);

        Contrat result = service.update(Contrat);

        assertEquals(5L, result.getIdContrat());
        verify(repository).save(Contrat);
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
        when(repository.findAll()).thenReturn(List.of(new Contrat(), new Contrat()));

        List<Contrat> result = service.findAll();

        assertEquals(2, result.size());
    }
}