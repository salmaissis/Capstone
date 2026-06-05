package org.example.service;

import org.example.model.Reservation;
import org.example.model.Salle;
import org.example.repository.ReservationRepository;
import org.example.repository.SalleRepository;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import java.util.Optional;

public class ReservationServiceImpl implements ReservationService {

    private EntityManager entityManager;
    private ReservationRepository reservationRepository;

    public ReservationServiceImpl(EntityManager entityManager, org.example.repository.ReservationRepository reservationRepository) {
        this.entityManager = entityManager;
        this.reservationRepository = reservationRepository;
    }

    @Override
    public void save(Reservation reservation) {
        EntityTransaction transaction = entityManager.getTransaction();
        try {
            transaction.begin();
            reservationRepository.save(reservation);
            transaction.commit();
        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw e;
        }
    }

    @Override
    public void update(Reservation reservation) {
        EntityTransaction transaction = entityManager.getTransaction();
        try {
            transaction.begin();
            reservationRepository.update(reservation);
            transaction.commit();
        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw e;
        }
    }

    @Override
    public void delete(Reservation reservation) {
        EntityTransaction transaction = entityManager.getTransaction();
        try {
            transaction.begin();
            reservationRepository.delete(reservation);
            transaction.commit();
        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw e;
        }
    }
}