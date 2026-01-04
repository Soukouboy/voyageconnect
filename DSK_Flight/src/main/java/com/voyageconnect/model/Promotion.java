package com.voyageconnect.model;


import javax.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * Entité représentant une promotion (code promo)
 * Permet d'offrir des réductions aux clients
 */
@Entity
@Table(name = "promotions")
public class Promotion implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    // ========================
    // ATTRIBUTS
    // ========================
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    /**
     * Code promo unique (ex: "SUMMER2024", "WELCOME10")
     */
    @Column(name = "code", nullable = false, unique = true, length = 50)
    private String code;
    
    @Column(name = "description", length = 255)
    private String description;
    
    /**
     * Pourcentage de réduction (ex: 10.00 = 10%)
     */
    @Column(name = "discount_percentage", nullable = false, precision = 5, scale = 2)
    private BigDecimal discountPercentage;
    
    @Temporal(TemporalType.DATE)
    @Column(name = "start_date", nullable = false)
    private Date startDate;
    
    @Temporal(TemporalType.DATE)
    @Column(name = "end_date", nullable = false)
    private Date endDate;
    
    @Column(name = "active", nullable = false)
    private boolean active = true;
    
    /**
     * Nombre maximum d'utilisations
     * null = illimité
     */
    @Column(name = "max_uses")
    private Integer maxUses;
    
    /**
     * Nombre d'utilisations actuelles
     */
    @Column(name = "current_uses", nullable = false)
    private Integer currentUses = 0;
    
    // ========================
    // CONSTRUCTEURS
    // ========================
    
    public Promotion() {
    }
    
    public Promotion(String code, String description, BigDecimal discountPercentage, 
                     Date startDate, Date endDate) {
        this.code = code;
        this.description = description;
        this.discountPercentage = discountPercentage;
        this.startDate = startDate;
        this.endDate = endDate;
        this.active = true;
        this.currentUses = 0;
    }
    
    // ========================
    // MÉTHODES MÉTIER
    // ========================
    
    /**
     * Vérifie si la promotion est valide aujourd'hui
     */
    public boolean isValidNow() {
        Date now = new Date();
        return active && 
               !now.before(startDate) && 
               !now.after(endDate) &&
               hasUsesRemaining();
    }
    
    /**
     * Vérifie s'il reste des utilisations disponibles
     */
    public boolean hasUsesRemaining() {
        if (maxUses == null) {
            return true; // Illimité
        }
        return currentUses < maxUses;
    }
    
    /**
     * Utilise la promotion (incrémente le compteur)
     * Retourne true si réussi, false si plus d'utilisations disponibles
     */
    public boolean use() {
        if (!hasUsesRemaining()) {
            return false;
        }
        currentUses++;
        return true;
    }
    
    /**
     * Calcule le montant de la réduction pour un prix donné
     * Exemple : prix = 100€, reduction = 10% → retourne 10€
     */
    public BigDecimal calculateDiscount(BigDecimal price) {
        if (price == null || discountPercentage == null) {
            return BigDecimal.ZERO;
        }
        return price.multiply(discountPercentage)
                   .divide(new BigDecimal("100"), 2, BigDecimal.ROUND_HALF_UP);
    }
    
    /**
     * Calcule le prix final après application de la réduction
     */
    public BigDecimal applyDiscount(BigDecimal price) {
        BigDecimal discount = calculateDiscount(price);
        return price.subtract(discount);
    }
    
    /**
     * Retourne le nombre d'utilisations restantes
     */
    public Integer getRemainingUses() {
        if (maxUses == null) {
            return null; // Illimité
        }
        return Math.max(0, maxUses - currentUses);
    }
    
    /**
     * Vérifie si la promotion a expiré
     */
    public boolean hasExpired() {
        return new Date().after(endDate);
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
    
    public String getCode() {
        return code;
    }
    
    public void setCode(String code) {
        this.code = code;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public BigDecimal getDiscountPercentage() {
        return discountPercentage;
    }
    
    public void setDiscountPercentage(BigDecimal discountPercentage) {
        this.discountPercentage = discountPercentage;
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
    
    public boolean isActive() {
        return active;
    }
    
    public void setActive(boolean active) {
        this.active = active;
    }
    
    public Integer getMaxUses() {
        return maxUses;
    }
    
    public void setMaxUses(Integer maxUses) {
        this.maxUses = maxUses;
    }
    
    public Integer getCurrentUses() {
        return currentUses;
    }
    
    public void setCurrentUses(Integer currentUses) {
        this.currentUses = currentUses;
    }
    
    // ========================
    // MÉTHODES UTILITAIRES
    // ========================
    
    @Override
    public String toString() {
        return "Promotion{" +
                "id=" + id +
                ", code='" + code + '\'' +
                ", discountPercentage=" + discountPercentage +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                ", active=" + active +
                '}';
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Promotion promotion = (Promotion) o;
        return id != null && id.equals(promotion.id);
    }
    
    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}