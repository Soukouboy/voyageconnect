package com.voyageconnect.model;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Entité représentant un circuit touristique
 * Hérite de Offer
 */
@Entity
@DiscriminatorValue("CIRCUIT")
public class Circuit extends Offer {
    
    private static final long serialVersionUID = 1L;
    
    // ========================
    // ATTRIBUTS SPÉCIFIQUES AUX CIRCUITS
    // ========================
    
    @Column(name = "duration_days")
    private Integer durationDays; // Durée en jours (ex: 7 jours / 6 nuits)
    
    @Column(name = "difficulty", length = 50)
    private String difficulty; // "EASY", "MODERATE", "DIFFICULT"
    
    /**
     * RELATION ONE-TO-MANY avec CircuitStep
     * Un circuit est composé de plusieurs étapes
     * 
     * cascade = CascadeType.ALL : Les opérations se propagent aux étapes
     * orphanRemoval = true : Si on retire une étape, elle est supprimée de la BDD
     */
    @OneToMany(mappedBy = "circuit", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("dayNumber ASC") // Tri par numéro de jour
    private List<CircuitStep> steps = new ArrayList<>();
    
    // ========================
    // CONSTRUCTEURS
    // ========================
    
    public Circuit() {
        super();
    }
    
    public Circuit(String title, String description, double basePrice, Destination destination,
                   Integer durationDays, String difficulty) {
        super(title, description, basePrice, destination);
        this.durationDays = durationDays;
        this.difficulty = difficulty;
    }
    
    // ========================
    // MÉTHODES MÉTIER
    // ========================
    
    /**
     * Ajoute une étape au circuit
     */
    public void addStep(CircuitStep step) {
        steps.add(step);
        step.setCircuit(this);
    }
    
    /**
     * Retire une étape du circuit
     */
    public void removeStep(CircuitStep step) {
        steps.remove(step);
        step.setCircuit(null);
    }
    
    /**
     * Retourne le nombre d'étapes
     */
    public int getStepCount() {
        return steps.size();
    }
    
    /**
     * Retourne la durée en format lisible
     * Exemple : "7 jours / 6 nuits"
     */
    public String getDurationFormatted() {
        if (durationDays == null || durationDays == 0) {
            return "Durée non spécifiée";
        }
        int nights = durationDays - 1;
        return durationDays + " jours / " + nights + " nuits";
    }
    
    /**
     * Vérifie si le circuit est adapté aux débutants
     */
    public boolean isSuitableForBeginners() {
        return "EASY".equalsIgnoreCase(difficulty);
    }
    
    /**
     * Retourne toutes les locations visitées
     */
    public List<String> getAllLocations() {
        List<String> locations = new ArrayList<>();
        for (CircuitStep step : steps) {
            if (step.getLocation() != null && !locations.contains(step.getLocation())) {
                locations.add(step.getLocation());
            }
        }
        return locations;
    }
    
    /**
     * Retourne l'itinéraire simplifié
     * Exemple : "Paris → Lyon → Marseille → Nice"
     */
    public String getItinerarySummary() {
        List<String> locations = getAllLocations();
        return String.join(" → ", locations);
    }
    
    // ========================
    // GETTERS & SETTERS
    // ========================
    
    public Integer getDurationDays() {
        return durationDays;
    }
    
    public void setDurationDays(Integer durationDays) {
        this.durationDays = durationDays;
    }
    
    public String getDifficulty() {
        return difficulty;
    }
    
    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }
    
    public List<CircuitStep> getSteps() {
        return steps;
    }
    
    public void setSteps(List<CircuitStep> steps) {
        this.steps = steps;
    }
    
    // ========================
    // MÉTHODES UTILITAIRES
    // ========================
    
    @Override
    public String toString() {
        return "Circuit{" +
                "id=" + getId() +
                ", title='" + getTitle() + '\'' +
                ", durationDays=" + durationDays +
                ", difficulty='" + difficulty + '\'' +
                ", stepCount=" + getStepCount() +
                ", price=" + getBasePrice() +
                '}';
    }
}