package org.example.repository;

import org.example.model.Reservation;
import javax.persistence.EntityManager;
import javax.persistence.criteria.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ReservationRepositoryImpl implements ReservationRepository {

    private EntityManager entityManager;

    public ReservationRepositoryImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public List<Reservation> findByStatus(Reservation.StatutReservation status) {
        return entityManager.createQuery(
                "SELECT r FROM Reservation r WHERE r.statut = :status", Reservation.class)
                .setParameter("status", status)
                .getResultList();
    }

    @Override
    public List<Reservation> findBySalle(Long salleId) {
        return entityManager.createQuery(
                "SELECT r FROM Reservation r WHERE r.salle.id = :salleId", Reservation.class)
                .setParameter("salleId", salleId)
                .getResultList();
    }

    @Override
    public List<Reservation> findByUtilisateur(Long utilisateurId) {
        return entityManager.createQuery(
                "SELECT r FROM Reservation r WHERE r.utilisateur.id = :utilisateurId", Reservation.class)
                .setParameter("utilisateurId", utilisateurId)
                .getResultList();
    }

    @Override
    public List<Reservation> findByDateRange(LocalDateTime start, LocalDateTime end) {
        return entityManager.createQuery(
                "SELECT r FROM Reservation r WHERE r.dateDebut >= :start AND r.dateFin <= :end", Reservation.class)
                .setParameter("start", start)
                .setParameter("end", end)
                .getResultList();
    }

    @Override
    public List<Reservation> findByCriteria(Map<String, Object> criteria) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Reservation> query = cb.createQuery(Reservation.class);
        Root<Reservation> reservation = query.from(Reservation.class);

        List<Predicate> predicates = new ArrayList<>();

        // Traitement des critères
        for (Map.Entry<String, Object> entry : criteria.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();

            switch (key) {
                case "statut":
                    predicates.add(cb.equal(reservation.get("statut"), value));
                    break;
                case "salleId":
                    predicates.add(cb.equal(reservation.get("salle").get("id"), value));
                    break;
                case "utilisateurId":
                    predicates.add(cb.equal(reservation.get("utilisateur").get("id"), value));
                    break;
                case "motif":
                    predicates.add(cb.like(reservation.get("motif"), "%" + value + "%"));
                    break;
                case "dateDebutMin":
                    predicates.add(cb.greaterThanOrEqualTo(reservation.get("dateDebut"), (LocalDateTime) value));
                    break;
                case "dateDebutMax":
                    predicates.add(cb.lessThanOrEqualTo(reservation.get("dateDebut"), (LocalDateTime) value));
                    break;
            }
        }

        if (!predicates.isEmpty()) {
            query.where(cb.and(predicates.toArray(new Predicate[0])));
        }

        return entityManager.createQuery(query).getResultList();
    }

    @Override
    public List<Reservation> findAllPaginated(int page, int size) {
        // Pagination avec JPA
        return entityManager.createQuery("SELECT r FROM Reservation r ORDER BY r.id", Reservation.class)
                .setFirstResult((page - 1) * size)
                .setMaxResults(size)
                .getResultList();
    }

    @Override
    public long count() {
        return entityManager.createQuery("SELECT COUNT(r) FROM Reservation r", Long.class)
                .getSingleResult();
    }

    @Override
    public Reservation findById(Long id) {
        return entityManager.find(Reservation.class, id);
    }

    @Override
    public List<Reservation> findAll() {
        return entityManager.createQuery("SELECT r FROM Reservation r", Reservation.class)
                .getResultList();
    }

    @Override
    public void save(Reservation reservation) {
        entityManager.persist(reservation);
    }

    @Override
    public void update(Reservation reservation) {
        entityManager.merge(reservation);
    }

    @Override
    public void delete(Reservation reservation) {
        entityManager.remove(reservation);
    }
}
