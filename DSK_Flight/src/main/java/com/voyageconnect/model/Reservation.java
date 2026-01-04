package com.voyageconnect.model;

import com.voyageconnect.enums.ReservationStatus;

import javax.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/**
 * Entité représentant une réservation
 */
@Entity
@Table(name = "reservations")
public class Reservation implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    // ========================
    // ATTRIBUTS
    // ========================
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "booking_date", nullable = false, updatable = false)
    private Date bookingDate;
    
    /**
     * Date de début du voyage
     */
    @Temporal(TemporalType.DATE)
    @Column(name = "start_date", nullable = false)
    private Date startDate;
    
    /**
     * Date de fin du voyage (peut être null pour un vol simple)
     */
    @Temporal(TemporalType.DATE)
    @Column(name = "end_date")
    private Date endDate;
    
    @Column(name = "number_of_persons", nullable = false)
    private Integer numberOfPersons = 1;
    
    @Column(name = "total_amount", nullable = false, precision = 10, scale = 2)
    private Double totalAmount;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 50)
    private ReservationStatus status = ReservationStatus.PENDING;
    
    /**
     * Numéro de confirmation unique
     * Exemple : "VGC-A1B2C3D4-E5F6"
     */
    @Column(name = "confirmation_number", unique = true, length = 100)
    private String confirmationNumber;
    
    // ========================
    // RELATIONS
    // ========================
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "offer_id", nullable = false)
    private Offer offer;
    
    /**
     * Une réservation peut avoir 0 ou 1 paiement
     */
    @OneToOne(mappedBy = "reservation", cascade = CascadeType.ALL, orphanRemoval = true)
    private Payment payment;
    
    /**
     * Une réservation peut avoir 0 ou 1 facture
     */
    @OneToOne(mappedBy = "reservation", cascade = CascadeType.ALL, orphanRemoval = true)
    private Invoice invoice;
    
    /**
     * Une réservation peut générer plusieurs notifications
     */
    @OneToMany(mappedBy = "reservation", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Notification> notifications = new HashSet<>();
    
    // ========================
    // MÉTHODES LIFECYCLE JPA
    // ========================
    
    @PrePersist
    protected void onCreate() {
        this.bookingDate = new Date();
        if (this.confirmationNumber == null) {
            this.confirmationNumber = generateConfirmationNumber();
        }
    }
    
    // ========================
    // CONSTRUCTEURS
    // ========================
    
    public Reservation() {
    }
    
    public Reservation(User user, Offer offer, Date startDate, Date endDate, 
                      Integer numberOfPersons, double totalAmount) {
        this.user = user;
        this.offer = offer;
        this.startDate = startDate;
        this.endDate = endDate;
        this.numberOfPersons = numberOfPersons;
        this.totalAmount = totalAmount;
        this.status = ReservationStatus.PENDING;
    }
    
    // ========================
    // MÉTHODES MÉTIER
    // ========================
    
    /**
     * Génère un numéro de confirmation unique
     * Format : VGC-XXXXXXXX-XXXX
     */
    private String generateConfirmationNumber() {
        String uuid = UUID.randomUUID().toString().replace("-", "").substring(0, 12).toUpperCase();
        return "VGC-" + uuid.substring(0, 8) + "-" + uuid.substring(8);
    }
    
    /**
     * Confirme la réservation
     */
    public void confirm() {
        this.status = ReservationStatus.CONFIRMED;
    }
    
    /**
     * Marque la réservation comme payée
     */
    public void markAsPaid() {
        this.status = ReservationStatus.PAID;
    }
    
    /**
     * Annule la réservation
     */
    public void cancel() {
        this.status = ReservationStatus.CANCELLED;
    }
    
    /**
     * Marque la réservation comme terminée
     */
    public void complete() {
        this.status = ReservationStatus.COMPLETED;
    }
    
    /**
     * Vérifie si la réservation peut être annulée
     */
    public boolean canBeCancelled() {
        return status == ReservationStatus.PENDING || 
               status == ReservationStatus.CONFIRMED;
    }
    
    /**
     * Vérifie si la réservation est payée
     */
    public boolean isPaid() {
        return status == ReservationStatus.PAID || 
               status == ReservationStatus.COMPLETED;
    }
    
    /**
     * Vérifie si la réservation est active
     */
    public boolean isActive() {
        return status != ReservationStatus.CANCELLED;
    }
    
    /**
     * Calcule la durée du séjour en jours
     */
    public int getDurationInDays() {
        if (startDate == null || endDate == null) {
            return 0;
        }
        long diffInMillis = endDate.getTime() - startDate.getTime();
        return (int) (diffInMillis / (1000 * 60 * 60 * 24));
    }
    
    /**
     * Vérifie si le voyage a déjà commencé
     */
    public boolean hasStarted() {
        return new Date().after(startDate);
    }
    
    /**
     * Vérifie si le voyage est terminé
     */
    public boolean isFinished() {
        if (endDate != null) {
            return new Date().after(endDate);
        }
        return hasStarted(); // Pour les vols simples
    }
    
    /**
     * Calcule le nombre de jours avant le départ
     */
    public int getDaysUntilDeparture() {
        Date now = new Date();
        if (now.after(startDate)) {
            return 0;
        }
        long diffInMillis = startDate.getTime() - now.getTime();
        return (int) (diffInMillis / (1000 * 60 * 60 * 24));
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
    
    public Date getBookingDate() {
        return bookingDate;
    }
    
    public void setBookingDate(Date bookingDate) {
        this.bookingDate = bookingDate;
    }
    
    public Date getStartDate() {
        return startDate;
    }
    
    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }
    
    public Date getEndDate() {
        return endDate;
    }
    
    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }
    
    public Integer getNumberOfPersons() {
        return numberOfPersons;
    }
    
    public void setNumberOfPersons(Integer numberOfPersons) {
        this.numberOfPersons = numberOfPersons;
    }
    
    public  Double  getTotalAmount() {
        return totalAmount;
    }
    
    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }
    
    public ReservationStatus getStatus() {
        return status;
    }
    
    public void setStatus(ReservationStatus status) {
        this.status = status;
    }
    
    public String getConfirmationNumber() {
        return confirmationNumber;
    }
    
    public void setConfirmationNumber(String confirmationNumber) {
        this.confirmationNumber = confirmationNumber;
    }
    
    public User getUser() {
        return user;
    }
    
    public void setUser(User user) {
        this.user = user;
    }
    
    public Offer getOffer() {
        return offer;
    }
    
    public void setOffer(Offer offer) {
        this.offer = offer;
    }
    
    public Payment getPayment() {
        return payment;
    }
    
    public void setPayment(Payment payment) {
        this.payment = payment;
    }
    
    public Invoice getInvoice() {
        return invoice;
    }
    
    public void setInvoice(Invoice invoice) {
        this.invoice = invoice;
    }
    
    public Set<Notification> getNotifications() {
        return notifications;
    }
    
    public void setNotifications(Set<Notification> notifications) {
        this.notifications = notifications;
    }
    
    // ========================
    // MÉTHODES UTILITAIRES
    // ========================
    
    @Override
    public String toString() {
        return "Reservation{" +
                "id=" + id +
                ", confirmationNumber='" + confirmationNumber + '\'' +
                ", bookingDate=" + bookingDate +
                ", startDate=" + startDate +
                ", numberOfPersons=" + numberOfPersons +
                ", totalAmount=" + totalAmount +
                ", status=" + status +
                '}';
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Reservation that = (Reservation) o;
        return id != null && id.equals(that.id);
    }
    
    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}