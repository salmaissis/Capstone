package org.example.repository;

import org.example.model.Reservation;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public interface ReservationRepository {

    List<Reservation> findByStatus(Reservation.StatutReservation status);

    List<Reservation> findBySalle(Long salleId);

    List<Reservation> findByUtilisateur(Long utilisateurId);
    List<Reservation> findByDateRange(LocalDateTime start, LocalDateTime end);

    List<Reservation> findByCriteria(Map<String, Object> criteria);
    List<Reservation> findAllPaginated(int page, int size);

    long count();
    Reservation findById(Long id);
    List<Reservation> findAll();
    void save(Reservation reservation);
    void update(Reservation reservation);
    void delete(Reservation reservation);
}
