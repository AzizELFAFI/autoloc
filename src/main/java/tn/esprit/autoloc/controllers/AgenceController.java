package tn.esprit.autoloc.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.entities.Agence;
import tn.esprit.autoloc.services.IAgenceService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("agence")
@Tag(name = "Gestion des agences" , description = "CRUD")
public class AgenceController {
    private final IAgenceService agenceService;

    @Operation(summary = "Ajout d'un agence")
    @PostMapping
    public Agence ajouterAgence(@RequestBody Agence agence) {
        return agenceService.ajouterAgence(agence);
    }

    @PutMapping
    public Agence updateAgence(@RequestBody Agence agence) {
        return agenceService.modifierAgence(agence);
    }

    @GetMapping
    public List<Agence> listerAgence() {
        return agenceService.consulterAgences();
    }

    @GetMapping("/getById/{idAgence}")
    public Agence getAgenceById(@PathVariable Long idAgence) {
        return agenceService.consulterAgenceById(idAgence);
    }

    @DeleteMapping("/delete/{idAgence}")
    public void deleteById(@PathVariable Long idAgence) {
        agenceService.supprimerAgenceById(idAgence);
    }

    @PostMapping("/ajouterAvecVehicules")
    public Agence ajouterAgenceEtAffecterVehicules(@RequestBody Agence agence) {
        return agenceService.ajouterAgenceEtAffecterVehicules(agence);
    }

    @GetMapping("/rechercherParVille")
    @Operation(summary = "Rechercher les agences par ville")
    public List<Agence> rechercherParVille(@RequestParam String ville) {
        return agenceService.rechercherParVille(ville);
    }

    @GetMapping("/rechercherParNomSeTerminePar")
    @Operation(summary = "Rechercher les agences dont le nom se termine par une chaîne")
    public List<Agence> rechercherParNomSeTerminePar(@RequestParam String nom) {
        return agenceService.rechercherParNomSeTerminePar(nom);
    }
}
