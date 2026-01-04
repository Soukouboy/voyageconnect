package com.voyageconnect.dao;

import com.voyageconnect.model.Circuit;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import java.util.List;

/**
 * DAO pour l'entité Circuit
 */
public class CIRCUITDAO extends GenericDao<Circuit, Long> {
    
    public CIRCUITDAO() {
		super(Circuit.class);
		// TODO Auto-generated constructor stub
	}
 
    
    /**
     * Trouve les circuits par durée
     * 
     * @param durationDays Durée en jours
     * @return Liste des circuits de cette durée
     */
    public List<Circuit> findByDuration(int durationDays) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT c FROM Circuit c WHERE c.durationDays = :duration AND c.active = true";
            TypedQuery<Circuit> query = em.createQuery(jpql, Circuit.class);
            query.setParameter("duration", durationDays);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Trouve les circuits dans une fourchette de durée
     * 
     * @param minDays Durée minimale
     * @param maxDays Durée maximale
     * @return Liste des circuits
     */
    public List<Circuit> findByDurationRange(int minDays, int maxDays) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT c FROM Circuit c WHERE " +
                         "c.durationDays BETWEEN :minDays AND :maxDays " +
                         "AND c.active = true " +
                         "ORDER BY c.durationDays ASC";
            TypedQuery<Circuit> query = em.createQuery(jpql, Circuit.class);
            query.setParameter("minDays", minDays);
            query.setParameter("maxDays", maxDays);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Trouve les circuits par niveau de difficulté
     * 
     * @param difficulty Niveau de difficulté (EASY, MODERATE, DIFFICULT)
     * @return Liste des circuits de ce niveau
     */
    public List<Circuit> findByDifficulty(String difficulty) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT c FROM Circuit c WHERE LOWER(c.difficulty) = LOWER(:difficulty) AND c.active = true";
            TypedQuery<Circuit> query = em.createQuery(jpql, Circuit.class);
            query.setParameter("difficulty", difficulty);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Trouve les circuits adaptés aux débutants (EASY)
     * 
     * @return Liste des circuits faciles
     */
    public List<Circuit> findEasyCircuits() {
        return findByDifficulty("EASY");
    }
    
    /**
     * Recherche de circuits avec critères multiples
     * 
     * @param destinationId ID de la destination (optionnel)
     * @param minDays Durée minimale (optionnel)
     * @param maxDays Durée maximale (optionnel)
     * @param difficulty Niveau de difficulté (optionnel)
     * @return Liste des circuits correspondants
     */
    public List<Circuit> searchCircuits(Long destinationId, Integer minDays, 
                                       Integer maxDays, String difficulty) {
        EntityManager em = getEntityManager();
        
        try {
            StringBuilder jpql = new StringBuilder("SELECT c FROM Circuit c WHERE c.active = true");
            
            if (destinationId != null) {
                jpql.append(" AND c.destination.id = :destinationId");
            }
            if (minDays != null) {
                jpql.append(" AND c.durationDays >= :minDays");
            }
            if (maxDays != null) {
                jpql.append(" AND c.durationDays <= :maxDays");
            }
            if (difficulty != null && !difficulty.isEmpty()) {
                jpql.append(" AND LOWER(c.difficulty) = LOWER(:difficulty)");
            }
            
            jpql.append(" ORDER BY c.durationDays ASC");
            
            TypedQuery<Circuit> query = em.createQuery(jpql.toString(), Circuit.class);
            
            if (destinationId != null) {
                query.setParameter("destinationId", destinationId);
            }
            if (minDays != null) {
                query.setParameter("minDays", minDays);
            }
            if (maxDays != null) {
                query.setParameter("maxDays", maxDays);
            }
            if (difficulty != null && !difficulty.isEmpty()) {
                query.setParameter("difficulty", difficulty);
            }
            
            return query.getResultList();
        } finally {
            em.close();
        }
    }
}