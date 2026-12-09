package tn.esprit.autoloc.services;

import lombok.AllArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.entities.Vehicule;
import tn.esprit.autoloc.repositories.VehiculeRepository;
import tn.esprit.autoloc.entities.Equipement;
import tn.esprit.autoloc.repositories.EquipementRepository;
import tn.esprit.autoloc.entities.enums.CategorieVehicule;
import tn.esprit.autoloc.entities.enums.StatutVehicule;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@AllArgsConstructor
public class IVehiculeServiceImp implements IVehiculeService {

    private final VehiculeRepository vehiculeRepository;
    private final EquipementRepository equipementRepository;

    @Override
    public Vehicule ajouterVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule modifierVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public List<Vehicule> consulterVehicules() {
        return vehiculeRepository.findAll();
    }

    @Override
    public Vehicule consulterVehiculeById(long idVehicule) {
        return vehiculeRepository.findById(idVehicule).orElse(null);
    }

    @Override
    public void supprimerVehiculeById(long idVehicule) {
        vehiculeRepository.deleteById(idVehicule);
    }

    @Override
    @Transactional
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule).orElse(null);
        Equipement equipement = equipementRepository.findById(idEquipement).orElse(null);

        if (vehicule != null && equipement != null) {
            if (!vehicule.getEquipements().contains(equipement)) {
                vehicule.getEquipements().add(equipement);
            }
            vehiculeRepository.save(vehicule);
        }

        return null;
    }

    @Override
    @Transactional
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {
       Vehicule vehicule = vehiculeRepository.findById(idVehicule).orElse(null);
       Equipement  equipement = equipementRepository.findById(idEquipement).orElse(null);

       if (vehicule != null && equipement != null) {
           if (!vehicule.getEquipements().contains(equipement)) {
               vehicule.getEquipements().removeIf(e -> e.getIdEquipement().equals(idEquipement));
               return vehiculeRepository.save(vehicule);
           }
       }
       return null;
    }

    @Scheduled(initialDelay = 5000, fixedRate = 60000)
    public void actualiserEtatVehicules() {
        List<Vehicule> vehicules = vehiculeRepository.findAll();
        System.out.println("===================================");
        System.out.println("Nombre total de véhicules enregistrés : " + vehicules.size());
        System.out.println("Date et heure de l'actualisation : " + LocalDateTime.now());
        System.out.println("===================================");
    }

    @Scheduled(cron = "0 0 9 * * MON")
    public void genererRapportVehicules() {
        List<Vehicule> vehicules = vehiculeRepository.findAll();
        int nombreTotalVehicules = vehicules.size();
        System.out.println("===================================");
        System.out.println("RAPPORT PÉRIODIQUE DES VÉHICULES");
        System.out.println("===================================");
        System.out.println("Nombre total de véhicules : " + nombreTotalVehicules);
        System.out.println("Date et heure de génération : " + LocalDateTime.now());
        System.out.println("===================================");
    }

    @Override
    public List<Vehicule> getVehiculesByAgence(Long idAgence) {
        return vehiculeRepository.findVehiculesByAgence(idAgence);
    }

    @Override
    public List<Vehicule> rechercherParMarque(String marque) {
        return vehiculeRepository.findByMarque(marque);
    }

    @Override
    public List<Vehicule> rechercherParCategorie(CategorieVehicule categorie) {
        return vehiculeRepository.findByCategorie(categorie);
    }

    @Override
    public List<Vehicule> rechercherParStatut(StatutVehicule statut) {
        return vehiculeRepository.findByStatut(statut);
    }

    @Override
    public List<Vehicule> rechercherParMarqueContient(String marque) {
        return vehiculeRepository.findByMarqueContaining(marque);
    }

    @Override
    public List<Vehicule> rechercherParModeleCommencePar(String modele) {
        return vehiculeRepository.findByModeleStartingWith(modele);
    }
}
