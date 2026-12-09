package tn.esprit.autoloc.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.dto.ReservationResponseDto;
import tn.esprit.autoloc.services.IReservationService;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationApiController {

    private final IReservationService reservationService;

    @GetMapping
    public List<ReservationResponseDto> consulterReservations() {
        return reservationService.consulterReservationsDto();
    }

    @GetMapping("/client/{idClient}")
    public List<ReservationResponseDto> consulterReservationsParClient(@PathVariable("idClient") Long idClient) {
        return reservationService.consulterReservationsDtoParClient(idClient);
    }
}
