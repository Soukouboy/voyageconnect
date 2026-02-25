package com.voyageconnect.dao;

import com.voyageconnect.enums.ReservationStatus;
import com.voyageconnect.model.Reservation;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.TypedQuery;
import java.util.Date;
import java.util.List;
import java.util.Optional;

/**
 * DAO pour l'entité Reservation
 */
public class ReservationDAO extends GenericDao<Reservation, Long> {
    
    public ReservationDAO() {
        super(Reservation.class);
    }
    
    /**
     * Trouve toutes les réservations d'un utilisateur
     * 
     * @param userId ID de l'utilisateur
     * @return Liste des réservations
     */
    public List<Reservation> findByUser(Long userId) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT r FROM Reservation r WHERE r.user.id = :userId ORDER BY r.bookingDate DESC";
            TypedQuery<Reservation> query = em.createQuery(jpql, Reservation.class);
            query.setParameter("userId", userId);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    
    public List<Reservation> findAllWithAssociations() {
    	  EntityManager em = getEntityManager();
    	  try {
        return em.createQuery(
            "SELECT r FROM Reservation r " +
            "JOIN FETCH r.user u " +          // Charge l'utilisateur
            "JOIN FETCH r.offer o " +         // Charge l'offre
            "ORDER BY r.id DESC", Reservation.class)
            .getResultList();
    	   } finally {
               em.close();
           }
    }
    
    /**
     * Trouve les réservations d'un utilisateur par statut
     * 
     * @param userId ID de l'utilisateur
     * @param status Statut de la réservation
     * @return Liste des réservations
     */
    public List<Reservation> findByUserAndStatus(Long userId, ReservationStatus status) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT r FROM Reservation r WHERE r.user.id = :userId AND r.status = :status ORDER BY r.bookingDate DESC";
            TypedQuery<Reservation> query = em.createQuery(jpql, Reservation.class);
            query.setParameter("userId", userId);
            query.setParameter("status", status);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Trouve toutes les réservations par statut
     * 
     * @param status Statut de la réservation
     * @return Liste des réservations
     */
    public List<Reservation> findByStatus(ReservationStatus status) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT r FROM Reservation r WHERE r.status = :status ORDER BY r.bookingDate DESC";
            TypedQuery<Reservation> query = em.createQuery(jpql, Reservation.class);
            query.setParameter("status", status);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Trouve une réservation par son numéro de confirmation
     * 
     * @param confirmationNumber Numéro de confirmation
     * @return Optional contenant la réservation
     */
    public Optional<Reservation> findByConfirmationNumber(String confirmationNumber) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT r FROM Reservation r WHERE r.confirmationNumber = :confirmationNumber";
            TypedQuery<Reservation> query = em.createQuery(jpql, Reservation.class);
            query.setParameter("confirmationNumber", confirmationNumber);
            
            Reservation reservation = query.getSingleResult();
            return Optional.of(reservation);
            
        } catch (NoResultException e) {
            return Optional.empty();
        } finally {
            em.close();
        }
    }
    
    /**
     * Trouve toutes les réservations pour une offre
     * 
     * @param offerId ID de l'offre
     * @return Liste des réservations
     */
    public List<Reservation> findByOffer(Long offerId) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT r FROM Reservation r WHERE r.offer.id = :offerId ORDER BY r.bookingDate DESC";
            TypedQuery<Reservation> query = em.createQuery(jpql, Reservation.class);
            query.setParameter("offerId", offerId);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Trouve les réservations récentes (derniers jours)
     * 
     * @param days Nombre de jours
     * @return Liste des réservations récentes
     */
    public List<Reservation> findRecent(int days) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT r FROM Reservation r WHERE " +
                         "r.bookingDate >= :sinceDate " +
                         "ORDER BY r.bookingDate DESC";
            TypedQuery<Reservation> query = em.createQuery(jpql, Reservation.class);
            
            // Calculer la date limite
            Date sinceDate = new Date(System.currentTimeMillis() - (days * 24L * 60 * 60 * 1000));
            query.setParameter("sinceDate", sinceDate);
            
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Trouve les réservations à venir (non terminées)
     * 
     * @param userId ID de l'utilisateur
     * @return Liste des réservations à venir
     */
    public List<Reservation> findUpcomingByUser(Long userId) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT r FROM Reservation r WHERE " +
                         "r.user.id = :userId AND " +
                         "r.startDate >= CURRENT_DATE AND " +
                         "r.status IN ('CONFIRMED', 'PAID') " +
                         "ORDER BY r.startDate ASC";
            TypedQuery<Reservation> query = em.createQuery(jpql, Reservation.class);
            query.setParameter("userId", userId);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Compte les réservations par statut
     * 
     * @param status Statut de la réservation
     * @return Nombre de réservations
     */
    public long countByStatus(ReservationStatus status) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT COUNT(r) FROM Reservation r WHERE r.status = :status";
            TypedQuery<Long> query = em.createQuery(jpql, Long.class);
            query.setParameter("status", status);
            return query.getSingleResult();
        } finally {
            em.close();
        }
    }
    
    /**
     * Calcule le chiffre d'affaires total
     * 
     * @return Montant total des réservations payées
     */
    public Double calculateTotalRevenue() {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT SUM(r.totalAmount) FROM Reservation r WHERE r.status IN ('PAID', 'COMPLETED')";
            TypedQuery<Double> query = em.createQuery(jpql, Double.class);
            
            Double result = query.getSingleResult();
            return result != null ? result : 0.0;
        } finally {
            em.close();
        }
    }
}