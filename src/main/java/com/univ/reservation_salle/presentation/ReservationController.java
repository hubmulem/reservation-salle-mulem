package com.univ.reservation_salle.presentation;

import com.univ.reservation_salle.entite.Reservation;
import com.univ.reservation_salle.entite.Salle;
import com.univ.reservation_salle.entite.Utilisateur;
import com.univ.reservation_salle.service.ReservationService;
import com.univ.reservation_salle.service.SalleService;
import com.univ.reservation_salle.service.UtilisateurService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final ReservationService reservationService;
    private final UtilisateurService utilisateurService;
    private final SalleService salleService;

    // Liste des réservations
    @GetMapping
    public String listReservations(Model model) {
        model.addAttribute("reservations", reservationService.getAllReservations());
        return "reservations/list";
    }

    // Formulaire création / modification
    @GetMapping("/form")
    public String formReservation(@RequestParam(required = false) Long id, Model model) {
        Reservation reservation = id != null ? reservationService.getReservationById(id).orElse(new Reservation()) : new Reservation();
        model.addAttribute("reservation", reservation);
        model.addAttribute("utilisateurs", utilisateurService.getAllUtilisateurs());
        model.addAttribute("salles", salleService.getAllSalles());
        return "reservations/form";
    }

    // Enregistrer la réservation
    @PostMapping("/save")
    public String saveReservation(@ModelAttribute Reservation reservation, Model model) {
        try {
            // Récupérer les objets complets à partir des IDs
            reservation.setUtilisateur(
                    utilisateurService.getUtilisateurById(reservation.getUtilisateur().getId())
                            .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"))
            );

            reservation.setSalle(
                    salleService.getSalleById(reservation.getSalle().getId())
                            .orElseThrow(() -> new RuntimeException("Salle non trouvée"))
            );

            // Création de la réservation (la vérification de conflit se fait ici)
            reservationService.createReservation(reservation);

            return "redirect:/reservations";
        } catch (RuntimeException ex) {
            // Ajouter message d'erreur pour le formulaire
            model.addAttribute("errorMessage", ex.getMessage());
            model.addAttribute("reservation", reservation);
            model.addAttribute("utilisateurs", utilisateurService.getAllUtilisateurs());
            model.addAttribute("salles", salleService.getAllSalles());
            return "reservations/form";
        }
    }

    // Supprimer une réservation
    @GetMapping("/delete/{id}")
    public String deleteReservation(@PathVariable Long id) {
        reservationService.deleteReservation(id);
        return "redirect:/reservations";
    }
}
