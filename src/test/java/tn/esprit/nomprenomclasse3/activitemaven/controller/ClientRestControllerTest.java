package tn.esprit.nomprenomclasse3.activitemaven.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Client;
import tn.esprit.nomprenomclasse3.activitemaven.services.IClientServices;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ClientRestControllerTest {

    @Mock
    private IClientServices service;

    @InjectMocks
    private ClientRestController controller;

    @Test
    void create_callsService() {
        Client client = new Client();
        when(service.add(client)).thenReturn(client);

        Client result = controller.create(client);

        assertSame(client, result);
        verify(service).add(client);
    }

    @Test
    void getById_callsService() {
        Client client = new Client();
        when(service.getById(1L)).thenReturn(client);

        Client result = controller.getById(1L);

        assertSame(client, result);
    }

    @Test
    void update_callsService() {
        Client client = new Client();
        when(service.update(client)).thenReturn(client);

        Client result = controller.update(client);

        assertSame(client, result);
        verify(service).update(client);
    }

    @Test
    void delete_callsService() {
        controller.delete(1L);

        verify(service).deleteById(1L);
    }

    @Test
    void findAll_callsService() {
        when(service.findAll()).thenReturn(List.of(new Client()));

        List<Client> result = controller.findAll();

        assertEquals(1, result.size());
    }
}