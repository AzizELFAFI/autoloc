package tn.esprit.autoloc.services;

import tn.esprit.autoloc.entities.Vehicule;
import tn.esprit.autoloc.entities.enums.CategorieVehicule;
import tn.esprit.autoloc.entities.enums.StatutVehicule;

import java.util.List;

public interface IVehiculeService {
    Vehicule ajouterVehicule(Vehicule vehicule);
    Vehicule modifierVehicule(Vehicule vehicule);
    List<Vehicule> consulterVehicules();
    Vehicule consulterVehiculeById(long idVehicule);
    void supprimerVehiculeById(long idVehicule);
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);
    List<Vehicule> getVehiculesByAgence(Long idAgence);
    List<Vehicule> rechercherParMarque(String marque);
    List<Vehicule> rechercherParCategorie(CategorieVehicule categorie);
    List<Vehicule> rechercherParStatut(StatutVehicule statut);
    List<Vehicule> rechercherParMarqueContient(String marque);
    List<Vehicule> rechercherParModeleCommencePar(String modele);
}
