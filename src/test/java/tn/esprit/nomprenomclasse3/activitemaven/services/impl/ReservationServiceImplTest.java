package tn.esprit.nomprenomclasse3.activitemaven.services.impl;

import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Reservation;
import tn.esprit.nomprenomclasse3.activitemaven.repository.IReservationRepository;

import java.util.Optional;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ReservationServiceImplTest {

    @Mock
    private IReservationRepository repository;

    @InjectMocks
    private ReservationServiceImpl service;

    @Test
    void getById_found() {
        Reservation reservation = new Reservation();
        reservation.setIdReservation(1L);
        when(repository.findById(1L)).thenReturn(Optional.of(reservation));

        Reservation result = service.getById(1L);

        assertEquals(1L, result.getIdReservation());
    }
        @Test
    void getById_notFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> service.getById(99L));
    }
            @Test
    void add_savesAndReturns() {
        Reservation reservation = new Reservation();
        reservation.setIdReservation(1L);
        when(repository.save(reservation)).thenReturn(reservation);

        Reservation result = service.add(reservation);

        assertEquals(1L, result.getIdReservation());
        verify(repository).save(reservation);
    }
        @Test
    void update_withoutId_throws() {
        Reservation reservation = new Reservation();

        assertThrows(IllegalArgumentException.class, () -> service.update(reservation));
        verify(repository, never()).save(any());
    }

    @Test
    void update_notFound_throws() {
        Reservation reservation = new Reservation();
        reservation.setIdReservation(5L);
        when(repository.existsById(5L)).thenReturn(false);

        assertThrows(EntityNotFoundException.class, () -> service.update(reservation));
        verify(repository, never()).save(any());
    }
        @Test
    void update_ok_saves() {
        Reservation reservation = new Reservation();
        reservation.setIdReservation(5L);
        when(repository.existsById(5L)).thenReturn(true);
        when(repository.save(reservation)).thenReturn(reservation);

        Reservation result = service.update(reservation);

        assertEquals(5L, result.getIdReservation());
        verify(repository).save(reservation);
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
        when(repository.findAll()).thenReturn(List.of(new Reservation(), new Reservation()));

        List<Reservation> result = service.findAll();

        assertEquals(2, result.size());
    }
}