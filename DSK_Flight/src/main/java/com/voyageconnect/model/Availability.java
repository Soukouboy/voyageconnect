package com.voyageconnect.model;

import javax.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * Entité représentant la disponibilité d'une offre à une date donnée
 * Gère les places disponibles et les variations de prix
 */
@Entity
@Table(name = "availabilities",
       uniqueConstraints = @UniqueConstraint(columnNames = {"offer_id", "available_date"}))
public class Availability implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    // ========================
    // ATTRIBUTS
    // ========================
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    /**
     * Date de disponibilité
     * @Temporal(TemporalType.DATE) : Stocke uniquement la date (pas l'heure)
     */
    @Temporal(TemporalType.DATE)
    @Column(name = "available_date", nullable = false)
    private Date availableDate;
    
    @Column(name = "spots_available", nullable = false)
    private Integer spotsAvailable; // Places disponibles
    
    @Column(name = "spots_total", nullable = false)
    private Integer spotsTotal; // Capacité totale
    
    /**
     * Modificateur de prix (supplément ou réduction)
     * Exemple : 
     * - 50.00 = supplément de 50€ (haute saison)
     * - -20.00 = réduction de 20€ (promo)
     * - 0.00 = prix normal
     */
    @Column(name = "price_modifier", precision = 10, scale = 2)
    private Double priceModifier = 0.0;
    
    // ========================
    // RELATIONS
    // ========================
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "offer_id", nullable = false)
    private Offer offer;
    
    // ========================
    // CONSTRUCTEURS
    // ========================
    
    public Availability() {
    }
    
    public Availability(Date availableDate, Integer spotsAvailable, Integer spotsTotal) {
        this.availableDate = availableDate;
        this.spotsAvailable = spotsAvailable;
        this.spotsTotal = spotsTotal;
        this.priceModifier =  0.0;
    }
    
    // ========================
    // MÉTHODES MÉTIER
    // ========================
    
    /**
     * Vérifie s'il reste des places disponibles
     */
    public boolean hasAvailability() {
        return spotsAvailable != null && spotsAvailable > 0;
    }
    
    /**
     * Vérifie s'il y a assez de places pour un nombre donné de personnes
     */
    public boolean hasAvailability(int numberOfPersons) {
        return spotsAvailable != null && spotsAvailable >= numberOfPersons;
    }
    
    /**
     * Réserve un certain nombre de places
     * Retourne true si la réservation a réussi, false sinon
     */
    public boolean reserveSpots(int numberOfPersons) {
        if (!hasAvailability(numberOfPersons)) {
            return false;
        }
        spotsAvailable -= numberOfPersons;
        return true;
    }
    
    /**
     * Libère des places (en cas d'annulation)
     */
    public void releaseSpots(int numberOfPersons) {
        spotsAvailable += numberOfPersons;
        // S'assurer qu'on ne dépasse pas la capacité totale
        if (spotsAvailable > spotsTotal) {
            spotsAvailable = spotsTotal;
        }
    }
    
    
    /**
     * Calcule le prix final avec le modificateur
     */
  
    
    /**
     * Calcule le taux d'occupation (en pourcentage)
     */
    public double getOccupancyRate() {
        if (spotsTotal == null || spotsTotal == 0) {
            return 0.0;
        }
        int occupiedSpots = spotsTotal - (spotsAvailable != null ? spotsAvailable : 0);
        return (occupiedSpots * 100.0) / spotsTotal;
    }
    
    /**
     * Vérifie si la disponibilité est presque complète (> 80% occupé)
     */
    public boolean isAlmostFull() {
        return getOccupancyRate() > 80.0;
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
    
    public Date getAvailableDate() {
        return availableDate;
    }
    
    public void setAvailableDate(Date availableDate) {
        this.availableDate = availableDate;
    }
    
    public Integer getSpotsAvailable() {
        return spotsAvailable;
    }
    
    public void setSpotsAvailable(Integer spotsAvailable) {
        this.spotsAvailable = spotsAvailable;
    }
    
    public Integer getSpotsTotal() {
        return spotsTotal;
    }
    
    public void setSpotsTotal(Integer spotsTotal) {
        this.spotsTotal = spotsTotal;
    }
    
    public Double getPriceModifier() {
        return priceModifier;
    }
    
    public void setPriceModifier(Double priceModifier) {
        this.priceModifier = priceModifier;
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
        return "Availability{" +
                "id=" + id +
                ", availableDate=" + availableDate +
                ", spotsAvailable=" + spotsAvailable +
                ", spotsTotal=" + spotsTotal +
                ", priceModifier=" + priceModifier +
                '}';
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Availability that = (Availability) o;
        return id != null && id.equals(that.id);
    }
    
    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}