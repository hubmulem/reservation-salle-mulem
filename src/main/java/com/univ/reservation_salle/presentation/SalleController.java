package com.univ.reservation_salle.presentation;

import com.univ.reservation_salle.entite.Salle;
import com.univ.reservation_salle.service.SalleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/salles")
@RequiredArgsConstructor
public class SalleController {

    private final SalleService salleService;

    // Lister toutes les salles
    @GetMapping
    public String listSalles(Model model) {
        model.addAttribute("salles", salleService.getAllSalles());
        return "salles/list";
    }

    // Formulaire pour créer ou modifier
    @GetMapping("/form")
    public String formSalle(@RequestParam(required = false) Long id, Model model) {
        Salle salle = id != null ? salleService.getSalleById(id).orElse(new Salle()) : new Salle();
        model.addAttribute("salle", salle);
        return "salles/form";
    }

    // Enregistrer une salle
    @PostMapping("/save")
    public String saveSalle(@ModelAttribute Salle salle) {
        if (salle.getId() != null) {
            salleService.updateSalle(salle.getId(), salle);
        } else {
            salleService.createSalle(salle);
        }
        return "redirect:/salles";
    }

    // Supprimer une salle
    @GetMapping("/delete/{id}")
    public String deleteSalle(@PathVariable Long id) {
        salleService.deleteSalle(id);
        return "redirect:/salles";
    }
}
