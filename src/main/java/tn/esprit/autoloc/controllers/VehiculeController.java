package tn.esprit.autoloc.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.entities.Vehicule;
import tn.esprit.autoloc.entities.enums.CategorieVehicule;
import tn.esprit.autoloc.entities.enums.StatutVehicule;
import tn.esprit.autoloc.services.IVehiculeService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("vehicule")
@Tag(name = "Gestion des vehicules", description = "CRUD")
public class VehiculeController {
    private final IVehiculeService vehiculeService;

    @Operation(summary = "Ajout d'un vehicule")
    @PostMapping
    public Vehicule ajouterVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.ajouterVehicule(vehicule);
    }

    @PutMapping
    public Vehicule updateVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.modifierVehicule(vehicule);
    }

    @GetMapping
    public List<Vehicule> listerVehicule() {
        return vehiculeService.consulterVehicules();
    }

    @GetMapping("/getById/{idVehicule}")
    public Vehicule getVehiculeById(@PathVariable Long idVehicule) {
        return vehiculeService.consulterVehiculeById(idVehicule);
    }

    @DeleteMapping("/delete/{idVehicule}")
    public void deleteById(@PathVariable Long idVehicule) {
        vehiculeService.supprimerVehiculeById(idVehicule);
    }

    @PutMapping("/affecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @PutMapping("/desaffecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }

    @GetMapping("/agence/{idAgence}")
    @Operation(summary = "Afficher les véhicules appartenant à une agence")
    public List<Vehicule> getVehiculesByAgence(@PathVariable Long idAgence) {
        return vehiculeService.getVehiculesByAgence(idAgence);
    }

    @GetMapping("/rechercherParMarque")
    @Operation(summary = "Rechercher les véhicules par marque")
    public List<Vehicule> rechercherParMarque(@RequestParam String marque) {
        return vehiculeService.rechercherParMarque(marque);
    }

    @GetMapping("/rechercherParCategorie")
    @Operation(summary = "Rechercher les véhicules par catégorie")
    public List<Vehicule> rechercherParCategorie(@RequestParam CategorieVehicule categorie) {
        return vehiculeService.rechercherParCategorie(categorie);
    }

    @GetMapping("/rechercherParStatut")
    @Operation(summary = "Rechercher les véhicules par statut")
    public List<Vehicule> rechercherParStatut(@RequestParam StatutVehicule statut) {
        return vehiculeService.rechercherParStatut(statut);
    }

    @GetMapping("/rechercherParMarqueContient")
    @Operation(summary = "Rechercher les véhicules dont la marque contient une chaîne")
    public List<Vehicule> rechercherParMarqueContient(@RequestParam String marque) {
        return vehiculeService.rechercherParMarqueContient(marque);
    }

    @GetMapping("/rechercherParModeleCommencePar")
    @Operation(summary = "Rechercher les véhicules dont le modèle commence par une chaîne")
    public List<Vehicule> rechercherParModeleCommencePar(@RequestParam String modele) {
        return vehiculeService.rechercherParModeleCommencePar(modele);
    }
}
