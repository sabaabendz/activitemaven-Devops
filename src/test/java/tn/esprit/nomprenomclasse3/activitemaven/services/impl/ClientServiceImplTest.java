package tn.esprit.nomprenomclasse3.activitemaven.services.impl;

import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Client;
import tn.esprit.nomprenomclasse3.activitemaven.repository.IClientRepository;

import java.util.Optional;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ClientServiceImplTest {

    @Mock
    private IClientRepository repository;

    
    @InjectMocks
    private ClientServiceImpl service;

    @Test
    void getById_found() {
        Client Client = new Client();
        Client.setIdClient(1L);
        when(repository.findById(1L)).thenReturn(Optional.of(Client));

        Client result = service.getById(1L);

        assertEquals(1L, result.getIdClient());
    }
        @Test
    void getById_notFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> service.getById(99L));
    }
            @Test
    void add_savesAndReturns() {
        Client Client = new Client();
        Client.setIdClient(1L);
        when(repository.save(Client)).thenReturn(Client);

        Client result = service.add(Client);

        assertEquals(1L, result.getIdClient());
        verify(repository).save(Client);
    }
        @Test
    void update_withoutId_throws() {
        Client Client = new Client();

        assertThrows(IllegalArgumentException.class, () -> service.update(Client));
        verify(repository, never()).save(any());
    }

    @Test
    void update_notFound_throws() {
        Client Client = new Client();
        Client.setIdClient(5L);
        when(repository.existsById(5L)).thenReturn(false);

        assertThrows(EntityNotFoundException.class, () -> service.update(Client));
        verify(repository, never()).save(any());
    }
        @Test
    void update_ok_saves() {
        Client Client = new Client();
        Client.setIdClient(5L);
        when(repository.existsById(5L)).thenReturn(true);
        when(repository.save(Client)).thenReturn(Client);

        Client result = service.update(Client);

        assertEquals(5L, result.getIdClient());
        verify(repository).save(Client);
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
        when(repository.findAll()).thenReturn(List.of(new Client(), new Client()));

        List<Client> result = service.findAll();

        assertEquals(2, result.size());
    }
}