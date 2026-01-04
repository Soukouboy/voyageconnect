package com.voyageconnect.service;

import com.voyageconnect.dao.*;
import com.voyageconnect.enums.InvoiceStatus;
import com.voyageconnect.enums.PaymentMethod;
import com.voyageconnect.enums.PaymentStatus;
import com.voyageconnect.model.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Service pour gérer les paiements et factures
 */
public class PaymentService {
    
    private PaymentDAO paymentDAO;
    private InvoiceDAO invoiceDAO;
    private ReservationDAO reservationDAO;
    private UserDAO userDAO;
    private NotificationService notificationService;
    
    public PaymentService() {
        this.paymentDAO = new PaymentDAO();
        this.invoiceDAO = new InvoiceDAO();
        this.reservationDAO = new ReservationDAO();
        this.userDAO = new UserDAO();
        this.notificationService = new NotificationService();
    }
    
    // ========================================
    // TRAITEMENT DES PAIEMENTS
    // ========================================
    
    /**
     * Traite un paiement pour une réservation
     */
    public Payment processPayment(Long reservationId, Long userId, PaymentMethod method, 
                                  String cardNumber) {
        // 1. Valider la réservation
        Optional<Reservation> reservation = reservationDAO.FindById(reservationId);
        if (!reservation.isPresent()) {
            throw new IllegalArgumentException("Réservation non trouvée");
        }
        
        Reservation r = reservation.get();
        
        if (r.isPaid()) {
            throw new IllegalStateException("Cette réservation est déjà payée");
        }
        
        // 2. Valider l'utilisateur
        Optional<User> user = userDAO.FindById(userId);
        if (!user.isPresent()) {
            throw new IllegalArgumentException("Utilisateur non trouvé");
        }
        
        // 3. Créer le paiement
        Payment payment = new Payment();
        payment.setReservation(r);
        payment.setUser(user.get());
        payment.setAmount(r.getTotalAmount());
        payment.setMethod(method);
        payment.setStatus(PaymentStatus.PENDING);
        
        Payment created = paymentDAO.create(payment);
        
        // 4. Simuler le traitement du paiement
        boolean paymentSuccessful = processPaymentWithGateway(method, cardNumber, r.getTotalAmount());
        
        if (paymentSuccessful) {
            // Marquer le paiement comme réussi
            created.complete();
            paymentDAO.update(created);
            
            // Mettre à jour le statut de la réservation
            r.markAsPaid();
            reservationDAO.update(r);
            
            // Générer la facture
            Invoice invoice = generateInvoice(created, r, user.get());
            
            // Envoyer notification de confirmation de paiement
            notificationService.sendPaymentConfirmation(r, invoice);
            
            System.out.println("✅ Paiement réussi : " + created.getTransactionId());
            
        } else {
            // Marquer le paiement comme échoué
            created.fail();
            paymentDAO.update(created);
            
            System.out.println("❌ Paiement échoué : " + created.getTransactionId());
            throw new RuntimeException("Le paiement a échoué. Veuillez réessayer.");
        }
        
        return created;
    }
    
    /**
     * Simule le traitement du paiement avec une passerelle
     * En production, ici on intégrerait Stripe, PayPal, etc.
     */
    private boolean processPaymentWithGateway(PaymentMethod method, String cardNumber, 
                                             Double double1) {
        // Simulation simple : vérifier que le numéro de carte est valide
        if (cardNumber == null || cardNumber.length() < 13) {
            return false;
        }
        
        // En production, ici on appellerait l'API de paiement
        // Exemple avec Stripe :
        // Stripe.apiKey = "sk_test_...";
        // Charge charge = Charge.create(params);
        
        // Pour le développement, on simule un succès
        System.out.println("💳 Traitement du paiement de " + double1 + " € via " + method);
        
        // Simuler un délai de traitement
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        // 95% de succès pour la simulation
        return Math.random() < 0.95;
    }
    
    /**
     * Rembourse un paiement
     */
    public void refundPayment(Long paymentId) {
        Optional<Payment> payment = paymentDAO.FindById(paymentId);
        if (!payment.isPresent()) {
            throw new IllegalArgumentException("Paiement non trouvé");
        }
        
        Payment p = payment.get();
        
        if (!p.canBeRefunded()) {
            throw new IllegalStateException("Ce paiement ne peut pas être remboursé");
        }
        
        // Traiter le remboursement
        p.refund();
        paymentDAO.update(p);
        
        // Annuler la réservation associée
        Reservation reservation = p.getReservation();
        if (reservation != null) {
            reservation.cancel();
            reservationDAO.update(reservation);
        }
        
        System.out.println("✅ Paiement remboursé : " + p.getTransactionId());
    }
    
    // ========================================
    // GÉNÉRATION DE FACTURES
    // ========================================
    
    /**
     * Génère une facture pour un paiement
     */
    private Invoice generateInvoice(Payment payment, Reservation reservation, User user) {
        Invoice invoice = new Invoice();
        invoice.setReservation(reservation);
        invoice.setUser(user);
        invoice.setPayment(payment);
        invoice.setTotalAmount(payment.getAmount());
        
        // Calculer la TVA (20% au Maroc, exemple)
        Double taxRate = 0.2;
        Double taxAmount = payment.getAmount()*taxRate;
                                     
        invoice.setTaxAmount(taxAmount);
        
        invoice.setStatus(InvoiceStatus.GENERATED);
        
        Invoice created = invoiceDAO.create(invoice);
        
        // Générer le PDF de la facture (à implémenter)
        // String pdfPath = generateInvoicePDF(created);
        // created.setPdfUrl(pdfPath);
        // invoiceDAO.update(created);
        
        System.out.println("✅ Facture générée : " + created.getInvoiceNumber());
        
        return created;
    }
    
    /**
     * Marque une facture comme envoyée
     */
    public void markInvoiceAsSent(Long invoiceId) {
        Optional<Invoice> invoice = invoiceDAO.FindById(invoiceId);
        if (invoice.isPresent()) {
            Invoice i = invoice.get();
            i.markAsSent();
            invoiceDAO.update(i);
            
            System.out.println("✅ Facture marquée comme envoyée : " + i.getInvoiceNumber());
        }
    }
    
    // ========================================
    // CONSULTATION
    // ========================================
    
    /**
     * Trouve un paiement par ID
     */
    public Optional<Payment> findPaymentById(Long id) {
        return paymentDAO.FindById(id);
    }
    
    /**
     * Trouve le paiement d'une réservation
     */
    public Optional<Payment> findPaymentByReservation(Long reservationId) {
        return paymentDAO.findByReservation(reservationId);
    }
    
    /**
     * Trouve tous les paiements d'un utilisateur
     */
    public List<Payment> findPaymentsByUser(Long userId) {
        return paymentDAO.findByUser(userId);
    }
    
    /**
     * Trouve une facture par ID
     */
    public Optional<Invoice> findInvoiceById(Long id) {
        return invoiceDAO.FindById(id);
    }
    
    /**
     * Trouve la facture d'une réservation
     */
    public Optional<Invoice> findInvoiceByReservation(Long reservationId) {
        return invoiceDAO.findByReservation(reservationId);
    }
    
    /**
     * Trouve toutes les factures d'un utilisateur
     */
    public List<Invoice> findInvoicesByUser(Long userId) {
        return invoiceDAO.findByUser(userId);
    }
    
    // ========================================
    // STATISTIQUES
    // ========================================
    
    /**
     * Calcule le chiffre d'affaires total des paiements
     */
    public Double calculateTotalRevenue() {
        return paymentDAO.calculateTotalRevenue();
    }
    
    /**
     * Compte les paiements par statut
     */
    public long countPaymentsByStatus(PaymentStatus status) {
        return paymentDAO.countByStatus(status);
    }
    
    /**
     * Calcule le montant total des taxes collectées
     */
    public Double calculateTotalTax() {
        return invoiceDAO.calculateTotalTax();
    }
}