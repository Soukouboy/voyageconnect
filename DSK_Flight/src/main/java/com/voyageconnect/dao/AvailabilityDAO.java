package com.voyageconnect.dao;

import com.voyageconnect.model.Availability;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.TypedQuery;
import java.util.Date;
import java.util.List;
import java.util.Optional;

/**
 * DAO pour l'entité Availability
 */
public class AvailabilityDAO extends GenericDao<Availability, Long> {
    
    public AvailabilityDAO() {
        super(Availability.class);
    }
    
    /**
     * Trouve les disponibilités pour une offre
     * 
     * @param offerId ID de l'offre
     * @return Liste des disponibilités
     */
    public List<Availability> findByOffer(Long offerId) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT a FROM Availability a WHERE a.offer.id = :offerId ORDER BY a.availableDate ASC";
            TypedQuery<Availability> query = em.createQuery(jpql, Availability.class);
            query.setParameter("offerId", offerId);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Trouve la disponibilité pour une offre à une date précise
     * 
     * @param offerId ID de l'offre
     * @param date Date
     * @return Optional contenant la disponibilité si trouvée
     */
    public Optional<Availability> findByOfferAndDate(Long offerId, Date date) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT a FROM Availability a WHERE a.offer.id = :offerId AND a.availableDate = :date";
            TypedQuery<Availability> query = em.createQuery(jpql, Availability.class);
            query.setParameter("offerId", offerId);
            query.setParameter("date", date);
            
            Availability availability = query.getSingleResult();
            return Optional.of(availability);
            
        } catch (NoResultException e) {
            return Optional.empty();
        } finally {
            em.close();
        }
    }
    
    /**
     * Vérifie la disponibilité pour une offre à une date
     * 
     * @param offerId ID de l'offre
     * @param date Date
     * @param numberOfPersons Nombre de personnes
     * @return true si disponible
     */
    public boolean checkAvailability(Long offerId, Date date, int numberOfPersons) {
        Optional<Availability> availability = findByOfferAndDate(offerId, date);
        
        if (availability.isPresent()) {
            return availability.get().hasAvailability(numberOfPersons);
        }
        
        return false;
    }
    
    /**
     * Trouve les disponibilités avec des places disponibles
     * 
     * @param offerId ID de l'offre
     * @return Liste des disponibilités avec places disponibles
     */
    public List<Availability> findAvailableForOffer(Long offerId) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT a FROM Availability a WHERE " +
                         "a.offer.id = :offerId AND " +
                         "a.spotsAvailable > 0 AND " +
                         "a.availableDate >= CURRENT_DATE " +
                         "ORDER BY a.availableDate ASC";
            TypedQuery<Availability> query = em.createQuery(jpql, Availability.class);
            query.setParameter("offerId", offerId);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Trouve les disponibilités dans une période
     * 
     * @param offerId ID de l'offre
     * @param startDate Date de début
     * @param endDate Date de fin
     * @return Liste des disponibilités
     */
    public List<Availability> findByOfferAndDateRange(Long offerId, Date startDate, Date endDate) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT a FROM Availability a WHERE " +
                         "a.offer.id = :offerId AND " +
                         "a.availableDate BETWEEN :startDate AND :endDate " +
                         "ORDER BY a.availableDate ASC";
            TypedQuery<Availability> query = em.createQuery(jpql, Availability.class);
            query.setParameter("offerId", offerId);
            query.setParameter("startDate", startDate);
            query.setParameter("endDate", endDate);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Compte les places totales disponibles pour une offre
     * 
     * @param offerId ID de l'offre
     * @return Nombre total de places disponibles
     */
    public long countTotalSpotsAvailable(Long offerId) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT SUM(a.spotsAvailable) FROM Availability a WHERE " +
                         "a.offer.id = :offerId AND a.availableDate >= CURRENT_DATE";
            TypedQuery<Long> query = em.createQuery(jpql, Long.class);
            query.setParameter("offerId", offerId);
            
            Long result = query.getSingleResult();
            return result != null ? result : 0L;
        } finally {
            em.close();
        }
    }
}