package com.voyageconnect.model;

import com.voyageconnect.enums.NotificationStatus;
import com.voyageconnect.enums.NotificationType;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;

/**
 * Entité représentant une notification envoyée à un utilisateur
 * (email, SMS, notification in-app)
 */
@Entity
@Table(name = "notifications")
public class Notification implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    // ========================
    // ATTRIBUTS
    // ========================
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false, length = 50)
    private NotificationType type;
    
    @Column(name = "subject", nullable = false, length = 255)
    private String subject;
    
    @Lob
    @Column(name = "message", nullable = false)
    private String message;
    
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "sent_at", nullable = false, updatable = false)
    private Date sentAt;
    
    @Column(name = "is_read", nullable = false)
    private boolean isRead = false;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 50)
    private NotificationStatus status = NotificationStatus.PENDING;
    
    // ========================
    // RELATIONS
    // ========================
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    /**
     * Réservation associée (peut être null pour certains types de notifications)
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reservation_id")
    private Reservation reservation;
    
    // ========================
    // MÉTHODES LIFECYCLE JPA
    // ========================
    
    @PrePersist
    protected void onCreate() {
        if (this.sentAt == null) {
            this.sentAt = new Date();
        }
    }
    
    // ========================
    // CONSTRUCTEURS
    // ========================
    
    public Notification() {
    }
    
    public Notification(User user, NotificationType type, String subject, String message) {
        this.user = user;
        this.type = type;
        this.subject = subject;
        this.message = message;
        this.isRead = false;
        this.status = NotificationStatus.PENDING;
    }
    
    public Notification(User user, Reservation reservation, NotificationType type, 
                       String subject, String message) {
        this(user, type, subject, message);
        this.reservation = reservation;
    }
    
    // ========================
    // MÉTHODES MÉTIER
    // ========================
    
    /**
     * Marque la notification comme lue
     */
    public void markAsRead() {
        this.isRead = true;
    }
    
    /**
     * Marque la notification comme non lue
     */
    public void markAsUnread() {
        this.isRead = false;
    }
    
    /**
     * Marque la notification comme envoyée
     */
    public void markAsSent() {
        this.status = NotificationStatus.SENT;
        if (this.sentAt == null) {
            this.sentAt = new Date();
        }
    }
    
    /**
     * Marque la notification comme échouée
     */
    public void markAsFailed() {
        this.status = NotificationStatus.FAILED;
    }
    
    /**
     * Vérifie si la notification a été envoyée avec succès
     */
    public boolean isSent() {
        return status == NotificationStatus.SENT;
    }
    
    /**
     * Vérifie si l'envoi a échoué
     */
    public boolean hasFailed() {
        return status == NotificationStatus.FAILED;
    }
    
    /**
     * Vérifie si la notification est en attente d'envoi
     */
    public boolean isPending() {
        return status == NotificationStatus.PENDING;
    }
    
    /**
     * Retourne le nom du type de notification en français
     */
    public String getTypeName() {
        if (type == null) {
            return "Non défini";
        }
        switch (type) {
            case WELCOME:
                return "Bienvenue";
            case BOOKING_CONFIRMATION:
                return "Confirmation de réservation";
            case PAYMENT_CONFIRMATION:
                return "Confirmation de paiement";
            case DEPARTURE_REMINDER:
                return "Rappel de départ";
            case REVIEW_REQUEST:
                return "Demande d'avis";
            case CANCELLATION:
                return "Annulation";
            case PROMOTION:
                return "Promotion";
            case ADMIN_ALERT:
                return "Alerte administrateur";
            default:
                return type.name();
        }
    }
    
    /**
     * Calcule le nombre de jours depuis l'envoi
     */
    public int getDaysSinceSent() {
        if (sentAt == null) {
            return 0;
        }
        long diffInMillis = new Date().getTime() - sentAt.getTime();
        return (int) (diffInMillis / (1000 * 60 * 60 * 24));
    }
    
    /**
     * Vérifie si la notification est récente (moins de 24h)
     */
    public boolean isRecent() {
        return getDaysSinceSent() == 0;
    }
    
    /**
     * Retourne un extrait du message (100 premiers caractères)
     */
    public String getMessageExcerpt() {
        if (message == null || message.isEmpty()) {
            return "";
        }
        if (message.length() <= 100) {
            return message;
        }
        return message.substring(0, 100) + "...";
    }
    
    /**
     * Vérifie si la notification est liée à une réservation
     */
    public boolean hasReservation() {
        return reservation != null;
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
    
    public NotificationType getType() {
        return type;
    }
    
    public void setType(NotificationType type) {
        this.type = type;
    }
    
    public String getSubject() {
        return subject;
    }
    
    public void setSubject(String subject) {
        this.subject = subject;
    }
    
    public String getMessage() {
        return message;
    }
    
    public void setMessage(String message) {
        this.message = message;
    }
    
    public Date getSentAt() {
        return sentAt;
    }
    
    public void setSentAt(Date sentAt) {
        this.sentAt = sentAt;
    }
    
    public boolean isRead() {
        return isRead;
    }
    
    public void setRead(boolean read) {
        isRead = read;
    }
    
    public NotificationStatus getStatus() {
        return status;
    }
    
    public void setStatus(NotificationStatus status) {
        this.status = status;
    }
    
    public User getUser() {
        return user;
    }
    
    public void setUser(User user) {
        this.user = user;
    }
    
    public Reservation getReservation() {
        return reservation;
    }
    
    public void setReservation(Reservation reservation) {
        this.reservation = reservation;
    }
    
    // ========================
    // MÉTHODES UTILITAIRES
    // ========================
    
    @Override
    public String toString() {
        return "Notification{" +
                "id=" + id +
                ", type=" + type +
                ", subject='" + subject + '\'' +
                ", sentAt=" + sentAt +
                ", isRead=" + isRead +
                ", status=" + status +
                '}';
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Notification that = (Notification) o;
        return id != null && id.equals(that.id);
    }
    
    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}