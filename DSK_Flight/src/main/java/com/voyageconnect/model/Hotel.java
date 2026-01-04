package com.voyageconnect.model;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Entité représentant un hôtel
 * Hérite de Offer
 */
@Entity
@DiscriminatorValue("HOTEL")
public class Hotel extends Offer {
    
    private static final long serialVersionUID = 1L;
    
    // ========================
    // ATTRIBUTS SPÉCIFIQUES AUX HÔTELS
    // ========================
    
    @Column(name = "hotel_name", length = 255)
    private String hotelName;
    
    @Column(name = "stars")
    private Integer stars; // Nombre d'étoiles (1 à 5)
    
    @Column(name = "address", length = 500)
    private String address;
    
    /**
     * Équipements de l'hôtel stockés en JSON
     * Exemple : ["WiFi", "Piscine", "Spa", "Restaurant", "Parking"]
     * 
     * @Lob : Pour stocker une chaîne longue
     * En pratique, on stockera une chaîne JSON qu'on parsera au besoin
     */
    @Lob
    @Column(name = "amenities")
    private String amenities; // Format JSON
    
    // ========================
    // CONSTRUCTEURS
    // ========================
    
    public Hotel() {
        super();
    }
    
    public Hotel(String title, String description, double basePrice, Destination destination,
                 String hotelName, Integer stars, String address) {
        super(title, description, basePrice, destination);
        this.hotelName = hotelName;
        this.stars = stars;
        this.address = address;
    }
    
    // ========================
    // MÉTHODES MÉTIER
    // ========================
    
    /**
     * Parse les équipements depuis le JSON
     * Retourne une liste vide si amenities est null
     */
    public List<String> getAmenitiesList() {
        if (amenities == null || amenities.isEmpty()) {
            return new ArrayList<>();
        }
        
        // Parse simple du JSON (format: ["WiFi", "Piscine", "Spa"])
        // En production, utiliser Jackson ou Gson pour un parsing robuste
        String cleaned = amenities.replaceAll("[\\[\\]\"]", "");
        List<String> list = new ArrayList<>();
        if (!cleaned.isEmpty()) {
            String[] items = cleaned.split(",");
            for (String item : items) {
                list.add(item.trim());
            }
        }
        return list;
    }
    
    /**
     * Définit les équipements à partir d'une liste
     * Convertit en JSON simple
     */
    public void setAmenitiesList(List<String> amenitiesList) {
        if (amenitiesList == null || amenitiesList.isEmpty()) {
            this.amenities = "[]";
            return;
        }
        
        // Conversion simple en JSON
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < amenitiesList.size(); i++) {
            sb.append("\"").append(amenitiesList.get(i)).append("\"");
            if (i < amenitiesList.size() - 1) {
                sb.append(",");
            }
        }
        sb.append("]");
        this.amenities = sb.toString();
    }
    
    /**
     * Vérifie si l'hôtel a un équipement spécifique
     */
    public boolean hasAmenity(String amenity) {
        return getAmenitiesList().contains(amenity);
    }
    
    /**
     * Retourne l'hôtel avec ses étoiles
     * Exemple : "Hôtel Marrakech Palace ★★★★★"
     */
    public String getHotelWithStars() {
        StringBuilder sb = new StringBuilder(hotelName);
        if (stars != null && stars > 0) {
            sb.append(" ");
            for (int i = 0; i < stars; i++) {
                sb.append("★");
            }
        }
        return sb.toString();
    }
    
    /**
     * Vérifie si c'est un hôtel de luxe (4 ou 5 étoiles)
     */
    public boolean isLuxury() {
        return stars != null && stars >= 4;
    }
    
    // ========================
    // GETTERS & SETTERS
    // ========================
    
    public String getHotelName() {
        return hotelName;
    }
    
    public void setHotelName(String hotelName) {
        this.hotelName = hotelName;
    }
    
    public Integer getStars() {
        return stars;
    }
    
    public void setStars(Integer stars) {
        this.stars = stars;
    }
    
    public String getAddress() {
        return address;
    }
    
    public void setAddress(String address) {
        this.address = address;
    }
    
    public String getAmenities() {
        return amenities;
    }
    
    public void setAmenities(String amenities) {
        this.amenities = amenities;
    }
    
    // ========================
    // MÉTHODES UTILITAIRES
    // ========================
    
    @Override
    public String toString() {
        return "Hotel{" +
                "id=" + getId() +
                ", title='" + getTitle() + '\'' +
                ", hotelName='" + hotelName + '\'' +
                ", stars=" + stars +
                ", address='" + address + '\'' +
                ", price=" + getBasePrice() +
                '}';
    }
}