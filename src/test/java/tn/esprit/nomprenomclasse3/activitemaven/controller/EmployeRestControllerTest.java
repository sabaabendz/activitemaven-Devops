package tn.esprit.nomprenomclasse3.activitemaven.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Employe;
import tn.esprit.nomprenomclasse3.activitemaven.services.IEmployeServices;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeRestControllerTest {

    @Mock
    private IEmployeServices service;

    @InjectMocks
    private EmployeRestController controller;

    @Test
    void create_callsService() {
        Employe employe = new Employe();
        when(service.add(employe)).thenReturn(employe);

        Employe result = controller.create(employe);

        assertSame(employe, result);
        verify(service).add(employe);
    }

    @Test
    void getById_callsService() {
        Employe employe = new Employe();
        when(service.getById(1L)).thenReturn(employe);

        Employe result = controller.getById(1L);

        assertSame(employe, result);
    }

    @Test
    void update_callsService() {
        Employe employe = new Employe();
        when(service.update(employe)).thenReturn(employe);

        Employe result = controller.update(employe);

        assertSame(employe, result);
        verify(service).update(employe);
    }

    @Test
    void delete_callsService() {
        controller.delete(1L);

        verify(service).deleteById(1L);
    }

    @Test
    void findAll_callsService() {
        when(service.findAll()).thenReturn(List.of(new Employe()));

        List<Employe> result = controller.findAll();

        assertEquals(1, result.size());
    }
}