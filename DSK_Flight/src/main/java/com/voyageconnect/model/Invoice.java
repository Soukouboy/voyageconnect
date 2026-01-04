package com.voyageconnect.model;

import com.voyageconnect.enums.InvoiceStatus;

import javax.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * Entité représentant une facture
 * Générée automatiquement après un paiement réussi
 */
@Entity
@Table(name = "invoices")
public class Invoice implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    // ========================
    // ATTRIBUTS
    // ========================
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    /**
     * Numéro de facture unique
     * Format : INV-YYYY-NNNNNN (ex: INV-2024-000123)
     */
    @Column(name = "invoice_number", nullable = false, unique = true, length = 100)
    private String invoiceNumber;
    
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "issue_date", nullable = false, updatable = false)
    private Date issueDate;
    
    @Column(name = "total_amount", nullable = false, precision = 10, scale = 2)
    private Double totalAmount;
    
    /**
     * Montant de la TVA (20% au Maroc, 0% si exonéré)
     */
    @Column(name = "tax_amount", precision = 10, scale = 2)
    private Double taxAmount = 0.0;
    
    /**
     * Chemin ou URL du PDF généré
     * Exemple : "/invoices/2024/INV-2024-000123.pdf"
     */
    @Column(name = "pdf_url", length = 500)
    private String pdfUrl;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 50)
    private InvoiceStatus status = InvoiceStatus.GENERATED;
    
    // ========================
    // RELATIONS
    // ========================
    
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reservation_id", nullable = false, unique = true)
    private Reservation reservation;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "payment_id", nullable = false, unique = true)
    private Payment payment;
    
    // ========================
    // MÉTHODES LIFECYCLE JPA
    // ========================
    
    @PrePersist
    protected void onCreate() {
        this.issueDate = new Date();
        if (this.invoiceNumber == null) {
            this.invoiceNumber = generateInvoiceNumber();
        }
    }
    
    // ========================
    // CONSTRUCTEURS
    // ========================
    
    public Invoice() {
    }
    
    public Invoice(Reservation reservation, User user, Payment payment, 
                   Double totalAmount, Double taxAmount) {
        this.reservation = reservation;
        this.user = user;
        this.payment = payment;
        this.totalAmount = totalAmount;
        this.taxAmount = taxAmount;
        this.status = InvoiceStatus.GENERATED;
    }
    
    // ========================
    // MÉTHODES MÉTIER
    // ========================
    
    /**
     * Génère un numéro de facture unique
     * Format : INV-YYYY-NNNNNN
     */
    private String generateInvoiceNumber() {
        // Obtenir l'année actuelle
        int year = new Date().getYear() + 1900;
        
        // Générer un numéro séquentiel (simplifié - en production, utiliser une séquence BDD)
        long timestamp = System.currentTimeMillis();
        String sequenceNumber = String.format("%06d", timestamp % 1000000);
        
        return "INV-" + year + "-" + sequenceNumber;
    }
    
    /**
     * Calcule le montant HT (Hors Taxes)
     */
    public Double getAmountExcludingTax() {
        if (totalAmount == null) {
            return 0.0;
        }
        if (taxAmount == null || taxAmount.equals(BigDecimal.ZERO)) {
            return totalAmount;
        }
        return totalAmount-taxAmount ;
    }
    
    
    /**
     * Calcule le taux de TVA en pourcentage
     */
    public  Double getTaxRate() {
        Double amountHT = getAmountExcludingTax();
        if (amountHT.equals(BigDecimal.ZERO) || taxAmount == null) {
            return 0.0;
        }
        return taxAmount*100  ;
    }
    
    /**
     * Marque la facture comme envoyée
     */
    public void markAsSent() {
        this.status = InvoiceStatus.SENT;
    }
    
    /**
     * Marque la facture comme payée
     */
    public void markAsPaid() {
        this.status = InvoiceStatus.PAID;
    }
    
    /**
     * Vérifie si la facture a été générée
     */
    public boolean isGenerated() {
        return status == InvoiceStatus.GENERATED || 
               status == InvoiceStatus.SENT || 
               status == InvoiceStatus.PAID;
    }
    
    /**
     * Vérifie si le PDF a été généré
     */
    public boolean hasPdf() {
        return pdfUrl != null && !pdfUrl.isEmpty();
    }
    
    /**
     * Retourne le nom du fichier PDF
     */
    public String getPdfFilename() {
        if (pdfUrl == null) {
            return null;
        }
        return invoiceNumber + ".pdf";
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
    
    public String getInvoiceNumber() {
        return invoiceNumber;
    }
    
    public void setInvoiceNumber(String invoiceNumber) {
        this.invoiceNumber = invoiceNumber;
    }
    
    public Date getIssueDate() {
        return issueDate;
    }
    
    public void setIssueDate(Date issueDate) {
        this.issueDate = issueDate;
    }
    
    public Double getTotalAmount() {
        return totalAmount;
    }
    
    public void setTotalAmount(Double double1) {
        this.totalAmount = double1;
    }
    
    public Double getTaxAmount() {
        return taxAmount;
    }
    
    public void setTaxAmount(Double taxAmount2) {
        this.taxAmount = taxAmount2;
    }
    
    public String getPdfUrl() {
        return pdfUrl;
    }
    
    public void setPdfUrl(String pdfUrl) {
        this.pdfUrl = pdfUrl;
    }
    
    public InvoiceStatus getStatus() {
        return status;
    }
    
    public void setStatus(InvoiceStatus status) {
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
    
    public Payment getPayment() {
        return payment;
    }
    
    public void setPayment(Payment payment) {
        this.payment = payment;
    }
    
    // ========================
    // MÉTHODES UTILITAIRES
    // ========================
    
    @Override
    public String toString() {
        return "Invoice{" +
                "id=" + id +
                ", invoiceNumber='" + invoiceNumber + '\'' +
                ", issueDate=" + issueDate +
                ", totalAmount=" + totalAmount +
                ", taxAmount=" + taxAmount +
                ", status=" + status +
                '}';
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Invoice invoice = (Invoice) o;
        return id != null && id.equals(invoice.id);
    }
    
    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}