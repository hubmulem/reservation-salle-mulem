package com.univ.reservation_salle.dao;

import com.univ.reservation_salle.entite.Reservation;
import com.univ.reservation_salle.entite.Salle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    // Vérifie s'il existe une réservation qui chevauche l'intervalle pour la même salle
    @Query("SELECT r FROM Reservation r WHERE r.salle = :salle AND r.date = :date AND " +
            "(:heureDebut < r.heureFin AND :heureFin > r.heureDebut)")
    List<Reservation> findConflictingReservations(
            @Param("salle") Salle salle,
            @Param("date") LocalDate date,
            @Param("heureDebut") LocalTime heureDebut,
            @Param("heureFin") LocalTime heureFin
    );
}
