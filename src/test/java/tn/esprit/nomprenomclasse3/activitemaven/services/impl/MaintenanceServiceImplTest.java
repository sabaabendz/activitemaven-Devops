package tn.esprit.nomprenomclasse3.activitemaven.services.impl;

import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Maintenance;
import tn.esprit.nomprenomclasse3.activitemaven.repository.IMaintenanceRepository;

import java.util.Optional;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MaintenanceServiceImplTest {

    @Mock
    private IMaintenanceRepository repository;

    @InjectMocks
    private MaintenanceServiceImpl service;

    @Test
    void getById_found() {
        Maintenance maintenance = new Maintenance();
        maintenance.setIdMaintenance(1L);
        when(repository.findById(1L)).thenReturn(Optional.of(maintenance));

        Maintenance result = service.getById(1L);

        assertEquals(1L, result.getIdMaintenance());
    }
        @Test
    void getById_notFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> service.getById(99L));
    }
            @Test
    void add_savesAndReturns() {
        Maintenance maintenance = new Maintenance();
        maintenance.setIdMaintenance(1L);
        when(repository.save(maintenance)).thenReturn(maintenance);

        Maintenance result = service.add(maintenance);

        assertEquals(1L, result.getIdMaintenance());
        verify(repository).save(maintenance);
    }
        @Test
    void update_withoutId_throws() {
        Maintenance maintenance = new Maintenance();

        assertThrows(IllegalArgumentException.class, () -> service.update(maintenance));
        verify(repository, never()).save(any());
    }

    @Test
    void update_notFound_throws() {
        Maintenance maintenance = new Maintenance();
        maintenance.setIdMaintenance(5L);
        when(repository.existsById(5L)).thenReturn(false);

        assertThrows(EntityNotFoundException.class, () -> service.update(maintenance));
        verify(repository, never()).save(any());
    }
        @Test
    void update_ok_saves() {
        Maintenance maintenance = new Maintenance();
        maintenance.setIdMaintenance(5L);
        when(repository.existsById(5L)).thenReturn(true);
        when(repository.save(maintenance)).thenReturn(maintenance);

        Maintenance result = service.update(maintenance);

        assertEquals(5L, result.getIdMaintenance());
        verify(repository).save(maintenance);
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
        when(repository.findAll()).thenReturn(List.of(new Maintenance(), new Maintenance()));

        List<Maintenance> result = service.findAll();

        assertEquals(2, result.size());
    }
}