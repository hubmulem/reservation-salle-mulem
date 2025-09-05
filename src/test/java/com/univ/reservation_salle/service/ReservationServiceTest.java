package com.univ.reservation_salle.service;

import com.univ.reservation_salle.dao.ReservationRepository;
import com.univ.reservation_salle.entite.Reservation;
import com.univ.reservation_salle.entite.Salle;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ReservationServiceTest {

    @Mock
    private ReservationRepository reservationRepository;

    @InjectMocks
    private ReservationService reservationService;

    private Reservation reservation;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        Salle salle = Salle.builder()
                .id(1L)
                .code("A101")
                .nom("Salle A")
                .capacite(50)
                .equipements("Projecteur")
                .build();

        reservation = new Reservation();
        reservation.setSalle(salle);
        reservation.setDate(LocalDate.of(2025, 9, 12));
        reservation.setHeureDebut(LocalTime.of(10, 0));
        reservation.setHeureFin(LocalTime.of(12, 0));
    }

    @Test
    void testCreateReservation_NoConflict() {
        when(reservationRepository.findConflictingReservations(
                reservation.getSalle(),
                reservation.getDate(),
                reservation.getHeureDebut(),
                reservation.getHeureFin()
        )).thenReturn(Collections.emptyList());

        when(reservationRepository.save(reservation)).thenReturn(reservation);

        Reservation saved = reservationService.createReservation(reservation);

        assertNotNull(saved);
        verify(reservationRepository, times(1)).save(reservation);
    }

    @Test
    void testCreateReservation_WithConflict() {
        when(reservationRepository.findConflictingReservations(
                reservation.getSalle(),
                reservation.getDate(),
                reservation.getHeureDebut(),
                reservation.getHeureFin()
        )).thenReturn(Collections.singletonList(reservation));

        Exception exception = assertThrows(IllegalArgumentException.class,
                () -> reservationService.createReservation(reservation));

        assertEquals("Cette salle est déjà réservée pour cet intervalle horaire !", exception.getMessage());
    }
}
