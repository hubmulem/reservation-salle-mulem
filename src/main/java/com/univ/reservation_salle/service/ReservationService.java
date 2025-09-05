package com.univ.reservation_salle.service;

import com.univ.reservation_salle.dao.ReservationRepository;
import com.univ.reservation_salle.entite.Reservation;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ReservationService {

    private final ReservationRepository reservationRepository;

    // Lister toutes les réservations
    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    // Obtenir une réservation par ID
    public Optional<Reservation> getReservationById(Long id) {
        return reservationRepository.findById(id);
    }

    // Créer une réservation
    public Reservation createReservation(Reservation reservation) {
        // Vérifier les conflits
        List<Reservation> conflicts = reservationRepository.findConflictingReservations(
                reservation.getSalle(),
                reservation.getDate(),
                reservation.getHeureDebut(),
                reservation.getHeureFin()
        );

        if (!conflicts.isEmpty()) {
            throw new IllegalArgumentException("Cette salle est déjà réservée pour cet intervalle horaire !");
        }

        return reservationRepository.save(reservation);
    }

    // Mettre à jour une réservation
    public Reservation updateReservation(Long id, Reservation reservationDetails) {
        return reservationRepository.findById(id).map(reservation -> {
            reservation.setUtilisateur(reservationDetails.getUtilisateur());
            reservation.setSalle(reservationDetails.getSalle());
            reservation.setDate(reservationDetails.getDate());
            reservation.setHeureDebut(reservationDetails.getHeureDebut());
            reservation.setHeureFin(reservationDetails.getHeureFin());
            reservation.setAnnulee(reservationDetails.isAnnulee());
            return reservationRepository.save(reservation);
        }).orElseThrow(() -> new IllegalArgumentException("Réservation introuvable avec l'id: " + id));
    }

    // Supprimer une réservation
    public void deleteReservation(Long id) {
        reservationRepository.findById(id).ifPresent(reservationRepository::delete);
    }
}
