package com.voyageconnect.dao;

import com.voyageconnect.model.Review;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import java.util.List;

/**
 * DAO pour l'entité Review
 */
public class ReviewDAO extends GenericDao<Review, Long> {
    
    public ReviewDAO() {
        super(Review.class);
    }
    
    /**
     * Trouve tous les avis d'un utilisateur
     * 
     * @param userId ID de l'utilisateur
     * @return Liste des avis
     */
    public List<Review> findByUser(Long userId) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT r FROM Review r WHERE r.user.id = :userId ORDER BY r.createdAt DESC";
            TypedQuery<Review> query = em.createQuery(jpql, Review.class);
            query.setParameter("userId", userId);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Trouve tous les avis pour une offre
     * 
     * @param offerId ID de l'offre
     * @return Liste des avis
     */
    public List<Review> findByOffer(Long offerId) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT r FROM Review r WHERE r.offer.id = :offerId ORDER BY r.createdAt DESC";
            TypedQuery<Review> query = em.createQuery(jpql, Review.class);
            query.setParameter("offerId", offerId);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Trouve les avis vérifiés pour une offre
     * 
     * @param offerId ID de l'offre
     * @return Liste des avis vérifiés
     */
    public List<Review> findVerifiedByOffer(Long offerId) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT r FROM Review r WHERE r.offer.id = :offerId AND r.verified = true ORDER BY r.createdAt DESC";
            TypedQuery<Review> query = em.createQuery(jpql, Review.class);
            query.setParameter("offerId", offerId);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Trouve les avis par note
     * 
     * @param rating Note (1 à 5)
     * @return Liste des avis
     */
    public List<Review> findByRating(int rating) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT r FROM Review r WHERE r.rating = :rating ORDER BY r.createdAt DESC";
            TypedQuery<Review> query = em.createQuery(jpql, Review.class);
            query.setParameter("rating", rating);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Trouve les avis positifs (4 ou 5 étoiles) pour une offre
     * 
     * @param offerId ID de l'offre
     * @return Liste des avis positifs
     */
    public List<Review> findPositiveByOffer(Long offerId) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT r FROM Review r WHERE r.offer.id = :offerId AND r.rating >= 4 ORDER BY r.createdAt DESC";
            TypedQuery<Review> query = em.createQuery(jpql, Review.class);
            query.setParameter("offerId", offerId);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Trouve les avis négatifs (1 ou 2 étoiles) pour une offre
     * 
     * @param offerId ID de l'offre
     * @return Liste des avis négatifs
     */
    public List<Review> findNegativeByOffer(Long offerId) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT r FROM Review r WHERE r.offer.id = :offerId AND r.rating <= 2 ORDER BY r.createdAt DESC";
            TypedQuery<Review> query = em.createQuery(jpql, Review.class);
            query.setParameter("offerId", offerId);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Trouve les avis récents (derniers jours)
     * 
     * @param days Nombre de jours
     * @return Liste des avis récents
     */
    public List<Review> findRecent(int days) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT r FROM Review r WHERE " +
                         "r.createdAt >= :sinceDate " +
                         "ORDER BY r.createdAt DESC";
            TypedQuery<Review> query = em.createQuery(jpql, Review.class);
            
            // Calculer la date limite (même logique que ReservationDAO)
            java.util.Date sinceDate = new java.util.Date(System.currentTimeMillis() - (days * 24L * 60 * 60 * 1000));
            query.setParameter("sinceDate", sinceDate);
            
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Calcule la note moyenne pour une offre
     * 
     * @param offerId ID de l'offre
     * @return Note moyenne (0.0 si pas d'avis)
     */
    public Double calculateAverageRating(Long offerId) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT AVG(r.rating) FROM Review r WHERE r.offer.id = :offerId";
            TypedQuery<Double> query = em.createQuery(jpql, Double.class);
            query.setParameter("offerId", offerId);
            
            Double result = query.getSingleResult();
            return result != null ? result : 0.0;
        } finally {
            em.close();
        }
    }
    
    /**
     * Compte le nombre d'avis pour une offre
     * 
     * @param offerId ID de l'offre
     * @return Nombre d'avis
     */
    public long countByOffer(Long offerId) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT COUNT(r) FROM Review r WHERE r.offer.id = :offerId";
            TypedQuery<Long> query = em.createQuery(jpql, Long.class);
            query.setParameter("offerId", offerId);
            return query.getSingleResult();
        } finally {
            em.close();
        }
    }
    
    /**
     * Compte les avis vérifiés pour une offre
     * 
     * @param offerId ID de l'offre
     * @return Nombre d'avis vérifiés
     */
    public long countVerifiedByOffer(Long offerId) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT COUNT(r) FROM Review r WHERE r.offer.id = :offerId AND r.verified = true";
            TypedQuery<Long> query = em.createQuery(jpql, Long.class);
            query.setParameter("offerId", offerId);
            return query.getSingleResult();
        } finally {
            em.close();
        }
    }
    
    /**
     * Trouve les avis non vérifiés (pour modération admin)
     * 
     * @return Liste des avis non vérifiés
     */
    public List<Review> findUnverified() {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT r FROM Review r WHERE r.verified = false ORDER BY r.createdAt DESC";
            TypedQuery<Review> query = em.createQuery(jpql, Review.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
}