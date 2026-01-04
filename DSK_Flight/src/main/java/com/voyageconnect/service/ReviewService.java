package com.voyageconnect.service;

import com.voyageconnect.dao.OfferDAO;
import com.voyageconnect.dao.ReservationDAO;
import com.voyageconnect.dao.ReviewDAO;
import com.voyageconnect.dao.UserDAO;
import com.voyageconnect.model.Offer;
import com.voyageconnect.model.Reservation;
import com.voyageconnect.model.Review;
import com.voyageconnect.model.User;

import java.util.List;
import java.util.Optional;

/**
 * Service pour gérer les avis clients
 */
public class ReviewService {
    
    private ReviewDAO reviewDAO;
    private UserDAO userDAO;
    private OfferDAO offerDAO;
    private ReservationDAO reservationDAO;
    
    public ReviewService() {
        this.reviewDAO = new ReviewDAO();
        this.userDAO = new UserDAO();
        this.offerDAO = new OfferDAO();
        this.reservationDAO = new ReservationDAO();
    }
    
    // ========================================
    // CRÉATION D'AVIS
    // ========================================
    
    /**
     * Crée un nouvel avis pour une offre
     */
    public Review createReview(Long userId, Long offerId, int rating, String comment) {
        // 1. Valider l'utilisateur
        Optional<User> user = userDAO.FindById(userId);
        if (!user.isPresent()) {
            throw new IllegalArgumentException("Utilisateur non trouvé");
        }
        
        // 2. Valider l'offre
        Optional<Offer> offer = offerDAO.FindById(offerId);
        if (!offer.isPresent()) {
            throw new IllegalArgumentException("Offre non trouvée");
        }
        
        // 3. Valider la note (1 à 5)
        if (rating < 1 || rating > 5) {
            throw new IllegalArgumentException("La note doit être entre 1 et 5");
        }
        
        // 4. Créer l'avis
        Review review = new Review();
        review.setUser(user.get());
        review.setOffer(offer.get());
        review.setRating(rating);
        review.setComment(comment);
        review.setVerified(false); // Non vérifié par défaut
        
        // 5. Vérifier si l'utilisateur a réservé cette offre
        boolean hasBooked = hasUserBookedOffer(userId, offerId);
        if (hasBooked) {
            review.setVerified(true); // Marquer comme vérifié
        }
        
        Review created = reviewDAO.create(review);
        
        System.out.println("✅ Avis créé : " + rating + " étoiles pour " + offer.get().getTitle());
        
        return created;
    }
    
    /**
     * Vérifie si un utilisateur a réservé une offre
     */
    private boolean hasUserBookedOffer(Long userId, Long offerId) {
        List<Reservation> reservations = reservationDAO.findByUser(userId);
        return reservations.stream()
                .anyMatch(r -> r.getOffer().getId().equals(offerId) && 
                              (r.isPaid() || r.getStatus().name().equals("COMPLETED")));
    }
    
    // ========================================
    // GESTION DES AVIS (MODÉRATION ADMIN)
    // ========================================
    
    /**
     * Vérifie manuellement un avis (par un admin)
     */
    public void verifyReview(Long reviewId) {
        Optional<Review> review = reviewDAO.FindById(reviewId);
        if (review.isPresent()) {
            Review r = review.get();
            r.verify();
            reviewDAO.update(r);
            
            System.out.println("✅ Avis vérifié : ID " + reviewId);
        }
    }
    
    /**
     * Supprime un avis (par un admin ou l'auteur)
     */
    public boolean deleteReview(Long reviewId, Long userId, boolean isAdmin) {
        Optional<Review> review = reviewDAO.FindById(reviewId);
        
        if (!review.isPresent()) {
            return false;
        }
        
        Review r = review.get();
        
        // Vérifier les permissions
        if (!isAdmin && !r.getUser().getId().equals(userId)) {
            throw new SecurityException("Vous ne pouvez supprimer que vos propres avis");
        }
        
        boolean deleted = reviewDAO.delete(reviewId);
        
        if (deleted) {
            System.out.println("✅ Avis supprimé : ID " + reviewId);
        }
        
        return deleted;
    }
    
    /**
     * Met à jour un avis
     */
    public Review updateReview(Long reviewId, Long userId, int rating, String comment) {
        Optional<Review> review = reviewDAO.FindById(reviewId);
        
        if (!review.isPresent()) {
            throw new IllegalArgumentException("Avis non trouvé");
        }
        
        Review r = review.get();
        
        // Vérifier que c'est bien l'auteur
        if (!r.getUser().getId().equals(userId)) {
            throw new SecurityException("Vous ne pouvez modifier que vos propres avis");
        }
        
        // Valider la note
        if (rating < 1 || rating > 5) {
            throw new IllegalArgumentException("La note doit être entre 1 et 5");
        }
        
        r.setRating(rating);
        r.setComment(comment);
        
        Review updated = reviewDAO.update(r);
        
        System.out.println("✅ Avis mis à jour : ID " + reviewId);
        
        return updated;
    }
    
    // ========================================
    // CONSULTATION DES AVIS
    // ========================================
    
    /**
     * Trouve un avis par ID
     */
    public Optional<Review> findById(Long id) {
        return reviewDAO.FindById(id);
    }
    
    /**
     * Trouve tous les avis d'un utilisateur
     */
    public List<Review> findByUser(Long userId) {
        return reviewDAO.findByUser(userId);
    }
    
    /**
     * Trouve tous les avis pour une offre
     */
    public List<Review> findByOffer(Long offerId) {
        return reviewDAO.findByOffer(offerId);
    }
    
    /**
     * Trouve les avis vérifiés pour une offre
     */
    public List<Review> findVerifiedByOffer(Long offerId) {
        return reviewDAO.findVerifiedByOffer(offerId);
    }
    
    /**
     * Trouve les avis positifs pour une offre (4-5 étoiles)
     */
    public List<Review> findPositiveByOffer(Long offerId) {
        return reviewDAO.findPositiveByOffer(offerId);
    }
    
    /**
     * Trouve les avis négatifs pour une offre (1-2 étoiles)
     */
    public List<Review> findNegativeByOffer(Long offerId) {
        return reviewDAO.findNegativeByOffer(offerId);
    }
    
    /**
     * Trouve les avis par note
     */
    public List<Review> findByRating(int rating) {
        return reviewDAO.findByRating(rating);
    }
    
    /**
     * Trouve les avis récents
     */
    public List<Review> findRecentReviews(int days) {
        return reviewDAO.findRecent(days);
    }
    
    /**
     * Trouve les avis non vérifiés (pour modération)
     */
    public List<Review> findUnverifiedReviews() {
        return reviewDAO.findUnverified();
    }
    
    // ========================================
    // STATISTIQUES
    // ========================================
    
    /**
     * Calcule la note moyenne pour une offre
     */
    public double calculateAverageRating(Long offerId) {
        return reviewDAO.calculateAverageRating(offerId);
    }
    
    /**
     * Compte le nombre d'avis pour une offre
     */
    public long countByOffer(Long offerId) {
        return reviewDAO.countByOffer(offerId);
    }
    
    /**
     * Compte les avis vérifiés pour une offre
     */
    public long countVerifiedByOffer(Long offerId) {
        return reviewDAO.countVerifiedByOffer(offerId);
    }
    
    /**
     * Retourne les statistiques détaillées d'une offre
     */
    public ReviewStatistics getReviewStatistics(Long offerId) {
        long totalReviews = countByOffer(offerId);
        double averageRating = calculateAverageRating(offerId);
        long verifiedReviews = countVerifiedByOffer(offerId);
        
        // Compter par note
        long rating5 = reviewDAO.findByOffer(offerId).stream().filter(r -> r.getRating() == 5).count();
        long rating4 = reviewDAO.findByOffer(offerId).stream().filter(r -> r.getRating() == 4).count();
        long rating3 = reviewDAO.findByOffer(offerId).stream().filter(r -> r.getRating() == 3).count();
        long rating2 = reviewDAO.findByOffer(offerId).stream().filter(r -> r.getRating() == 2).count();
        long rating1 = reviewDAO.findByOffer(offerId).stream().filter(r -> r.getRating() == 1).count();
        
        return new ReviewStatistics(
            totalReviews,
            averageRating,
            verifiedReviews,
            rating5,
            rating4,
            rating3,
            rating2,
            rating1
        );
    }
    
    // ========================================
    // CLASSE INTERNE POUR LES STATISTIQUES
    // ========================================
    
    /**
     * Classe pour encapsuler les statistiques d'avis
     */
    public static class ReviewStatistics {
        private long totalReviews;
        private double averageRating;
        private long verifiedReviews;
        private long rating5Count;
        private long rating4Count;
        private long rating3Count;
        private long rating2Count;
        private long rating1Count;
        
        public ReviewStatistics(long totalReviews, double averageRating, long verifiedReviews,
                               long rating5, long rating4, long rating3, long rating2, long rating1) {
            this.totalReviews = totalReviews;
            this.averageRating = averageRating;
            this.verifiedReviews = verifiedReviews;
            this.rating5Count = rating5;
            this.rating4Count = rating4;
            this.rating3Count = rating3;
            this.rating2Count = rating2;
            this.rating1Count = rating1;
        }
        
        // Getters
        public long getTotalReviews() { return totalReviews; }
        public double getAverageRating() { return averageRating; }
        public long getVerifiedReviews() { return verifiedReviews; }
        public long getRating5Count() { return rating5Count; }
        public long getRating4Count() { return rating4Count; }
        public long getRating3Count() { return rating3Count; }
        public long getRating2Count() { return rating2Count; }
        public long getRating1Count() { return rating1Count; }
        
        /**
         * Retourne le pourcentage de recommandation (4-5 étoiles)
         */
        public double getRecommendationRate() {
            if (totalReviews == 0) return 0.0;
            return ((rating5Count + rating4Count) * 100.0) / totalReviews;
        }
        
        @Override
        public String toString() {
            return "ReviewStatistics{" +
                   "total=" + totalReviews +
                   ", average=" + String.format("%.1f", averageRating) +
                   ", verified=" + verifiedReviews +
                   ", recommendation=" + String.format("%.1f", getRecommendationRate()) + "%" +
                   '}';
        }
    }
}