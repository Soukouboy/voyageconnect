package com.voyageconnect.service;

import com.voyageconnect.dao.*;
import com.voyageconnect.model.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import javax.persistence.EntityManager;

/**
 * Service pour gérer les offres de voyage
 * Gère tous les types d'offres (Flight, Hotel, Circuit) via polymorphisme
 */
public class OfferService {
    
    private OfferDAO offerDAO;
    private AvailabilityDAO availabilityDAO;
    private DestinationDAO destinationDAO;
    
    public OfferService() {
        this.offerDAO = new OfferDAO();
        this.availabilityDAO = new AvailabilityDAO();
        this.destinationDAO = new DestinationDAO();
    }
    
    // ========================================
    // CRÉATION D'OFFRES (CRUD - CREATE)
    // ========================================
    
    /**
     * Crée une offre (Flight, Hotel, Circuit ou toute sous-classe d'Offer)
     * Grâce au polymorphisme, cette méthode gère tous les types d'offres
     * 
     * @param offer L'offre à créer (peut être Flight, Hotel, Circuit, etc.)
     * @return L'offre créée avec son ID généré
     */
    public Offer createOffer(Offer offer) {
        if (offer == null) {
            throw new IllegalArgumentException("L'offre ne peut pas être null");
        }
        
        // Validation de base
        if (offer.getTitle() == null || offer.getTitle().trim().isEmpty()) {
            throw new IllegalArgumentException("Le titre de l'offre est obligatoire");
        }
        
        if (offer.getBasePrice() <= 0) {
            throw new IllegalArgumentException("Le prix doit être supérieur à 0");
        }
        
        if (offer.getDestination() == null) {
            throw new IllegalArgumentException("La destination est obligatoire");
        }
        
        // Créer l'offre via le DAO
        Offer createdOffer = offerDAO.create(offer);
        
        // Message personnalisé selon le type d'offre
        String offerType = createdOffer.getClass().getSimpleName();
        System.out.println("✅ Offre " + offerType + " créée avec succès : " + createdOffer.getTitle() + " (ID: " + createdOffer.getId() + ")");
        
        return createdOffer;
    }
    
    // ========================================
    // LECTURE D'OFFRES (CRUD - READ)
    // ========================================
    
    /**
     * Trouve une offre par son ID
     */
    public Optional<Offer> findOfferById(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID invalide");
        }
        return offerDAO.FindById(id);
    }
    
    /**
     * Trouve toutes les offres actives
     */
    public List<Offer> findAllActiveOffers() {
        return offerDAO.findAllActive();
    }
    
    /**
     * Recherche des offres par mot-clé
     */
    public List<Offer> searchOffers(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return offerDAO.findAllActive();
        }
        return offerDAO.searchOffers(keyword);
    }
    
    
    public List<Offer> searchOffersByDestinationAndOfferType(String destination) {
        // Validation de la destination
        if (destination == null || destination.trim().isEmpty()) {
            throw new IllegalArgumentException("La destination est obligatoire");
        }
        
        // Normalisation de la destination
        String normalizedDest = destination.trim().toLowerCase();
        
        // Appel du DAO (offerType peut être null)
        return offerDAO.findByDestinationAndType(normalizedDest);
    }
    
    /**
     * Recherche avancée avec plusieurs critères
     */
    public List<Offer> advancedSearch(Long destinationId, String offerType, 
                                     BigDecimal minPrice, BigDecimal maxPrice) {
        return offerDAO.advancedSearch(destinationId, offerType, minPrice, maxPrice);
    }
    
    /**
     * Trouve les offres par destination
     */
    public List<Offer> findByDestination(Long destinationId) {
        if (destinationId == null || destinationId <= 0) {
            throw new IllegalArgumentException("ID de destination invalide");
        }
        return offerDAO.findByDestination(destinationId);
    }
    
    
    
    /**
     * Trouve les offres dans une fourchette de prix
     */
    public List<Offer> findByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
        if (minPrice == null || maxPrice == null) {
            throw new IllegalArgumentException("Les prix min et max sont obligatoires");
        }
        if (minPrice.compareTo(maxPrice) > 0) {
            throw new IllegalArgumentException("Le prix minimum doit être inférieur au prix maximum");
        }
        return offerDAO.findByPriceRange(minPrice, maxPrice);
    }
    
    /**
     * Trouve les offres les plus récentes
     */
    public List<Offer> findRecentOffers(int limit) {
        if (limit <= 0) {
            throw new IllegalArgumentException("La limite doit être supérieure à 0");
        }
        return offerDAO.findRecent(limit);
    }
    
    /**
     * Trouve les offres les plus populaires
     */
    public List<Offer> findPopularOffers(int limit) {
        if (limit <= 0) {
            throw new IllegalArgumentException("La limite doit être supérieure à 0");
        }
        return offerDAO.findMostPopular(limit);
    }
    
    /**
     * Trouve les offres avec les meilleures notes
     */
    public List<Offer> findBestRatedOffers(int limit) {
        if (limit <= 0) {
            throw new IllegalArgumentException("La limite doit être supérieure à 0");
        }
        return offerDAO.findBestRated(limit);
    }
    
    /**
     * Trouve les offres par type (Flight, Hotel, Circuit)
     */
    public List<Offer> findOffersByType(String offerType) {
        if (offerType == null || offerType.trim().isEmpty()) {
            throw new IllegalArgumentException("Le type d'offre est obligatoire");
        }
        return offerDAO.findByType(offerType);
    }
    
    // ========================================
    // MISE À JOUR D'OFFRES (CRUD - UPDATE)
    // ========================================
    
    /**
     * Met à jour une offre
     * Grâce au polymorphisme, cette méthode gère tous les types d'offres
     */
    public Offer updateOffer(Offer offer) {
        if (offer == null) {
            throw new IllegalArgumentException("L'offre ne peut pas être null");
        }
        
        if (offer.getId() == null) {
            throw new IllegalArgumentException("L'ID de l'offre est obligatoire pour la mise à jour");
        }
        
        // Vérifier que l'offre existe
        Optional<Offer> existing = offerDAO.FindById(offer.getId());
        if (!existing.isPresent()) {
            throw new IllegalArgumentException("Offre non trouvée avec l'ID: " + offer.getId());
        }
        
        Offer updated = offerDAO.update(offer);
        String offerType = updated.getClass().getSimpleName();
        System.out.println("✅ Offre " + offerType + " mise à jour : " + updated.getTitle());
        
        return updated;
    }
    
    /**
     * Active ou désactive une offre
     */
    public void setOfferActive(Long offerId, boolean active) {
        if (offerId == null || offerId <= 0) {
            throw new IllegalArgumentException("ID invalide");
        }
        
        Optional<Offer> offer = offerDAO.FindById(offerId);
        if (!offer.isPresent()) {
            throw new IllegalArgumentException("Offre non trouvée avec l'ID: " + offerId);
        }
        
        Offer o = offer.get();
        o.setActive(active);
        offerDAO.update(o);
        
        System.out.println("✅ Offre " + (active ? "activée" : "désactivée") + " : " + o.getTitle());
    }
    
    // ========================================
    // SUPPRESSION D'OFFRES (CRUD - DELETE)
    // ========================================
    
    /**
     * Supprime une offre par son ID
     */
    public boolean deleteOffer(Long offerId) {
        if (offerId == null || offerId <= 0) {
            throw new IllegalArgumentException("ID invalide");
        }
        
        // Vérifier que l'offre existe avant de la supprimer
        Optional<Offer> offer = offerDAO.FindById(offerId);
        if (!offer.isPresent()) {
            throw new IllegalArgumentException("Offre non trouvée avec l'ID: " + offerId);
        }
        
        boolean deleted = offerDAO.delete(offerId);
        if (deleted) {
            System.out.println("✅ Offre supprimée : " + offer.get().getTitle());
        }
        return deleted;
    }
    
    
 // OfferService
    
    public List<Offer> findHotelsWithReviews() {
    	return offerDAO.findHotelsWithReviews();
   }
  
    // ========================================
    // GESTION DES DISPONIBILITÉS
    // ========================================
    
    /**
     * Ajoute une disponibilité à une offre
     */
    public Availability addAvailability(Long offerId, Date date, int totalSpots, Double priceModifier) {
        if (offerId == null || offerId <= 0) {
            throw new IllegalArgumentException("ID d'offre invalide");
        }
        
        if (date == null) {
            throw new IllegalArgumentException("La date est obligatoire");
        }
        
        if (totalSpots <= 0) {
            throw new IllegalArgumentException("Le nombre de places doit être supérieur à 0");
        }
        
        Optional<Offer> offer = offerDAO.FindById(offerId);
        if (!offer.isPresent()) {
            throw new IllegalArgumentException("Offre non trouvée");
        }
        
        // Vérifier si une disponibilité existe déjà pour cette date
        Optional<Availability> existing = availabilityDAO.findByOfferAndDate(offerId, date);
        if (existing.isPresent()) {
            throw new IllegalArgumentException("Une disponibilité existe déjà pour cette date");
        }
        
        Availability availability = new Availability();
        availability.setOffer(offer.get());
        availability.setAvailableDate(date);
        availability.setSpotsTotal(totalSpots);
        availability.setSpotsAvailable(totalSpots);
        availability.setPriceModifier(priceModifier != null ? priceModifier : 0.0);
        
        Availability created = availabilityDAO.create(availability);
        System.out.println("✅ Disponibilité ajoutée pour le " + date);
        
        return created;
    }
    
    /**
     * Vérifie la disponibilité pour une offre
     */
    public boolean checkAvailability(Long offerId, Date date, int numberOfPersons) {
        return availabilityDAO.checkAvailability(offerId, date, numberOfPersons);
    }
    
    /**
     * Trouve toutes les disponibilités pour une offre
     */
    public List<Availability> getAvailabilities(Long offerId) {
        if (offerId == null || offerId <= 0) {
            throw new IllegalArgumentException("ID d'offre invalide");
        }
        return availabilityDAO.findAvailableForOffer(offerId);
    }
    
    // ========================================
    // STATISTIQUES
    // ========================================
    
    /**
     * Compte les offres par destination
     */
    public long countOffersByDestination(Long destinationId) {
        if (destinationId == null || destinationId <= 0) {
            throw new IllegalArgumentException("ID de destination invalide");
        }
        return offerDAO.countByDestination(destinationId);
    }
    
    /**
     * Compte toutes les offres actives
     */
    public long countActiveOffers() {
        return offerDAO.findAllActive().size();
    }
    
    /**
     * Calcule la note moyenne d'une offre
     */
    public double getAverageRating(Long offerId) {
        if (offerId == null || offerId <= 0) {
            throw new IllegalArgumentException("ID invalide");
        }
        
        Optional<Offer> offer = offerDAO.FindById(offerId);
        if (offer.isPresent()) {
            return offer.get().getAverageRating();
        }
        return 0.0;
    }
    
    // ========================================
    // MÉTHODES UTILITAIRES
    // ========================================
    
    /**
     * Affiche les détails d'une offre selon son type
     */
    public void displayOfferDetails(Long offerId) {
        Optional<Offer> offerOpt = findOfferById(offerId);
        
        if (!offerOpt.isPresent()) {
            System.out.println("❌ Offre non trouvée");
            return;
        }
        
        Offer offer = offerOpt.get();
        System.out.println("\n" + "=".repeat(50));
        System.out.println("DÉTAILS DE L'OFFRE");
        System.out.println("=".repeat(50));
        
        if (offer instanceof Flight) {
            Flight flight = (Flight) offer;
            System.out.println("Type: VOL");
            System.out.println("Compagnie: " + flight.getAirline());
            System.out.println("Numéro de vol: " + flight.getFlightNumber());
            System.out.println("Itinéraire: " + flight.getRoute());
            System.out.println("Classe: " + flight.getFlightClass());
            System.out.println("Durée: " + flight.getFlightDurationInHours() + " heures");
            
        } else if (offer instanceof Circuit) {
            Circuit circuit = (Circuit) offer;
            System.out.println("Type: CIRCUIT");
            System.out.println("Durée: " + circuit.getDurationFormatted());
            System.out.println("Difficulté: " + circuit.getDifficulty());
            System.out.println("Nombre d'étapes: " + circuit.getStepCount());
            System.out.println("Itinéraire: " + circuit.getItinerarySummary());
            
        } else {
            System.out.println("Type: " + offer.getClass().getSimpleName().toUpperCase());
        }
        
        System.out.println("\nTitre: " + offer.getTitle());
        System.out.println("Description: " + offer.getDescription());
        System.out.println("Prix: " + offer.getBasePrice() + " DH");
        
        // Accès sécurisé à la destination pour éviter LazyInitializationException
        if (offer.getDestination() != null) {
            try {
                System.out.println("Destination: " + offer.getDestination().getCity() + ", " + offer.getDestination().getCountry());
            } catch (Exception e) {
                System.out.println("Destination: [Non chargée]");
            }
        }
        
        System.out.println("Active: " + (offer.isActive() ? "Oui" : "Non"));
        System.out.println("=".repeat(50) + "\n");
    }
}