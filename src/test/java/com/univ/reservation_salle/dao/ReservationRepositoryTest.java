package com.univ.reservation_salle.dao;

import com.univ.reservation_salle.entite.Reservation;
import com.univ.reservation_salle.entite.Salle;
import com.univ.reservation_salle.entite.Utilisateur;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class ReservationRepositoryTest {

    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private SalleRepository salleRepository;

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    @Test
    void testFindConflictingReservations() {
        // Création d'un utilisateur
        Utilisateur user = new Utilisateur();
        user.setNom("diane");
        user.setEmail("dmulem@gmail.com");
        user = utilisateurRepository.save(user);

        // Création d'une salle
        Salle salle = new Salle();
        salle.setNom("Salle Test");
        salle.setCapacite(30);
        salle = salleRepository.save(salle);

        // Création d'une réservation existante
        Reservation r1 = new Reservation();
        r1.setUtilisateur(user);
        r1.setSalle(salle);
        r1.setDate(LocalDate.of(2025, 9, 12));
        r1.setHeureDebut(LocalTime.of(10, 0));
        r1.setHeureFin(LocalTime.of(12, 0));
        r1.setAnnulee(false);

        reservationRepository.save(r1);

        // Test : recherche de conflit avec un créneau qui chevauche
        List<Reservation> conflicts = reservationRepository.findConflictingReservations(
                salle,
                LocalDate.of(2025, 9, 12),
                LocalTime.of(11, 0),
                LocalTime.of(13, 0)
        );

        assertThat(conflicts).isNotEmpty();
    }
}
