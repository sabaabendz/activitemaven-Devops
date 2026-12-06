package tn.esprit.nomprenomclasse3.activitemaven.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Contrat;
import tn.esprit.nomprenomclasse3.activitemaven.services.IContratServices;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ContratRestControllerTest {

    @Mock
    private IContratServices service;

    @InjectMocks
    private ContratRestController controller;

    @Test
    void create_callsService() {
        Contrat contrat = new Contrat();
        when(service.add(contrat)).thenReturn(contrat);

        Contrat result = controller.create(contrat);

        assertSame(contrat, result);
        verify(service).add(contrat);
    }

    @Test
    void getById_callsService() {
        Contrat contrat = new Contrat();
        when(service.getById(1L)).thenReturn(contrat);

        Contrat result = controller.getById(1L);

        assertSame(contrat, result);
    }

    @Test
    void update_callsService() {
        Contrat contrat = new Contrat();
        when(service.update(contrat)).thenReturn(contrat);

        Contrat result = controller.update(contrat);

        assertSame(contrat, result);
        verify(service).update(contrat);
    }

    @Test
    void delete_callsService() {
        controller.delete(1L);

        verify(service).deleteById(1L);
    }

    @Test
    void findAll_callsService() {
        when(service.findAll()).thenReturn(List.of(new Contrat()));

        List<Contrat> result = controller.findAll();

        assertEquals(1, result.size());
    }
}