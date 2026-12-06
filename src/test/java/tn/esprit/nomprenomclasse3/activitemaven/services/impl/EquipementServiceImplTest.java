package tn.esprit.nomprenomclasse3.activitemaven.services.impl;

import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Equipement;
import tn.esprit.nomprenomclasse3.activitemaven.repository.IEquipementRepository;

import java.util.Optional;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipementServiceImplTest {

    @Mock
    private IEquipementRepository repository;

    @InjectMocks
    private EquipementServiceImpl service;

    @Test
    void getById_found() {
        Equipement equipement = new Equipement();
        equipement.setIdEquipement(1L);
        when(repository.findById(1L)).thenReturn(Optional.of(equipement));

        Equipement result = service.getById(1L);

        assertEquals(1L, result.getIdEquipement());
    }
        @Test
    void getById_notFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> service.getById(99L));
    }
            @Test
    void add_savesAndReturns() {
        Equipement equipement = new Equipement();
        equipement.setIdEquipement(1L);
        when(repository.save(equipement)).thenReturn(equipement);

        Equipement result = service.add(equipement);

        assertEquals(1L, result.getIdEquipement());
        verify(repository).save(equipement);
    }
        @Test
    void update_withoutId_throws() {
        Equipement equipement = new Equipement();

        assertThrows(IllegalArgumentException.class, () -> service.update(equipement));
        verify(repository, never()).save(any());
    }

    @Test
    void update_notFound_throws() {
        Equipement equipement = new Equipement();
        equipement.setIdEquipement(5L);
        when(repository.existsById(5L)).thenReturn(false);

        assertThrows(EntityNotFoundException.class, () -> service.update(equipement));
        verify(repository, never()).save(any());
    }
        @Test
    void update_ok_saves() {
        Equipement equipement = new Equipement();
        equipement.setIdEquipement(5L);
        when(repository.existsById(5L)).thenReturn(true);
        when(repository.save(equipement)).thenReturn(equipement);

        Equipement result = service.update(equipement);

        assertEquals(5L, result.getIdEquipement());
        verify(repository).save(equipement);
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
        when(repository.findAll()).thenReturn(List.of(new Equipement(), new Equipement()));

        List<Equipement> result = service.findAll();

        assertEquals(2, result.size());
    }
}