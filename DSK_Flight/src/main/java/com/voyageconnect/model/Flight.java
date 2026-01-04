package com.voyageconnect.model;

import com.voyageconnect.enums.FlightClass;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.Date;

/**
 * Entité représentant un vol
 * Hérite de Offer
 * 
 * @DiscriminatorValue : Valeur dans la colonne "offer_type"
 * Pour Flight, la valeur sera "FLIGHT"
 */
@Entity
@DiscriminatorValue("FLIGHT")
public class Flight extends Offer {
    
    private static final long serialVersionUID = 1L;
    
    // ========================
    // ATTRIBUTS SPÉCIFIQUES AUX VOLS
    // ========================
    
    @Column(name = "airline", length = 100)
    private String airline; // Compagnie aérienne (ex: "Royal Air Maroc")
    
    @Column(name = "flight_number", length = 20)
    private String flightNumber; // Numéro de vol (ex: "AT123")
    
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "departure_time")
    private Date departureTime;
    
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "arrival_time")
    private Date arrivalTime;
    
    @Column(name = "departure_airport", length = 100)
    private String departureAirport; // Aéroport de départ (ex: "CDG Paris")
    
    @Column(name = "arrival_airport", length = 100)
    private String arrivalAirport; // Aéroport d'arrivée (ex: "CMN Casablanca")
    
    /**
     * @Enumerated : Indique comment stocker l'enum
     * STRING : Stocke le nom de l'enum ("ECONOMY", "BUSINESS", "FIRST_CLASS")
     * ORDINAL : Stockerait l'index (0, 1, 2) - ÉVITER car si on réordonne l'enum, ça casse !
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "flight_class", length = 20)
    private FlightClass flightClass;
    
    // ========================
    // CONSTRUCTEURS
    // ========================
    
    public Flight() {
        super();
    }
    
    public Flight(String title, String description, double basePrice, Destination destination,
                  String airline, String flightNumber, Date departureTime, Date arrivalTime,
                  String departureAirport, String arrivalAirport, FlightClass flightClass) {
        super(title, description, basePrice, destination);
        this.airline = airline;
        this.flightNumber = flightNumber;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.flightClass = flightClass;
    }
    
    // ========================
    // MÉTHODES MÉTIER
    // ========================
    
    /**
     * Calcule la durée du vol en heures
     */
    public long getFlightDurationInHours() {
        if (departureTime == null || arrivalTime == null) {
            return 0;
        }
        long diffInMillis = arrivalTime.getTime() - departureTime.getTime();
        return diffInMillis / (1000 * 60 * 60); // Convertir en heures
    }
    
    /**
     * Retourne l'itinéraire complet
     * Exemple : "Paris CDG → Casablanca CMN"
     */
    public String getRoute() {
        return departureAirport + " → " + arrivalAirport;
    }
    
    /**
     * Vérifie si le vol est direct (pas d'escale)
     * Pour simplifier, on considère tous les vols comme directs
     * Dans un vrai système, il faudrait une liste d'escales
     */
    public boolean isDirect() {
        return true; // Simplification
    }
    
    // ========================
    // GETTERS & SETTERS
    // ========================
    
    public String getAirline() {
        return airline;
    }
    
    public void setAirline(String airline) {
        this.airline = airline;
    }
    
    public String getFlightNumber() {
        return flightNumber;
    }
    
    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }
    
    public Date getDepartureTime() {
        return departureTime;
    }
    
    public void setDepartureTime(Date departureTime) {
        this.departureTime = departureTime;
    }
    
    public Date getArrivalTime() {
        return arrivalTime;
    }
    
    public void setArrivalTime(Date arrivalTime) {
        this.arrivalTime = arrivalTime;
    }
    
    public String getDepartureAirport() {
        return departureAirport;
    }
    
    public void setDepartureAirport(String departureAirport) {
        this.departureAirport = departureAirport;
    }
    
    public String getArrivalAirport() {
        return arrivalAirport;
    }
    
    public void setArrivalAirport(String arrivalAirport) {
        this.arrivalAirport = arrivalAirport;
    }
    
    public FlightClass getFlightClass() {
        return flightClass;
    }
    
    public void setFlightClass(FlightClass flightClass) {
        this.flightClass = flightClass;
    }
    
    // ========================
    // MÉTHODES UTILITAIRES
    // ========================
    
    @Override
    public String toString() {
        return "Flight{" +
                "id=" + getId() +
                ", title='" + getTitle() + '\'' +
                ", airline='" + airline + '\'' +
                ", flightNumber='" + flightNumber + '\'' +
                ", route='" + getRoute() + '\'' +
                ", flightClass=" + flightClass +
                ", price=" + getBasePrice() +
                '}';
    }
}