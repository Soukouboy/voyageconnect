package com.voyageconnect.service;

import com.voyageconnect.dao.*;
import com.voyageconnect.enums.ReservationStatus;
import com.voyageconnect.model.*;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Optional;

/**
 * Service pour gérer les réservations
 */
public class ReservationService {
    
    private ReservationDAO reservationDAO;
    private OfferDAO offerDAO;
    private UserDAO userDAO;
    private AvailabilityDAO availabilityDAO;
    private NotificationService notificationService;
    private InvoiceService invoiceService;
    
    public ReservationService() {
        this.reservationDAO = new ReservationDAO();
        this.offerDAO = new OfferDAO();
        this.userDAO = new UserDAO();
        this.availabilityDAO = new AvailabilityDAO();
        this.notificationService = new NotificationService();
        this.invoiceService= new InvoiceService();
    }
    
    // ========================================
    // CRÉATION DE RÉSERVATION
    // ========================================
    
    /**
     * Crée une nouvelle réservation
     */
    public Reservation createReservation(Long userId, Long offerId, Date startDate, 
                                        Date endDate, int numberOfPersons) {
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
        
        if (!offer.get().isActive()) {
            throw new IllegalArgumentException("Cette offre n'est plus disponible");
        }
        
        // 3. Vérifier la disponibilité
//        boolean available = availabilityDAO.checkAvailability(offerId, startDate, numberOfPersons);
//        if (!available) {
//            throw new IllegalArgumentException("Pas assez de places disponibles pour cette date");
//        }
//        
        // 4. Calculer le montant total
        Double totalAmount = calculateTotalAmount(offer.get(), startDate, numberOfPersons);
        
        // 5. Créer la réservation
        Reservation reservation = new Reservation();
        reservation.setUser(user.get());
        reservation.setOffer(offer.get());
        reservation.setStartDate(startDate);
        reservation.setEndDate(endDate);
        reservation.setNumberOfPersons(numberOfPersons);
        reservation.setTotalAmount(totalAmount);
        reservation.setStatus(ReservationStatus.PENDING);
        
        Reservation created = reservationDAO.create(reservation);
        
        // 6. Mettre à jour la disponibilité
        Optional<Availability> availability = availabilityDAO.findByOfferAndDate(offerId, startDate);
        if (availability.isPresent()) {
            availability.get().reserveSpots(numberOfPersons);
            availabilityDAO.update(availability.get());
        }
        
        // 7. Envoyer notification de confirmation
        notificationService.sendBookingConfirmation(created);
        
        System.out.println("✅ Réservation créée : " + created.getConfirmationNumber());
        
        return created;
    }
    
    public List<Reservation> findAllReservation(){
    	return reservationDAO.findAll();
    }
    
    public List<Reservation> findAllReservationWithAssociation(){
    	return reservationDAO.findAllWithAssociations();
    	
    }
    
    /**
     * Calcule le montant total d'une réservation
     */
    private double calculateTotalAmount(Offer offer, Date date, int numberOfPersons) {
        Double basePrice = offer.getBasePrice();
        
        // Vérifier s'il y a un modificateur de prix pour cette date
        Optional<Availability> availability = availabilityDAO.findByOfferAndDate(offer.getId(), date);
        if (availability.isPresent()) {
            Double priceModifier = availability.get().getPriceModifier();
            basePrice = basePrice+priceModifier;
        }
        
        // Multiplier par le nombre de personnes
        return basePrice*numberOfPersons;
    }
    
    // ========================================
    // GESTION DES RÉSERVATIONS
    // ========================================
    
    /**
     * Confirme une réservation
     */
    public void confirmReservation(Reservation reservation) {
        
            reservation.confirm();
            reservationDAO.update(reservation);
      //     invoiceService.createInvoice(reservation,reservation.get().getUser(),reservation.get().getPayment());
            notificationService.sendBookingConfirmation(reservation);
            System.out.println("✅ Réservation confirmée : " + reservation.getConfirmationNumber());
        }
    
    
    /**
     * Annule une réservation
     */
    public void cancelReservation(Long reservationId) {
        Optional<Reservation> reservation = reservationDAO.FindById(reservationId);
        if (!reservation.isPresent()) {
            throw new IllegalArgumentException("Réservation non trouvée");
        }
        
        Reservation r = reservation.get();
        
        if (!r.canBeCancelled()) {
            throw new IllegalStateException("Cette réservation ne peut plus être annulée");
        }
        
        // Libérer les places
        Optional<Availability> availability = availabilityDAO.findByOfferAndDate(
            r.getOffer().getId(), 
            r.getStartDate()
        );
        
        if (availability.isPresent()) {
            availability.get().releaseSpots(r.getNumberOfPersons());
            availabilityDAO.update(availability.get());
        }
        
        // Annuler la réservation
        r.cancel();
        reservationDAO.update(r);
        
        // Envoyer notification d'annulation
        notificationService.sendCancellationNotification(r);
        
        System.out.println("✅ Réservation annulée : " + r.getConfirmationNumber());
    }
    
    /**
     * Marque une réservation comme terminée
     */
    public void completeReservation(Long reservationId) {
        Optional<Reservation> reservation = reservationDAO.FindById(reservationId);
        if (reservation.isPresent()) {
            Reservation r = reservation.get();
            r.complete();
            reservationDAO.update(r);
            
            // Envoyer demande d'avis
            notificationService.sendReviewRequest(r);
            
            System.out.println("✅ Réservation terminée : " + r.getConfirmationNumber());
        }
    }
    
    // ========================================
    // CONSULTATION DES RÉSERVATIONS
    // ========================================
    
    /**
     * Trouve une réservation par ID
     */
    public Optional<Reservation> findById(Long id) {
        return reservationDAO.FindById(id);
    }
    
    /**
     * Trouve une réservation par numéro de confirmation
     */
    public Optional<Reservation> findByConfirmationNumber(String confirmationNumber) {
        return reservationDAO.findByConfirmationNumber(confirmationNumber);
    }
    
    /**
     * Trouve toutes les réservations d'un utilisateur
     */
    public List<Reservation> findByUser(Long userId) {
        return reservationDAO.findByUser(userId);
    }
    
    /**
     * Trouve les réservations à venir d'un utilisateur
     */
    public List<Reservation> findUpcomingByUser(Long userId) {
        return reservationDAO.findUpcomingByUser(userId);
    }
    
    /**
     * Trouve les réservations par statut
     */
    public List<Reservation> findByStatus(ReservationStatus status) {
        return reservationDAO.findByStatus(status);
    }
    
    /**
     * Trouve les réservations récentes
     */
    public List<Reservation> findRecentReservations(int days) {
        return reservationDAO.findRecent(days);
    }
    
    /**
     * Trouve toutes les réservations pour une offre
     */
    public List<Reservation> findByOffer(Long offerId) {
        return reservationDAO.findByOffer(offerId);
    }
    
    // ========================================
    // STATISTIQUES
    // ========================================
    
    /**
     * Compte les réservations par statut
     */
    public long countByStatus(ReservationStatus status) {
        return reservationDAO.countByStatus(status);
    }
    
    /**
     * Calcule le chiffre d'affaires total
     */
    public Double calculateTotalRevenue() {
        return reservationDAO.calculateTotalRevenue();
    }
    
    /**
     * Vérifie si un utilisateur a déjà réservé une offre
     */
    public boolean hasUserBookedOffer(Long userId, Long offerId) {
        List<Reservation> reservations = reservationDAO.findByUser(userId);
        return reservations.stream()
                .anyMatch(r -> r.getOffer().getId().equals(offerId) && r.isPaid());
    }
}