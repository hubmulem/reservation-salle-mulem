package com.univ.reservation_salle.presentation;

import com.univ.reservation_salle.entite.Utilisateur;
import com.univ.reservation_salle.service.UtilisateurService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/utilisateurs")
@RequiredArgsConstructor
public class UtilisateurController {

    private final UtilisateurService utilisateurService;

    // Lister tous les utilisateurs
    @GetMapping
    public String listUtilisateurs(Model model) {
        model.addAttribute("utilisateurs", utilisateurService.getAllUtilisateurs());
        return "utilisateurs/list"; // correspond à list.html
    }

    // Formulaire pour créer ou modifier un utilisateur
    @GetMapping("/form")
    public String formUtilisateur(@RequestParam(required = false) Long id, Model model) {
        Utilisateur utilisateur;
        if (id != null) {
            utilisateur = utilisateurService.getUtilisateurById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Utilisateur introuvable avec l'id: " + id));
        } else {
            utilisateur = new Utilisateur();
        }
        model.addAttribute("utilisateur", utilisateur);
        return "utilisateurs/form"; // correspond à form.html
    }

    // Enregistrer ou mettre à jour un utilisateur
    @PostMapping("/save")
    public String saveUtilisateur(@ModelAttribute Utilisateur utilisateur) {
        // Si id != null, c’est une modification, sinon création
        if (utilisateur.getId() != null) {
            utilisateurService.updateUtilisateur(utilisateur.getId(), utilisateur);
        } else {
            utilisateurService.createUtilisateur(utilisateur);
        }
        return "redirect:/utilisateurs";
    }

    // Supprimer un utilisateur
    @GetMapping("/delete/{id}")
    public String deleteUtilisateur(@PathVariable Long id) {
        utilisateurService.deleteUtilisateur(id);
        return "redirect:/utilisateurs";
    }
}
