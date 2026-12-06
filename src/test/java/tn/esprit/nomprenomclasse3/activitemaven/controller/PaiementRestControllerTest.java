package tn.esprit.nomprenomclasse3.activitemaven.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Paiement;
import tn.esprit.nomprenomclasse3.activitemaven.services.IPaiementServices;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PaiementRestControllerTest {

    @Mock
    private IPaiementServices service;

    @InjectMocks
    private PaiementRestController controller;

    @Test
    void create_callsService() {
        Paiement paiement = new Paiement();
        when(service.add(paiement)).thenReturn(paiement);

        Paiement result = controller.create(paiement);

        assertSame(paiement, result);
        verify(service).add(paiement);
    }

    @Test
    void getById_callsService() {
        Paiement paiement = new Paiement();
        when(service.getById(1L)).thenReturn(paiement);

        Paiement result = controller.getById(1L);

        assertSame(paiement, result);
    }

    @Test
    void update_callsService() {
        Paiement paiement = new Paiement();
        when(service.update(paiement)).thenReturn(paiement);

        Paiement result = controller.update(paiement);

        assertSame(paiement, result);
        verify(service).update(paiement);
    }

    @Test
    void delete_callsService() {
        controller.delete(1L);

        verify(service).deleteById(1L);
    }

    @Test
    void findAll_callsService() {
        when(service.findAll()).thenReturn(List.of(new Paiement()));

        List<Paiement> result = controller.findAll();

        assertEquals(1, result.size());
    }
}