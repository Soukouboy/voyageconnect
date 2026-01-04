package com.voyageconnect.model;

 

import javax.persistence.*;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

/**
 * Entité représentant une destination de voyage
 */
@Entity
@Table(name = "destinations")
public class Destination implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    // ========================
    // ATTRIBUTS
    // ========================
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "country", nullable = false, length = 100)
    private String country;
    
    @Column(name = "city", nullable = false, length = 100)
    private String city;
    
    @Column(name = "region", length = 100)
    private String region;
    
    /**
     * @Lob : Large Object
     * Permet de stocker du texte long (> 255 caractères)
     * Équivaut à TEXT ou LONGTEXT en MySQL
     */
    @Lob
    @Column(name = "description")
    private String description;
    
    @Column(name = "image_url", length = 500)
    private String imageUrl;
    
    // ========================
    // RELATIONS
    // ========================
    
    /**
     * RELATION ONE-TO-MANY avec Offer
     * Une destination peut avoir plusieurs offres (vols, hôtels, circuits)
     */
    @OneToMany(mappedBy = "destination", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Offer> offers = new HashSet<>();
    
    // ========================
    // CONSTRUCTEURS
    // ========================
    
    public Destination() {
    }
    
    public Destination(String country, String city, String region, String description) {
        this.country = country;
        this.city = city;
        this.region = region;
        this.description = description;
    }
    
    // ========================
    // MÉTHODES MÉTIER
    // ========================
    
    /**
     * Retourne le nom complet de la destination
     * Exemple : "Paris, Île-de-France, France"
     */
    public String getFullName() {
        StringBuilder sb = new StringBuilder();
        sb.append(city);
        if (region != null && !region.isEmpty()) {
            sb.append(", ").append(region);
        }
        sb.append(", ").append(country);
        return sb.toString();
    }
    
    /**
     * Ajoute une offre à la destination
     */
    public void addOffer(Offer offer) {
        offers.add(offer);
        offer.setDestination(this);
    }
    
    /**
     * Retire une offre de la destination
     */
    public void removeOffer(Offer offer) {
        offers.remove(offer);
        offer.setDestination(null);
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
    
    public String getCountry() {
        return country;
    }
    
    public void setCountry(String country) {
        this.country = country;
    }
    
    public String getCity() {
        return city;
    }
    
    public void setCity(String city) {
        this.city = city;
    }
    
    public String getRegion() {
        return region;
    }
    
    public void setRegion(String region) {
        this.region = region;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getImageUrl() {
        return imageUrl;
    }
    
    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
    
    public Set<Offer> getOffers() {
        return offers;
    }
    
    public void setOffers(Set<Offer> offers) {
        this.offers = offers;
    }
    
    // ========================
    // MÉTHODES UTILITAIRES
    // ========================
    
    @Override
    public String toString() {
        return "Destination{" +
                "id=" + id +
                ", country='" + country + '\'' +
                ", city='" + city + '\'' +
                ", region='" + region + '\'' +
                '}';
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Destination that = (Destination) o;
        return id != null && id.equals(that.id);
    }
    
    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}