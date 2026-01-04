package com.voyageconnect.dao;

import com.voyageconnect.enums.NotificationStatus;
import com.voyageconnect.enums.NotificationType;
import com.voyageconnect.model.Notification;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import java.util.List;

/**
 * DAO pour l'entité Notification
 */
public class NotificationDAO extends GenericDao<Notification, Long> {
    
    public NotificationDAO() {
        super(Notification.class);
    }
    
    /**
     * Trouve toutes les notifications d'un utilisateur
     * 
     * @param userId ID de l'utilisateur
     * @return Liste des notifications
     */
    public List<Notification> findByUser(Long userId) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT n FROM Notification n WHERE n.user.id = :userId ORDER BY n.sentAt DESC";
            TypedQuery<Notification> query = em.createQuery(jpql, Notification.class);
            query.setParameter("userId", userId);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Trouve les notifications non lues d'un utilisateur
     * 
     * @param userId ID de l'utilisateur
     * @return Liste des notifications non lues
     */
    public List<Notification> findUnreadByUser(Long userId) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT n FROM Notification n WHERE n.user.id = :userId AND n.isRead = false ORDER BY n.sentAt DESC";
            TypedQuery<Notification> query = em.createQuery(jpql, Notification.class);
            query.setParameter("userId", userId);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Trouve les notifications lues d'un utilisateur
     * 
     * @param userId ID de l'utilisateur
     * @return Liste des notifications lues
     */
    public List<Notification> findReadByUser(Long userId) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT n FROM Notification n WHERE n.user.id = :userId AND n.isRead = true ORDER BY n.sentAt DESC";
            TypedQuery<Notification> query = em.createQuery(jpql, Notification.class);
            query.setParameter("userId", userId);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Trouve les notifications par type
     * 
     * @param type Type de notification
     * @return Liste des notifications
     */
    public List<Notification> findByType(NotificationType type) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT n FROM Notification n WHERE n.type = :type ORDER BY n.sentAt DESC";
            TypedQuery<Notification> query = em.createQuery(jpql, Notification.class);
            query.setParameter("type", type);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Trouve les notifications par statut
     * 
     * @param status Statut de la notification
     * @return Liste des notifications
     */
    public List<Notification> findByStatus(NotificationStatus status) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT n FROM Notification n WHERE n.status = :status ORDER BY n.sentAt DESC";
            TypedQuery<Notification> query = em.createQuery(jpql, Notification.class);
            query.setParameter("status", status);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Trouve les notifications en attente d'envoi
     * 
     * @return Liste des notifications en attente
     */
    public List<Notification> findPending() {
        return findByStatus(NotificationStatus.PENDING);
    }
    
    /**
     * Trouve les notifications échouées
     * 
     * @return Liste des notifications échouées
     */
    public List<Notification> findFailed() {
        return findByStatus(NotificationStatus.FAILED);
    }
    
    /**
     * Trouve les notifications pour une réservation
     * 
     * @param reservationId ID de la réservation
     * @return Liste des notifications
     */
    public List<Notification> findByReservation(Long reservationId) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT n FROM Notification n WHERE n.reservation.id = :reservationId ORDER BY n.sentAt DESC";
            TypedQuery<Notification> query = em.createQuery(jpql, Notification.class);
            query.setParameter("reservationId", reservationId);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Trouve les notifications récentes (derniers jours)
     * 
     * @param days Nombre de jours
     * @return Liste des notifications récentes
     */
    public List<Notification> findRecent(int days) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT n FROM Notification n WHERE " +
                         "n.sentAt >= :sinceDate " +
                         "ORDER BY n.sentAt DESC";
            TypedQuery<Notification> query = em.createQuery(jpql, Notification.class);
            
            // Calculer la date limite
            java.util.Date sinceDate = new java.util.Date(System.currentTimeMillis() - (days * 24L * 60 * 60 * 1000));
            query.setParameter("sinceDate", sinceDate);
            
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Compte le nombre de notifications non lues d'un utilisateur
     * 
     * @param userId ID de l'utilisateur
     * @return Nombre de notifications non lues
     */
    public long countUnreadByUser(Long userId) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT COUNT(n) FROM Notification n WHERE n.user.id = :userId AND n.isRead = false";
            TypedQuery<Long> query = em.createQuery(jpql, Long.class);
            query.setParameter("userId", userId);
            return query.getSingleResult();
        } finally {
            em.close();
        }
    }
    
    /**
     * Marque toutes les notifications d'un utilisateur comme lues
     * 
     * @param userId ID de l'utilisateur
     * @return Nombre de notifications marquées comme lues
     */
    public int markAllAsReadByUser(Long userId) {
        EntityManager em = getEntityManager();
        
        try {
            em.getTransaction().begin();
            
            String jpql = "UPDATE Notification n SET n.isRead = true WHERE n.user.id = :userId AND n.isRead = false";
            int updatedCount = em.createQuery(jpql)
                                .setParameter("userId", userId)
                                .executeUpdate();
            
            em.getTransaction().commit();
            return updatedCount;
            
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Erreur lors du marquage des notifications comme lues", e);
        } finally {
            em.close();
        }
    }
    
    /**
     * Supprime les anciennes notifications lues (plus de X jours)
     * 
     * @param days Nombre de jours
     * @return Nombre de notifications supprimées
     */
    public int deleteOldReadNotifications(int days) {
        EntityManager em = getEntityManager();
        
        try {
            em.getTransaction().begin();
            
            java.util.Date sinceDate = new java.util.Date(System.currentTimeMillis() - (days * 24L * 60 * 60 * 1000));
            
            String jpql = "DELETE FROM Notification n WHERE n.isRead = true AND n.sentAt < :sinceDate";
            int deletedCount = em.createQuery(jpql)
                                .setParameter("sinceDate", sinceDate)
                                .executeUpdate();
            
            em.getTransaction().commit();
            return deletedCount;
            
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Erreur lors de la suppression des anciennes notifications", e);
        } finally {
            em.close();
        }
    }
}