package tn.esprit.nomprenomclasse3.activitemaven.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Reservation;
import tn.esprit.nomprenomclasse3.activitemaven.services.IReservationServices;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ReservationRestControllerTest {

    @Mock
    private IReservationServices service;

    @InjectMocks
    private ReservationRestController controller;

    @Test
    void create_callsService() {
        Reservation reservation = new Reservation();
        when(service.add(reservation)).thenReturn(reservation);

        Reservation result = controller.create(reservation);

        assertSame(reservation, result);
        verify(service).add(reservation);
    }

    @Test
    void getById_callsService() {
        Reservation reservation = new Reservation();
        when(service.getById(1L)).thenReturn(reservation);

        Reservation result = controller.getById(1L);

        assertSame(reservation, result);
    }

    @Test
    void update_callsService() {
        Reservation reservation = new Reservation();
        when(service.update(reservation)).thenReturn(reservation);

        Reservation result = controller.update(reservation);

        assertSame(reservation, result);
        verify(service).update(reservation);
    }

    @Test
    void delete_callsService() {
        controller.delete(1L);

        verify(service).deleteById(1L);
    }

    @Test
    void findAll_callsService() {
        when(service.findAll()).thenReturn(List.of(new Reservation()));

        List<Reservation> result = controller.findAll();

        assertEquals(1, result.size());
    }
}