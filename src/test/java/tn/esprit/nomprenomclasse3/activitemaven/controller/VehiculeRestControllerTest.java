package tn.esprit.nomprenomclasse3.activitemaven.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Vehicule;
import tn.esprit.nomprenomclasse3.activitemaven.services.IVehiculeServices;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class VehiculeRestControllerTest {

    @Mock
    private IVehiculeServices service;

    @InjectMocks
    private VehiculeRestController controller;

    @Test
    void create_callsService() {
        Vehicule vehicule = new Vehicule();
        when(service.add(vehicule)).thenReturn(vehicule);

        Vehicule result = controller.create(vehicule);

        assertSame(vehicule, result);
        verify(service).add(vehicule);
    }

    @Test
    void getById_callsService() {
        Vehicule vehicule = new Vehicule();
        when(service.getById(1L)).thenReturn(vehicule);

        Vehicule result = controller.getById(1L);

        assertSame(vehicule, result);
    }

    @Test
    void update_callsService() {
        Vehicule vehicule = new Vehicule();
        when(service.update(vehicule)).thenReturn(vehicule);

        Vehicule result = controller.update(vehicule);

        assertSame(vehicule, result);
        verify(service).update(vehicule);
    }

    @Test
    void delete_callsService() {
        controller.delete(1L);

        verify(service).deleteById(1L);
    }

    @Test
    void findAll_callsService() {
        when(service.findAll()).thenReturn(List.of(new Vehicule()));

        List<Vehicule> result = controller.findAll();

        assertEquals(1, result.size());
    }
}