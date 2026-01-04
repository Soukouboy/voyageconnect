package com.voyageconnect.model;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;

/**
 * Entité représentant un avis client sur une offre
 */
@Entity
@Table(name = "reviews")
public class Review implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    // ========================
    // ATTRIBUTS
    // ========================
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    /**
     * Note de 1 à 5 étoiles
     * @Column avec contrainte CHECK en BDD
     */
    @Column(name = "rating", nullable = false)
    private Integer rating;
    
    @Lob
    @Column(name = "comment")
    private String comment;
    
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "created_at", nullable = false, updatable = false)
    private Date createdAt;
    
    /**
     * Vérifié = l'utilisateur a vraiment réservé et effectué ce voyage
     */
    @Column(name = "verified", nullable = false)
    private boolean verified = false;
    
    // ========================
    // RELATIONS
    // ========================
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "offer_id", nullable = false)
    private Offer offer;
    
    // ========================
    // MÉTHODES LIFECYCLE JPA
    // ========================
    
    @PrePersist
    protected void onCreate() {
        this.createdAt = new Date();
    }
    
    // ========================
    // CONSTRUCTEURS
    // ========================
    
    public Review() {
    }
    
    public Review(User user, Offer offer, Integer rating, String comment) {
        this.user = user;
        this.offer = offer;
        this.rating = rating;
        this.comment = comment;
        this.verified = false;
    }
    
    // ========================
    // MÉTHODES MÉTIER
    // ========================
    
    /**
     * Valide la note (doit être entre 1 et 5)
     */
    public boolean isValidRating() {
        return rating != null && rating >= 1 && rating <= 5;
    }
    
    /**
     * Marque l'avis comme vérifié
     */
    public void verify() {
        this.verified = true;
    }
    
    /**
     * Retourne les étoiles sous forme de chaîne
     * Exemple : rating = 4 → "★★★★☆"
     */
    public String getStarsDisplay() {
        if (rating == null || rating < 1 || rating > 5) {
            return "☆☆☆☆☆";
        }
        StringBuilder stars = new StringBuilder();
        for (int i = 1; i <= 5; i++) {
            stars.append(i <= rating ? "★" : "☆");
        }
        return stars.toString();
    }
    
    /**
     * Vérifie si l'avis est positif (4 ou 5 étoiles)
     */
    public boolean isPositive() {
        return rating != null && rating >= 4;
    }
    
    /**
     * Vérifie si l'avis est négatif (1 ou 2 étoiles)
     */
    public boolean isNegative() {
        return rating != null && rating <= 2;
    }
    
    /**
     * Vérifie si l'avis a un commentaire
     */
    public boolean hasComment() {
        return comment != null && !comment.trim().isEmpty();
    }
    
    /**
     * Retourne un extrait du commentaire (150 premiers caractères)
     */
    public String getCommentExcerpt() {
        if (!hasComment()) {
            return "";
        }
        if (comment.length() <= 150) {
            return comment;
        }
        return comment.substring(0, 150) + "...";
    }
    
    /**
     * Calcule le nombre de jours depuis la création de l'avis
     */
    public int getDaysSinceCreation() {
        if (createdAt == null) {
            return 0;
        }
        long diffInMillis = new Date().getTime() - createdAt.getTime();
        return (int) (diffInMillis / (1000 * 60 * 60 * 24));
    }
    
    /**
     * Vérifie si l'avis est récent (moins de 7 jours)
     */
    public boolean isRecent() {
        return getDaysSinceCreation() <= 7;
    }
    
    // ========================
    // GETTERS & SETTERS
    // ========================
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Integer getRating() {
        return rating;
    }
    
    public void setRating(Integer rating) {
        // Validation de la note
        if (rating != null && (rating < 1 || rating > 5)) {
            throw new IllegalArgumentException("La note doit être entre 1 et 5");
        }
        this.rating = rating;
    }
    
    public String getComment() {
        return comment;
    }
    
    public void setComment(String comment) {
        this.comment = comment;
    }
    
    public Date getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }
    
    public boolean isVerified() {
        return verified;
    }
    
    public void setVerified(boolean verified) {
        this.verified = verified;
    }
    
    public User getUser() {
        return user;
    }
    
    public void setUser(User user) {
        this.user = user;
    }
    
    public Offer getOffer() {
        return offer;
    }
    
    public void setOffer(Offer offer) {
        this.offer = offer;
    }
    
    // ========================
    // MÉTHODES UTILITAIRES
    // ========================
    
    @Override
    public String toString() {
        return "Review{" +
                "id=" + id +
                ", rating=" + rating +
                ", verified=" + verified +
                ", createdAt=" + createdAt +
                ", user=" + (user != null ? user.getFullName() : "null") +
                '}';
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Review review = (Review) o;
        return id != null && id.equals(review.id);
    }
    
    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}