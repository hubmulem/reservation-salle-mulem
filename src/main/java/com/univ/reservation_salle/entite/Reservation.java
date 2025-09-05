package com.univ.reservation_salle.entite;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Data // génère getters, setters, toString, equals, hashCode
@NoArgsConstructor
@AllArgsConstructor
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @NotNull
    private Utilisateur utilisateur;

    @ManyToOne
    @NotNull
    private Salle salle;

    @NotNull
    private LocalDate date; // correspond à la date de réservation

    @NotNull
    private LocalTime heureDebut;

    @NotNull
    private LocalTime heureFin;

    private boolean annulee = false; // false par défaut
}
