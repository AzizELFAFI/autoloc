package tn.esprit.autoloc.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.entities.Reservation;

import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    @Query("""
            SELECT r FROM Reservation r
            LEFT JOIN FETCH r.client
            LEFT JOIN FETCH r.vehicule
            """)
    List<Reservation> findAllWithClientAndVehicule();

    @Query("""
            SELECT r FROM Reservation r
            JOIN FETCH r.client
            LEFT JOIN FETCH r.vehicule
            WHERE r.client.idClient = :idClient
            """)
    List<Reservation> findReservationsByClient(@Param("idClient") Long idClient);
}
