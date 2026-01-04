package com.voyageconnect.model;

import com.voyageconnect.enums.PaymentMethod;
import com.voyageconnect.enums.PaymentStatus;

import javax.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.UUID;

/**
 * Entité représentant un paiement
 */
@Entity
@Table(name = "payments")
public class Payment implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    // ========================
    // ATTRIBUTS
    // ========================
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "payment_date", nullable = false, updatable = false)
    private Date paymentDate;
    
    @Column(name = "amount", nullable = false, precision = 10, scale = 2)
    private Double amount;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "method", nullable = false, length = 50)
    private PaymentMethod method;
    
    /**
     * ID de transaction fourni par la passerelle de paiement
     * Exemple : "txn_1234567890abcdef"
     */
    @Column(name = "transaction_id", unique = true, length = 255)
    private String transactionId;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 50)
    private PaymentStatus status = PaymentStatus.PENDING;
    
    // ========================
    // RELATIONS
    // ========================
    
    /**
     * Relation ONE-TO-ONE avec Reservation
     * Un paiement est lié à exactement une réservation
     */
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reservation_id", nullable = false, unique = true)
    private Reservation reservation;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    /**
     * Relation ONE-TO-ONE avec Invoice
     * Un paiement génère une facture
     */
    @OneToOne(mappedBy = "payment", cascade = CascadeType.ALL, orphanRemoval = true)
    private Invoice invoice;
    
    // ========================
    // MÉTHODES LIFECYCLE JPA
    // ========================
    
    @PrePersist
    protected void onCreate() {
        this.paymentDate = new Date();
        if (this.transactionId == null) {
            this.transactionId = generateTransactionId();
        }
    }
    
    // ========================
    // CONSTRUCTEURS
    // ========================
    
    public Payment() {
    }
    
    public Payment(Reservation reservation, User user, Double amount, PaymentMethod method) {
        this.reservation = reservation;
        this.user = user;
        this.amount = amount;
        this.method = method;
        this.status = PaymentStatus.PENDING;
    }
    
    // ========================
    // MÉTHODES MÉTIER
    // ========================
    
    /**
     * Génère un ID de transaction unique
     * Format : txn_XXXXXXXXXXXXXXXX
     */
    private String generateTransactionId() {
        String uuid = UUID.randomUUID().toString().replace("-", "");
        return "txn_" + uuid.substring(0, 16);
    }
    
    /**
     * Marque le paiement comme complété
     */
    public void complete() {
        this.status = PaymentStatus.COMPLETED;
        if (reservation != null) {
            reservation.markAsPaid();
        }
    }
    
    /**
     * Marque le paiement comme échoué
     */
    public void fail() {
        this.status = PaymentStatus.FAILED;
    }
    
    /**
     * Rembourse le paiement
     */
    public void refund() {
        if (status != PaymentStatus.COMPLETED) {
            throw new IllegalStateException("Seul un paiement complété peut être remboursé");
        }
        this.status = PaymentStatus.REFUNDED;
        if (reservation != null) {
            reservation.cancel();
        }
    }
    
    /**
     * Vérifie si le paiement est réussi
     */
    public boolean isSuccessful() {
        return status == PaymentStatus.COMPLETED;
    }
    
    /**
     * Vérifie si le paiement peut être remboursé
     */
    public boolean canBeRefunded() {
        return status == PaymentStatus.COMPLETED;
    }
    
    /**
     * Vérifie si le paiement est en attente
     */
    public boolean isPending() {
        return status == PaymentStatus.PENDING;
    }
    
    /**
     * Retourne le nom de la méthode de paiement en français
     */
    public String getMethodName() {
        if (method == null) {
            return "Non défini";
        }
        switch (method) {
            case CREDIT_CARD:
                return "Carte de crédit";
            case PAYPAL:
                return "PayPal";
            case BANK_TRANSFER:
                return "Virement bancaire";
            default:
                return method.name();
        }
    }
    
    /**
     * Retourne le statut en français
     */
    public String getStatusName() {
        if (status == null) {
            return "Non défini";
        }
        switch (status) {
            case PENDING:
                return "En attente";
            case COMPLETED:
                return "Complété";
            case FAILED:
                return "Échoué";
            case REFUNDED:
                return "Remboursé";
            default:
                return status.name();
        }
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
    
    public Date getPaymentDate() {
        return paymentDate;
    }
    
    public void setPaymentDate(Date paymentDate) {
        this.paymentDate = paymentDate;
    }
    
    public Double getAmount() {
        return amount;
    }
    
    public void setAmount(Double double1) {
        this.amount = double1;
    }
    
    public PaymentMethod getMethod() {
        return method;
    }
    
    public void setMethod(PaymentMethod method) {
        this.method = method;
    }
    
    public String getTransactionId() {
        return transactionId;
    }
    
    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }
    
    public PaymentStatus getStatus() {
        return status;
    }
    
    public void setStatus(PaymentStatus status) {
        this.status = status;
    }
    
    public Reservation getReservation() {
        return reservation;
    }
    
    public void setReservation(Reservation reservation) {
        this.reservation = reservation;
    }
    
    public User getUser() {
        return user;
    }
    
    public void setUser(User user) {
        this.user = user;
    }
    
    public Invoice getInvoice() {
        return invoice;
    }
    
    public void setInvoice(Invoice invoice) {
        this.invoice = invoice;
    }
    
    // ========================
    // MÉTHODES UTILITAIRES
    // ========================
    
    @Override
    public String toString() {
        return "Payment{" +
                "id=" + id +
                ", transactionId='" + transactionId + '\'' +
                ", paymentDate=" + paymentDate +
                ", amount=" + amount +
                ", method=" + method +
                ", status=" + status +
                '}';
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Payment payment = (Payment) o;
        return id != null && id.equals(payment.id);
    }
    
    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}