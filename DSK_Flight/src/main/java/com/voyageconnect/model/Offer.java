package com.voyageconnect.model;

import javax.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/**
 * Classe abstraite représentant une offre de voyage
 * Les sous-classes sont : Flight, Hotel, Circuit
 * 
 * HÉRITAGE JPA :
 * @Inheritance : Définit la stratégie d'héritage
 * SINGLE_TABLE : Toutes les sous-classes dans UNE SEULE table
 *                (colonnes NULL pour les attributs non utilisés)
 * 
 * @DiscriminatorColumn : Colonne qui indique le type d'offre
 * name = "offer_type" : nom de la colonne discriminante
 * Les valeurs seront : "FLIGHT", "HOTEL", "CIRCUIT"
 */
@Entity
@Table(name = "offers")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "offer_type", discriminatorType = DiscriminatorType.STRING)
public abstract class Offer implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    // ========================
    // ATTRIBUTS COMMUNS
    // ========================
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected Long id;
    
    @Column(name = "title", nullable = false, length = 255)
    protected String title;
    
    @Lob
    @Column(name = "description")
    private String description;
    
    /**
     * BigDecimal est utilisé pour les montants financiers
     * Plus précis que double/float (évite les erreurs d'arrondi)
     * 
     * precision = 10 : 10 chiffres au total
     * scale = 2 : 2 chiffres après la virgule
     * Exemple : 99999999.99
     */
    @Column(name = "base_price", nullable = false, precision = 10, scale = 2)
    protected double basePrice;
    
    @Column(name = "image_url", length = 500)
    protected String imageUrl;
    
    @Column(name = "active", nullable = false)
    protected boolean active = true;
    
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "created_at", nullable = false, updatable = false)
    protected Date createdAt;
    
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "updated_at")
    protected Date updatedAt;
    
    // ========================
    // RELATIONS
    // ========================
    
    /**
     * RELATION MANY-TO-ONE avec Destination
     * Plusieurs offres peuvent appartenir à une même destination
     * 
     * fetch = FetchType.LAZY : La destination n'est chargée que si on y accède
     *                          (optimisation des performances)
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "destination_id", nullable = false)
    private Destination destination;
    
    /**
     * RELATION ONE-TO-MANY avec Availability
     */
    @OneToMany(mappedBy = "offer", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Availability> availabilities = new HashSet<>();
    
    /**
     * RELATION ONE-TO-MANY avec Reservation
     */
    @OneToMany(mappedBy = "offer", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Reservation> reservations = new HashSet<>();
    
    /**
     * RELATION ONE-TO-MANY avec Review
     */
    @OneToMany(mappedBy = "offer", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Review> reviews = new HashSet<>();
    
    // ========================
    // MÉTHODES LIFECYCLE JPA
    // ========================
    
    @PrePersist
    protected void onCreate() {
        this.createdAt = new Date();
        this.updatedAt = new Date();
    }
    
    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = new Date();
    }
    
    // ========================
    // CONSTRUCTEURS
    // ========================
    
    public Offer() {
    }
    
    public Offer(String title, String description, double basePrice, Destination destination) {
        this.title = title;
        this.description = description;
        this.basePrice = basePrice;
        this.destination = destination;
        this.active = true;
    }
    
    // ========================
    // MÉTHODES MÉTIER
    // ========================
    
    /**
     * Calcule le nombre d'avis
     */
    
    @Transient   // pas de colonne en base
    public String getType() {
        return this.getClass().getSimpleName();   // Flight, Hotel, Circuit
    }
    
    public int getReviewCount() {
        return reviews.size();
    }
    
    /**
     * Calcule la note moyenne des avis
     */
    public double getAverageRating() {
        if (reviews.isEmpty()) {
            return 0.0;
        }
        return reviews.stream()
                .mapToInt(Review::getRating)
                .average()
                .orElse(0.0);
    }
    
    /**
     * Vérifie si l'offre est disponible à une date donnée
     */
    public boolean isAvailableOn(Date date) {
        return availabilities.stream()
                .anyMatch(a -> a.getAvailableDate().equals(date) && a.getSpotsAvailable() > 0);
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
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public double getBasePrice() {
        return basePrice;
    }
    
    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;
    }
    
    public String getImageUrl() {
        return imageUrl;
    }
    
    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
    
    public boolean isActive() {
        return active;
    }
    
    public void setActive(boolean active) {
        this.active = active;
    }
    
    public Date getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }
    
    public Date getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(Date updatedAt) {
        this.updatedAt = updatedAt;
    }
    
    public Destination getDestination() {
        return destination;
    }
    
    public void setDestination(Destination destination) {
        this.destination = destination;
    }
    
    public Set<Availability> getAvailabilities() {
        return availabilities;
    }
    
    public void setAvailabilities(Set<Availability> availabilities) {
        this.availabilities = availabilities;
    }
    
    public Set<Reservation> getReservations() {
        return reservations;
    }
    
    public void setReservations(Set<Reservation> reservations) {
        this.reservations = reservations;
    }
    
    public Set<Review> getReviews() {
        return reviews;
    }
    
    public void setReviews(Set<Review> reviews) {
        this.reviews = reviews;
    }
    
    // ========================
    // MÉTHODES UTILITAIRES
    // ========================
    
    @Override
    public String toString() {
        return "Offer{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", basePrice=" + basePrice +
                ", active=" + active +
                '}';
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Offer offer = (Offer) o;
        return id != null && id.equals(offer.id);
    }
    
    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}