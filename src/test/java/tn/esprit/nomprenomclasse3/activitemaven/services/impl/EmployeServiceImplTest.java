package tn.esprit.nomprenomclasse3.activitemaven.services.impl;

import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Employe;
import tn.esprit.nomprenomclasse3.activitemaven.repository.IEmployeRepository;

import java.util.Optional;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeServiceImplTest {

    @Mock
    private IEmployeRepository repository;

    @InjectMocks
    private EmployeServiceImpl service;

    @Test
    void getById_found() {
        Employe employe = new Employe();
        employe.setIdEmploye(1L);
        when(repository.findById(1L)).thenReturn(Optional.of(employe));

        Employe result = service.getById(1L);

        assertEquals(1L, result.getIdEmploye());
    }
        @Test
    void getById_notFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> service.getById(99L));
    }
            @Test
    void add_savesAndReturns() {
        Employe employe = new Employe();
        employe.setIdEmploye(1L);
        when(repository.save(employe)).thenReturn(employe);

        Employe result = service.add(employe);

        assertEquals(1L, result.getIdEmploye());
        verify(repository).save(employe);
    }
        @Test
    void update_withoutId_throws() {
        Employe employe = new Employe();

        assertThrows(IllegalArgumentException.class, () -> service.update(employe));
        verify(repository, never()).save(any());
    }

    @Test
    void update_notFound_throws() {
        Employe employe = new Employe();
        employe.setIdEmploye(5L);
        when(repository.existsById(5L)).thenReturn(false);

        assertThrows(EntityNotFoundException.class, () -> service.update(employe));
        verify(repository, never()).save(any());
    }
        @Test
    void update_ok_saves() {
        Employe employe = new Employe();
        employe.setIdEmploye(5L);
        when(repository.existsById(5L)).thenReturn(true);
        when(repository.save(employe)).thenReturn(employe);

        Employe result = service.update(employe);

        assertEquals(5L, result.getIdEmploye());
        verify(repository).save(employe);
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
        when(repository.findAll()).thenReturn(List.of(new Employe(), new Employe()));

        List<Employe> result = service.findAll();

        assertEquals(2, result.size());
    }
}