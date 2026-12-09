package tn.esprit.autoloc.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.dto.ReservationResponseDto;
import tn.esprit.autoloc.entities.Reservation;
import tn.esprit.autoloc.mapper.ReservationMapper;
import tn.esprit.autoloc.repositories.ReservationRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class IReservationServiceImp implements IReservationService {

    private final ReservationRepository reservationRepository;
    private final ReservationMapper reservationMapper;

    @Override
    public List<ReservationResponseDto> consulterReservationsDto() {
        return reservationMapper.toResponseDtos(reservationRepository.findAllWithClientAndVehicule());
    }

    @Override
    public List<ReservationResponseDto> consulterReservationsDtoParClient(Long idClient) {
        return reservationMapper.toResponseDtos(getReservationsByClient(idClient));
    }

    @Override
    public Reservation ajouterReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation modifierReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public List<Reservation> consulterReservations() {
        return reservationRepository.findAll();
    }

    @Override
    public List<Reservation> getReservationsByClient(Long idClient) {
        return reservationRepository.findReservationsByClient(idClient);
    }

    @Override
    public Reservation consulterReservationById(long idReservation) {
        return reservationRepository.findById(idReservation).orElse(null);
    }

    @Override
    public void supprimerReservationById(long idReservation) {
        reservationRepository.deleteById(idReservation);
    }
}
