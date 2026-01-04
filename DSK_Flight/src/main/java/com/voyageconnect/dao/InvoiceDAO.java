package com.voyageconnect.dao;

import com.voyageconnect.enums.InvoiceStatus;
import com.voyageconnect.model.Invoice;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.TypedQuery;
import java.util.List;
import java.util.Optional;

/**
 * DAO pour l'entité Invoice
 */
public class InvoiceDAO extends GenericDao<Invoice, Long> {
    
    public InvoiceDAO() {
        super(Invoice.class);
    }
    
    /**
     * Trouve toutes les factures d'un utilisateur
     * 
     * @param userId ID de l'utilisateur
     * @return Liste des factures
     */
    public List<Invoice> findByUser(Long userId) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT i FROM Invoice i WHERE i.user.id = :userId ORDER BY i.issueDate DESC";
            TypedQuery<Invoice> query = em.createQuery(jpql, Invoice.class);
            query.setParameter("userId", userId);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Trouve une facture par son numéro
     * 
     * @param invoiceNumber Numéro de facture
     * @return Optional contenant la facture
     */
    public Optional<Invoice> findByInvoiceNumber(String invoiceNumber) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT i FROM Invoice i WHERE i.invoiceNumber = :invoiceNumber";
            TypedQuery<Invoice> query = em.createQuery(jpql, Invoice.class);
            query.setParameter("invoiceNumber", invoiceNumber);
            
            Invoice invoice = query.getSingleResult();
            return Optional.of(invoice);
            
        } catch (NoResultException e) {
            return Optional.empty();
        } finally {
            em.close();
        }
    }
    
    /**
     * Trouve la facture associée à une réservation
     * 
     * @param reservationId ID de la réservation
     * @return Optional contenant la facture
     */
    public Optional<Invoice> findByReservation(Long reservationId) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT i FROM Invoice i WHERE i.reservation.id = :reservationId";
            TypedQuery<Invoice> query = em.createQuery(jpql, Invoice.class);
            query.setParameter("reservationId", reservationId);
            
            Invoice invoice = query.getSingleResult();
            return Optional.of(invoice);
            
        } catch (NoResultException e) {
            return Optional.empty();
        } finally {
            em.close();
        }
    }
    
    /**
     * Trouve la facture associée à un paiement
     * 
     * @param paymentId ID du paiement
     * @return Optional contenant la facture
     */
    public Optional<Invoice> findByPayment(Long paymentId) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT i FROM Invoice i WHERE i.payment.id = :paymentId";
            TypedQuery<Invoice> query = em.createQuery(jpql, Invoice.class);
            query.setParameter("paymentId", paymentId);
            
            Invoice invoice = query.getSingleResult();
            return Optional.of(invoice);
            
        } catch (NoResultException e) {
            return Optional.empty();
        } finally {
            em.close();
        }
    }
    
    /**
     * Trouve toutes les factures par statut
     * 
     * @param status Statut de la facture
     * @return Liste des factures
     */
    public List<Invoice> findByStatus(InvoiceStatus status) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT i FROM Invoice i WHERE i.status = :status ORDER BY i.issueDate DESC";
            TypedQuery<Invoice> query = em.createQuery(jpql, Invoice.class);
            query.setParameter("status", status);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Trouve les factures générées mais non envoyées
     * 
     * @return Liste des factures
     */
    public List<Invoice> findGeneratedNotSent() {
        return findByStatus(InvoiceStatus.GENERATED);
    }
    
    /**
     * Trouve les factures envoyées mais non payées
     * 
     * @return Liste des factures
     */
    public List<Invoice> findSentNotPaid() {
        return findByStatus(InvoiceStatus.SENT);
    }
    
    /**
     * Trouve les factures payées
     * 
     * @return Liste des factures
     */
    public List<Invoice> findPaid() {
        return findByStatus(InvoiceStatus.PAID);
    }
    
    /**
     * Calcule le montant total des factures
     * 
     * @return Montant total
     */
    public Double calculateTotalAmount() {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT SUM(i.totalAmount) FROM Invoice i";
            TypedQuery<Double> query = em.createQuery(jpql, Double.class);
            
            Double result = query.getSingleResult();
            return result != null ? result : 0.0;
        } finally {
            em.close();
        }
    }
    
    /**
     * Calcule le montant total des taxes collectées
     * 
     * @return Montant total des taxes
     */
    public Double calculateTotalTax() {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT SUM(i.taxAmount) FROM Invoice i";
            TypedQuery<Double> query = em.createQuery(jpql, Double.class);
            
            Double result = query.getSingleResult();
            return result != null ? result : 0.0;
        } finally {
            em.close();
        }
    }
    
    /**
     * Compte les factures par statut
     * 
     * @param status Statut de la facture
     * @return Nombre de factures
     */
    public long countByStatus(InvoiceStatus status) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT COUNT(i) FROM Invoice i WHERE i.status = :status";
            TypedQuery<Long> query = em.createQuery(jpql, Long.class);
            query.setParameter("status", status);
            return query.getSingleResult();
        } finally {
            em.close();
        }
    }
}