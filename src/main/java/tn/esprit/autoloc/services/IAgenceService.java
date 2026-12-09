package tn.esprit.autoloc.services;

import tn.esprit.autoloc.entities.Agence;


import java.util.List;

public interface IAgenceService {
    Agence ajouterAgence(Agence agence);
    Agence modifierAgence(Agence agence);
    List<Agence> consulterAgences();
    Agence consulterAgenceById(long idAgence);
    void supprimerAgenceById(long idAgence);
    Agence ajouterAgenceEtAffecterVehicules(Agence agence);
    List<Agence> rechercherParVille(String ville);
    List<Agence> rechercherParNomSeTerminePar(String nom);
}
