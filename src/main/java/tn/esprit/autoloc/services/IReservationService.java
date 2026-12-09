package tn.esprit.autoloc.services;

import tn.esprit.autoloc.dto.ReservationResponseDto;
import tn.esprit.autoloc.entities.Reservation;

import java.util.List;

public interface IReservationService {
    Reservation ajouterReservation(Reservation reservation);
    Reservation modifierReservation(Reservation reservation);
    List<Reservation> consulterReservations();
    List<Reservation> getReservationsByClient(Long idClient);
    List<ReservationResponseDto> consulterReservationsDto();
    List<ReservationResponseDto> consulterReservationsDtoParClient(Long idClient);
    Reservation consulterReservationById(long idReservation);
    void supprimerReservationById(long idReservation);
}
