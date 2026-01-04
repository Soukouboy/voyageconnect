package com.voyageconnect.model;

import javax.persistence.*;
import java.io.Serializable;

/**
 * Entité représentant une étape d'un circuit touristique
 * Exemple : Jour 1 - Paris, Jour 2 - Lyon, etc.
 */
@Entity
@Table(name = "circuit_steps")
public class CircuitStep implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    // ========================
    // ATTRIBUTS
    // ========================
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "day_number", nullable = false)
    private Integer dayNumber; // Jour du circuit (1, 2, 3, ...)
    
    @Column(name = "location", nullable = false, length = 255)
    private String location; // Lieu visité (ex: "Paris", "Tour Eiffel")
    
    @Lob
    @Column(name = "description")
    private String description; // Programme détaillé de la journée
    
    @Column(name = "accommodation", length = 255)
    private String accommodation; // Hébergement (ex: "Hôtel 4★ centre-ville")
    
    // ========================
    // RELATIONS
    // ========================
    
    /**
     * RELATION MANY-TO-ONE avec Circuit
     * Plusieurs étapes appartiennent à un circuit
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "circuit_id", nullable = false)
    private Circuit circuit;
    
    // ========================
    // CONSTRUCTEURS
    // ========================
    
    public CircuitStep() {
    }
    
    public CircuitStep(Integer dayNumber, String location, String description, String accommodation) {
        this.dayNumber = dayNumber;
        this.location = location;
        this.description = description;
        this.accommodation = accommodation;
    }
    
    // ========================
    // MÉTHODES MÉTIER
    // ========================
    
    /**
     * Retourne le titre de l'étape
     * Exemple : "Jour 1 - Paris"
     */
    public String getStepTitle() {
        return "Jour " + dayNumber + " - " + location;
    }
    
    /**
     * Vérifie si c'est le premier jour
     */
    public boolean isFirstDay() {
        return dayNumber != null && dayNumber == 1;
    }
    
    /**
     * Vérifie si c'est le dernier jour du circuit
     */
    public boolean isLastDay() {
        if (circuit == null || dayNumber == null) {
            return false;
        }
        return dayNumber.equals(circuit.getDurationDays());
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
    
    public Integer getDayNumber() {
        return dayNumber;
    }
    
    public void setDayNumber(Integer dayNumber) {
        this.dayNumber = dayNumber;
    }
    
    public String getLocation() {
        return location;
    }
    
    public void setLocation(String location) {
        this.location = location;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getAccommodation() {
        return accommodation;
    }
    
    public void setAccommodation(String accommodation) {
        this.accommodation = accommodation;
    }
    
    public Circuit getCircuit() {
        return circuit;
    }
    
    public void setCircuit(Circuit circuit) {
        this.circuit = circuit;
    }
    
    // ========================
    // MÉTHODES UTILITAIRES
    // ========================
    
    @Override
    public String toString() {
        return "CircuitStep{" +
                "id=" + id +
                ", dayNumber=" + dayNumber +
                ", location='" + location + '\'' +
                ", accommodation='" + accommodation + '\'' +
                '}';
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CircuitStep that = (CircuitStep) o;
        return id != null && id.equals(that.id);
    }
    
    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}