package com.voyageconnect.dao;

import com.voyageconnect.enums.PaymentMethod;
import com.voyageconnect.enums.PaymentStatus;
import com.voyageconnect.model.Payment;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.TypedQuery;
import java.util.List;
import java.util.Optional;

/**
 * DAO pour l'entité Payment
 */
public class PaymentDAO extends GenericDao<Payment, Long> {
    
    public PaymentDAO() {
        super(Payment.class);
    }
    
    /**
     * Trouve tous les paiements d'un utilisateur
     * 
     * @param userId ID de l'utilisateur
     * @return Liste des paiements
     */
    public List<Payment> findByUser(Long userId) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT p FROM Payment p WHERE p.user.id = :userId ORDER BY p.paymentDate DESC";
            TypedQuery<Payment> query = em.createQuery(jpql, Payment.class);
            query.setParameter("userId", userId);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Trouve un paiement par ID de transaction
     * 
     * @param transactionId ID de la transaction
     * @return Optional contenant le paiement
     */
    public Optional<Payment> findByTransactionId(String transactionId) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT p FROM Payment p WHERE p.transactionId = :transactionId";
            TypedQuery<Payment> query = em.createQuery(jpql, Payment.class);
            query.setParameter("transactionId", transactionId);
            
            Payment payment = query.getSingleResult();
            return Optional.of(payment);
            
        } catch (NoResultException e) {
            return Optional.empty();
        } finally {
            em.close();
        }
    }
    
    /**
     * Trouve le paiement associé à une réservation
     * 
     * @param reservationId ID de la réservation
     * @return Optional contenant le paiement
     */
    public Optional<Payment> findByReservation(Long reservationId) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT p FROM Payment p WHERE p.reservation.id = :reservationId";
            TypedQuery<Payment> query = em.createQuery(jpql, Payment.class);
            query.setParameter("reservationId", reservationId);
            
            Payment payment = query.getSingleResult();
            return Optional.of(payment);
            
        } catch (NoResultException e) {
            return Optional.empty();
        } finally {
            em.close();
        }
    }
    
    /**
     * Trouve tous les paiements par statut
     * 
     * @param status Statut du paiement
     * @return Liste des paiements
     */
    public List<Payment> findByStatus(PaymentStatus status) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT p FROM Payment p WHERE p.status = :status ORDER BY p.paymentDate DESC";
            TypedQuery<Payment> query = em.createQuery(jpql, Payment.class);
            query.setParameter("status", status);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Trouve tous les paiements par méthode de paiement
     * 
     * @param method Méthode de paiement
     * @return Liste des paiements
     */
    public List<Payment> findByMethod(PaymentMethod method) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT p FROM Payment p WHERE p.method = :method ORDER BY p.paymentDate DESC";
            TypedQuery<Payment> query = em.createQuery(jpql, Payment.class);
            query.setParameter("method", method);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Trouve les paiements réussis (COMPLETED)
     * 
     * @return Liste des paiements réussis
     */
    public List<Payment> findSuccessful() {
        return findByStatus(PaymentStatus.COMPLETED);
    }
    
    /**
     * Trouve les paiements en attente (PENDING)
     * 
     * @return Liste des paiements en attente
     */
    public List<Payment> findPending() {
        return findByStatus(PaymentStatus.PENDING);
    }
    
    /**
     * Trouve les paiements échoués (FAILED)
     * 
     * @return Liste des paiements échoués
     */
    public List<Payment> findFailed() {
        return findByStatus(PaymentStatus.FAILED);
    }
    
    /**
     * Calcule le montant total des paiements réussis
     * 
     * @return Montant total
     */
    public Double calculateTotalRevenue() {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT SUM(p.amount) FROM Payment p WHERE p.status = 'COMPLETED'";
            TypedQuery<Double> query = em.createQuery(jpql, Double.class);
            
            Double result = query.getSingleResult();
            return result != null ? result : 0.0;
        } finally {
            em.close();
        }
    }
    
    /**
     * Compte les paiements par statut
     * 
     * @param status Statut du paiement
     * @return Nombre de paiements
     */
    public long countByStatus(PaymentStatus status) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT COUNT(p) FROM Payment p WHERE p.status = :status";
            TypedQuery<Long> query = em.createQuery(jpql, Long.class);
            query.setParameter("status", status);
            return query.getSingleResult();
        } finally {
            em.close();
        }
    }
}