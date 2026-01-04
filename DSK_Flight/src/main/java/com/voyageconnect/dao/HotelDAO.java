package com.voyageconnect.dao;

import com.voyageconnect.model.Hotel;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import java.util.List;

/**
 * DAO pour l'entité Hotel
 */
public class HotelDAO extends GenericDao<Hotel, Long> {
    
    public HotelDAO() {
        super(Hotel.class);
    }
    
    /**
     * Trouve les hôtels par nombre d'étoiles
     * 
     * @param stars Nombre d'étoiles (1 à 5)
     * @return Liste des hôtels avec ce nombre d'étoiles
     */
    public List<Hotel> findByStars(int stars) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT h FROM Hotel h WHERE h.stars = :stars AND h.active = true";
            TypedQuery<Hotel> query = em.createQuery(jpql, Hotel.class);
            query.setParameter("stars", stars);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Trouve les hôtels avec au minimum un certain nombre d'étoiles
     * 
     * @param minStars Nombre minimum d'étoiles
     * @return Liste des hôtels
     */
    public List<Hotel> findByMinStars(int minStars) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT h FROM Hotel h WHERE h.stars >= :minStars AND h.active = true ORDER BY h.stars DESC";
            TypedQuery<Hotel> query = em.createQuery(jpql, Hotel.class);
            query.setParameter("minStars", minStars);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Trouve les hôtels de luxe (4 ou 5 étoiles)
     * 
     * @return Liste des hôtels de luxe
     */
    public List<Hotel> findLuxuryHotels() {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT h FROM Hotel h WHERE h.stars >= 4 AND h.active = true ORDER BY h.stars DESC";
            TypedQuery<Hotel> query = em.createQuery(jpql, Hotel.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Recherche d'hôtels par nom
     * 
     * @param hotelName Nom de l'hôtel
     * @return Liste des hôtels correspondants
     */
    public List<Hotel> searchByName(String hotelName) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT h FROM Hotel h WHERE LOWER(h.hotelName) LIKE LOWER(:name) AND h.active = true";
            TypedQuery<Hotel> query = em.createQuery(jpql, Hotel.class);
            query.setParameter("name", "%" + hotelName + "%");
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Recherche d'hôtels avec critères multiples
     * 
     * @param destinationId ID de la destination (optionnel)
     * @param minStars Nombre minimum d'étoiles (optionnel)
     * @return Liste des hôtels correspondants
     */
    public List<Hotel> searchHotels(Long destinationId, Integer minStars) {
        EntityManager em = getEntityManager();
        
        try {
            StringBuilder jpql = new StringBuilder("SELECT h FROM Hotel h WHERE h.active = true");
            
            if (destinationId != null) {
                jpql.append(" AND h.destination.id = :destinationId");
            }
            if (minStars != null) {
                jpql.append(" AND h.stars >= :minStars");
            }
            
            jpql.append(" ORDER BY h.stars DESC, h.basePrice ASC");
            
            TypedQuery<Hotel> query = em.createQuery(jpql.toString(), Hotel.class);
            
            if (destinationId != null) {
                query.setParameter("destinationId", destinationId);
            }
            if (minStars != null) {
                query.setParameter("minStars", minStars);
            }
            
            return query.getResultList();
        } finally {
            em.close();
        }
    }
}