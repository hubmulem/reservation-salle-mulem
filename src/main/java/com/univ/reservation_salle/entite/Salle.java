package com.univ.reservation_salle.entite;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDateTime;

/* ----------- ENTITE SALLE ----------- */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Salle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le code de la salle est obligatoire")
    @Column(unique = true, nullable = false)
    private String code;

    @NotBlank(message = "Le nom de la salle est obligatoire")
    private String nom;

    @Min(value = 1, message = "La capacité doit être au moins 1")
    private int capacite;

    private String equipements; // ex : projecteur, tableau, clim
}

