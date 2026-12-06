package tn.esprit.nomprenomclasse3.activitemaven.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Equipement;
import tn.esprit.nomprenomclasse3.activitemaven.services.IEquipementServices;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipementRestControllerTest {

    @Mock
    private IEquipementServices service;

    @InjectMocks
    private EquipementRestController controller;

    @Test
    void create_callsService() {
        Equipement equipement = new Equipement();
        when(service.add(equipement)).thenReturn(equipement);

        Equipement result = controller.create(equipement);

        assertSame(equipement, result);
        verify(service).add(equipement);
    }

    @Test
    void getById_callsService() {
        Equipement equipement = new Equipement();
        when(service.getById(1L)).thenReturn(equipement);

        Equipement result = controller.getById(1L);

        assertSame(equipement, result);
    }

    @Test
    void update_callsService() {
        Equipement equipement = new Equipement();
        when(service.update(equipement)).thenReturn(equipement);

        Equipement result = controller.update(equipement);

        assertSame(equipement, result);
        verify(service).update(equipement);
    }

    @Test
    void delete_callsService() {
        controller.delete(1L);

        verify(service).deleteById(1L);
    }

    @Test
    void findAll_callsService() {
        when(service.findAll()).thenReturn(List.of(new Equipement()));

        List<Equipement> result = controller.findAll();

        assertEquals(1, result.size());
    }
}