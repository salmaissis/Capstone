package org.example.service;

import org.example.model.Reservation;

import java.util.Optional;

public interface ReservationService {
    void save(Reservation reservation);
    void update(Reservation reservation);
    void delete(Reservation reservation);
}