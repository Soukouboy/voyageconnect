package com.voyageconnect.dao;

import com.voyageconnect.model.Offer;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.Optional;

/**
 * DAO pour l'entité Offer (et ses sous-classes : Flight, Hotel, Circuit)
 */
public class OfferDAO extends GenericDao<Offer, Long> {
    
    public OfferDAO() {
        super(Offer.class);
    }
    
    /**
     * Trouve toutes les offres actives
     * 
     * @return Liste des offres actives
     */
    public List<Offer> findAllActive() {
        EntityManager em = getEntityManager();
        
        try {
 
            
            String jpql = "SELECT DISTINCT o FROM Offer o " +
                    "JOIN FETCH o.destination " +
                    "LEFT JOIN FETCH o.reservations " +
                    "WHERE o.active = true " +
                    "ORDER BY o.createdAt DESC";
      TypedQuery<Offer> query = em.createQuery(jpql, Offer.class);
      return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    public List<Offer> findByDestinationAndType(String destination) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT DISTINCT o FROM Offer o " +
                         "JOIN FETCH o.destination d " +  // Charge la destination
                         "WHERE o.active = true " +
                         "AND (LOWER(d.city) LIKE LOWER(:dest) OR LOWER(d.country) LIKE LOWER(:dest)) ";
            
           
            
            jpql += "ORDER BY o.createdAt DESC";
            
            TypedQuery<Offer> query = em.createQuery(jpql, Offer.class);
            query.setParameter("dest", "%" + destination + "%");
            
            
            return query.getResultList();
            
        } finally {
            em.close();
        }
    }
    

    
    
    
    public Optional<Offer> findByIdWithRelations(Long id) {
    	 EntityManager em = getEntityManager();
        try {
            Offer offer = em.createQuery(
                "SELECT o FROM Offer o " +
                "LEFT JOIN FETCH o.availabilities " +
                "LEFT JOIN FETCH o.destination d " +
                "LEFT JOIN FETCH d.offers " +
                "WHERE o.id = :id", Offer.class)
                .setParameter("id", id)
                .getSingleResult();

            return Optional.ofNullable(offer);
        } catch (Exception e) {
            return Optional.empty();
        }
    }
    
    /**
     * Trouve les offres par destination
     * 
     * @param destinationId ID de la destination
     * @return Liste des offres pour cette destination
     */
    public List<Offer> findByDestination(Long destinationId) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT o FROM Offer o WHERE o.destination.id = :destinationId AND o.active = true";
            TypedQuery<Offer> query = em.createQuery(jpql, Offer.class);
            query.setParameter("destinationId", destinationId);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Recherche des offres par mot-clé (titre, description, destination)
     * 
     * @param keyword Mot-clé de recherche
     * @return Liste des offres correspondantes
     */
    public List<Offer> searchOffers(String keyword) {
        EntityManager em = getEntityManager();
        
        try {
         
                    
            String jpql = "SELECT DISTINCT o FROM Offer o " +
                    "JOIN FETCH o.destination " +
                    "WHERE (LOWER(o.title) LIKE LOWER(:keyword) OR " +
                    "LOWER(o.description) LIKE LOWER(:keyword) OR " +
                    "LOWER(o.destination.city) LIKE LOWER(:keyword) OR " +
                    "LOWER(o.destination.country) LIKE LOWER(:keyword)) " +
                    "AND o.active = true";
      TypedQuery<Offer> query = em.createQuery(jpql, Offer.class);
      query.setParameter("keyword", "%" + keyword + "%");
      return query.getResultList();
            
        } finally {
            em.close();
        }
    }
    
 // OfferService
    public List<Offer> findHotelsWithReviews() {
    	 EntityManager em = getEntityManager();
        return em.createQuery(
            "SELECT DISTINCT h FROM Hotel h " +
            "LEFT JOIN FETCH h.reviews " +
            "WHERE h.active = true ", Offer.class)
            .getResultList();
    }
    
    /**
     * Trouve les offres dans une fourchette de prix
     * 
     * @param minPrice Prix minimum
     * @param maxPrice Prix maximum
     * @return Liste des offres dans cette fourchette
     */
    public List<Offer> findByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT o FROM Offer o WHERE " +
                         "o.basePrice BETWEEN :minPrice AND :maxPrice " +
                         "AND o.active = true " +
                         "ORDER BY o.basePrice ASC";
            TypedQuery<Offer> query = em.createQuery(jpql, Offer.class);
            query.setParameter("minPrice", minPrice);
            query.setParameter("maxPrice", maxPrice);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Trouve les offres par type (FLIGHT, HOTEL, CIRCUIT)
     * 
     * @param offerType Type d'offre
     * @return Liste des offres de ce type
     */
    public List<Offer> findByType(String offerType) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT o FROM Offer o WHERE TYPE(o) = :offerType AND o.active = true";
            TypedQuery<Offer> query = em.createQuery(jpql, Offer.class);
            query.setParameter("offerType", offerType);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Trouve les offres les plus récentes
     * 
     * @param limit Nombre d'offres à retourner
     * @return Liste des offres récentes
     */
    public List<Offer> findRecent(int limit) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT DISTINCT o FROM Offer o " +
                    "JOIN FETCH o.destination " +        
                    "WHERE o.active = true " +
                    "ORDER BY o.createdAt DESC";
            TypedQuery<Offer> query = em.createQuery(jpql, Offer.class);
            query.setMaxResults(limit);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Trouve les offres les plus populaires (avec le plus de réservations)
     * 
     * @param limit Nombre d'offres à retourner
     * @return Liste des offres populaires
     */
    public List<Offer> findMostPopular(int limit) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT o FROM Offer o " +
                         "LEFT JOIN o.reservations r " +
                         "WHERE o.active = true " +
                         "GROUP BY o " +
                         "ORDER BY COUNT(r) DESC";
            TypedQuery<Offer> query = em.createQuery(jpql, Offer.class);
            query.setMaxResults(limit);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Trouve les offres avec les meilleures notes
     * 
     * @param limit Nombre d'offres à retourner
     * @return Liste des offres avec les meilleures notes
     */
    public List<Offer> findBestRated(int limit) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT o FROM Offer o " +
                         "LEFT JOIN o.reviews r " +
                         "WHERE o.active = true " +
                         "GROUP BY o " +
                         "ORDER BY AVG(r.rating) DESC";
            TypedQuery<Offer> query = em.createQuery(jpql, Offer.class);
            query.setMaxResults(limit);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Recherche avancée d'offres avec plusieurs critères
     * 
     * @param destinationId ID de la destination (null si pas de filtre)
     * @param offerType Type d'offre (null si pas de filtre)
     * @param minPrice Prix minimum (null si pas de filtre)
     * @param maxPrice Prix maximum (null si pas de filtre)
     * @return Liste des offres correspondantes
     */
    public List<Offer> advancedSearch(Long destinationId, String offerType, 
                                     BigDecimal minPrice, BigDecimal maxPrice) {
        EntityManager em = getEntityManager();
        
        try {
            StringBuilder jpql = new StringBuilder("SELECT o FROM Offer o WHERE o.active = true");
            
            if (destinationId != null) {
                jpql.append(" AND o.destination.id = :destinationId");
            }
            if (offerType != null) {
                jpql.append(" AND TYPE(o) = :offerType");
            }
            if (minPrice != null) {
                jpql.append(" AND o.basePrice >= :minPrice");
            }
            if (maxPrice != null) {
                jpql.append(" AND o.basePrice <= :maxPrice");
            }
            
            jpql.append(" ORDER BY o.basePrice ASC");
            
            TypedQuery<Offer> query = em.createQuery(jpql.toString(), Offer.class);
            
            if (destinationId != null) {
                query.setParameter("destinationId", destinationId);
            }
            if (offerType != null) {
                query.setParameter("offerType", offerType);
            }
            if (minPrice != null) {
                query.setParameter("minPrice", minPrice);
            }
            if (maxPrice != null) {
                query.setParameter("maxPrice", maxPrice);
            }
            
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Compte les offres par destination
     * 
     * @param destinationId ID de la destination
     * @return Nombre d'offres pour cette destination
     */
    public long countByDestination(Long destinationId) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT COUNT(o) FROM Offer o WHERE o.destination.id = :destinationId AND o.active = true";
            TypedQuery<Long> query = em.createQuery(jpql, Long.class);
            query.setParameter("destinationId", destinationId);
            return query.getSingleResult();
        } finally {
            em.close();
        }
    }
}