package tn.esprit.nomprenomclasse3.activitemaven.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Maintenance;
import tn.esprit.nomprenomclasse3.activitemaven.services.IMaintenanceServices;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MaintenanceRestControllerTest {

    @Mock
    private IMaintenanceServices service;

    @InjectMocks
    private MaintenanceRestController controller;

    @Test
    void create_callsService() {
        Maintenance maintenance = new Maintenance();
        when(service.add(maintenance)).thenReturn(maintenance);

        Maintenance result = controller.create(maintenance);

        assertSame(maintenance, result);
        verify(service).add(maintenance);
    }

    @Test
    void getById_callsService() {
        Maintenance maintenance = new Maintenance();
        when(service.getById(1L)).thenReturn(maintenance);

        Maintenance result = controller.getById(1L);

        assertSame(maintenance, result);
    }

    @Test
    void update_callsService() {
        Maintenance maintenance = new Maintenance();
        when(service.update(maintenance)).thenReturn(maintenance);

        Maintenance result = controller.update(maintenance);

        assertSame(maintenance, result);
        verify(service).update(maintenance);
    }

    @Test
    void delete_callsService() {
        controller.delete(1L);

        verify(service).deleteById(1L);
    }

    @Test
    void findAll_callsService() {
        when(service.findAll()).thenReturn(List.of(new Maintenance()));

        List<Maintenance> result = controller.findAll();

        assertEquals(1, result.size());
    }
}