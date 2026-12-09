package tn.esprit.autoloc.services;

import tn.esprit.autoloc.dto.ClientRequestDto;
import tn.esprit.autoloc.dto.ClientResponseDto;
import tn.esprit.autoloc.entities.Client;

import java.util.List;

public interface IClientService {
    Client ajouterClient(Client client);
    ClientResponseDto ajouterClientDepuisDto(ClientRequestDto request);
    ClientResponseDto consulterClientDtoById(long idClient);
    Client modifierClient(Client client);
    List<Client> consulterClients();
    Client consulterClientById(long idClient);
    void supprimerClientById(long idClient);
}
