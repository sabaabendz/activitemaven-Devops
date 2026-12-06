package tn.esprit.nomprenomclasse3.activitemaven.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Agence;
import tn.esprit.nomprenomclasse3.activitemaven.services.IAgenceServices;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AgenceRestControllerTest {

    @Mock
    private IAgenceServices service;

    @InjectMocks
    private AgenceRestController controller;

    @Test
    void create_callsService() {
        Agence agence = new Agence();
        when(service.add(agence)).thenReturn(agence);

        Agence result = controller.create(agence);

        assertSame(agence, result);
        verify(service).add(agence);
    }

    @Test
    void getById_callsService() {
        Agence agence = new Agence();
        when(service.getById(1L)).thenReturn(agence);

        Agence result = controller.getById(1L);

        assertSame(agence, result);
    }

    @Test
    void update_callsService() {
        Agence agence = new Agence();
        when(service.update(agence)).thenReturn(agence);

        Agence result = controller.update(agence);

        assertSame(agence, result);
        verify(service).update(agence);
    }

    @Test
    void delete_callsService() {
        controller.delete(1L);

        verify(service).deleteById(1L);
    }

    @Test
    void findAll_callsService() {
        when(service.findAll()).thenReturn(List.of(new Agence()));

        List<Agence> result = controller.findAll();

        assertEquals(1, result.size());
    }
}