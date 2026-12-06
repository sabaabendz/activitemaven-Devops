package tn.esprit.nomprenomclasse3.activitemaven.services.impl;

import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Vehicule;
import tn.esprit.nomprenomclasse3.activitemaven.repository.IVehiculeRepository;

import java.util.Optional;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class VehiculeServiceImplTest {

    @Mock
    private IVehiculeRepository repository;

    @InjectMocks
    private VehiculeServiceImpl service;

    @Test
    void getById_found() {
        Vehicule vehicule = new Vehicule();
        vehicule.setIdVehicule(1L);
        when(repository.findById(1L)).thenReturn(Optional.of(vehicule));

        Vehicule result = service.getById(1L);

        assertEquals(1L, result.getIdVehicule());
    }
        @Test
    void getById_notFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> service.getById(99L));
    }
            @Test
    void add_savesAndReturns() {
        Vehicule vehicule = new Vehicule();
        vehicule.setIdVehicule(1L);
        when(repository.save(vehicule)).thenReturn(vehicule);

        Vehicule result = service.add(vehicule);

        assertEquals(1L, result.getIdVehicule());
        verify(repository).save(vehicule);
    }
        @Test
    void update_withoutId_throws() {
        Vehicule vehicule = new Vehicule();

        assertThrows(IllegalArgumentException.class, () -> service.update(vehicule));
        verify(repository, never()).save(any());
    }

    @Test
    void update_notFound_throws() {
        Vehicule vehicule = new Vehicule();
        vehicule.setIdVehicule(5L);
        when(repository.existsById(5L)).thenReturn(false);

        assertThrows(EntityNotFoundException.class, () -> service.update(vehicule));
        verify(repository, never()).save(any());
    }
        @Test
    void update_ok_saves() {
        Vehicule vehicule = new Vehicule();
        vehicule.setIdVehicule(5L);
        when(repository.existsById(5L)).thenReturn(true);
        when(repository.save(vehicule)).thenReturn(vehicule);

        Vehicule result = service.update(vehicule);

        assertEquals(5L, result.getIdVehicule());
        verify(repository).save(vehicule);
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
        when(repository.findAll()).thenReturn(List.of(new Vehicule(), new Vehicule()));

        List<Vehicule> result = service.findAll();

        assertEquals(2, result.size());
    }
}