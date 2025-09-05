package com.univ.reservation_salle.service;

import com.univ.reservation_salle.dao.SalleRepository;
import com.univ.reservation_salle.entite.Salle;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SalleService {

    private final SalleRepository salleRepository;

    // Lister toutes les salles
    public List<Salle> getAllSalles() {
        return salleRepository.findAll();
    }

    // Obtenir une salle par ID
    public Optional<Salle> getSalleById(Long id) {
        return salleRepository.findById(id);
    }

    // Créer une salle
    public Salle createSalle(Salle salle) {
        return salleRepository.save(salle);
    }

    // Mettre à jour une salle
    public Salle updateSalle(Long id, Salle salleDetails) {
        return salleRepository.findById(id).map(salle -> {
            salle.setCode(salleDetails.getCode());
            salle.setNom(salleDetails.getNom());
            salle.setCapacite(salleDetails.getCapacite());
            salle.setEquipements(salleDetails.getEquipements());
            return salleRepository.save(salle);
        }).orElseThrow(() -> new IllegalArgumentException("Salle introuvable avec l'id: " + id));
    }

    // Supprimer une salle
    public void deleteSalle(Long id) {
        salleRepository.findById(id).ifPresent(salleRepository::delete);
    }
}
