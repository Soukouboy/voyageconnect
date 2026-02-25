package com.voyageconnect.model;

import javax.persistence.*;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

@Entity
@Table(name = "users")
public class User implements Serializable{

	private static final long serialVersionUID=1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long Id;
	
	 @Column(name = "first_name", nullable = false, length = 100)
	    private String firstName;
	    
	    @Column(name = "last_name", nullable = false, length = 100)
	    private String lastName;
	    
	    @Column(name = "number", nullable = false ,length = 15)
	    private String number;
	    
	    /**
	     * Email unique pour l'authentification
	     */
	    @Column(name = "email", nullable = false, unique = true, length = 255)
	    private String email;
	    
	    /**
	     * Mot de passe hashé avec BCrypt
	     * IMPORTANT : Ne JAMAIS stocker le mot de passe en clair !
	     */
	    @Column(name = "password_hash", nullable = false, length = 255)
	    private String passwordHash;
	    
	    /**
	     * Permet de désactiver un compte sans le supprimer
	     */
	    @Column(name = "enabled", nullable = false)
	    private boolean enabled = true;
	    
	    /**
	     * Date de création du compte
	     * 
	     * @Temporal : Indique le type de date à stocker
	     * TIMESTAMP : Stocke date + heure
	     */
	    @Temporal(TemporalType.TIMESTAMP)
	    @Column(name = "created_at", nullable = false, updatable = false)
	    private Date createdAt;
	    
	    // ========================
	    // RELATIONS
	    // ========================
	    
	    /**
	     * RELATION MANY-TO-MANY avec Role
	     * 
	     * @JoinTable : Définit la table de liaison
	     * - name : nom de la table intermédiaire
	     * - joinColumns : colonne qui référence User
	     * - inverseJoinColumns : colonne qui référence Role
	     * 
	     * fetch = FetchType.EAGER : Les rôles sont chargés immédiatement
	     *                            (pratique pour vérifier les permissions)
	     */
	    
	    @ManyToMany(fetch = FetchType.EAGER)
	    @JoinTable(
	        name = "user_roles",
	        joinColumns = @JoinColumn(name = "user_id"),
	        inverseJoinColumns = @JoinColumn(name = "role_id")
	    )
	    private List<Role> roles= new ArrayList<>();
	    
	    
	    /**
	     * RELATION ONE-TO-MANY avec Reservation
	     * Un user peut avoir plusieurs réservations
	     * 
	     * mappedBy = "user" : La relation est gérée par Reservation
	     * cascade = CascadeType.ALL : Si on supprime l'user, on supprime ses réservations
	     * orphanRemoval : Si on retire une réservation de la liste, elle est supprimée de la BDD
	     */
	    
	    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
	    private Set<Reservation> reservations = new HashSet<>();
	    
	    
	    /**
	     * RELATION ONE-TO-MANY avec Review
	     */
	    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
	    private Set<Review> reviews = new HashSet<>();
	    
	    /**
	     * RELATION ONE-TO-MANY avec Notification
	     */
	    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
	    private Set<Notification> notifications = new HashSet<>();
	    
	 

	    // ========================
	    // MÉTHODES LIFECYCLE JPA
	    // ========================
	    
	    /**
	     * @PrePersist : S'exécute automatiquement AVANT l'insertion en BDD
	     * Initialise la date de création
	     */
	    @PrePersist
	    protected void onCreate() {
	        this.createdAt = new Date();
	    }
	    

	    public User() {
	    }
	    
	    public User(String firstName, String lastName, String number,String email, String passwordHash) {
	        this.firstName = firstName;
	        this.number=number;
	        this.lastName = lastName;
	        this.email = email;
	        this.passwordHash = passwordHash;
	        this.enabled = true;
	    }
	    
	    
	    // ========================
	    // MÉTHODES MÉTIER
	    // ========================
	    
	    
	    public String getNumber() {
			return number;
		}


		public void setNumber(String number) {
			this.number = number;
		}


		public Set<Reservation> getReservations() {
			return reservations;
		}


		public void setReservations(Set<Reservation> reservations) {
			this.reservations = reservations;
		}


		/**
	     * Vérifie si l'utilisateur a un rôle spécifique
	     * Exemple : user.hasRole("ADMIN")
	     */
		
	    public boolean hasRole(String roleName) {
	        return roles.stream()
	                .anyMatch(role -> role.getName().equals(roleName));
	    }
	    
	  
	    
	    /**
	     * Ajoute un rôle à l'utilisateur
	     */
	    public void addRole(Role role) {
	        this.roles.add(role);
	       
	    }
	    
	    /**
	     * Retire un rôle à l'utilisateur
	     */
	    public void removeRole(Role role) {
	        this.roles.remove(role);
	        role.getUsers().remove(this);
	    }
	    
	    /**
	     * Retourne le nom complet
	     */
	    public String getFullName() {
	        return firstName + " " + lastName;
	    }


		public Long getId() {
			return Id;
		}


		public void setId(Long id) {
			Id = id;
		}


		public String getFirstName() {
			return firstName;
		}


		public void setFirstName(String firstName) {
			this.firstName = firstName;
		}


		public String getLastName() {
			return lastName;
		}


		public void setLastName(String lastName) {
			this.lastName = lastName;
		}


		public String getEmail() {
			return email;
		}


		public void setEmail(String email) {
			this.email = email;
		}


		public String getPasswordHash() {
			return passwordHash;
		}


		public void setPasswordHash(String passwordHash) {
			this.passwordHash = passwordHash;
		}


		public boolean isEnabled() {
			return enabled;
		}


		public void setEnabled(boolean enabled) {
			this.enabled = enabled;
		}


		public Date getCreatedAt() {
			return createdAt;
		}


		public void setCreatedAt(Date createdAt) {
			this.createdAt = createdAt;
		}


		public List<Role> getRoles() {
			return roles;
		}


		public void setRoles(List<Role> roles) {
			this.roles = roles;
		}


		public Set<Review> getReviews() {
			return reviews;
		}


		public void setReviews(Set<Review> reviews) {
			this.reviews = reviews;
		}


		public Set<Notification> getNotifications() {
			return notifications;
		}


		public void setNotifications(Set<Notification> notifications) {
			this.notifications = notifications;
		}


		@Override
		public String toString() {
			return "User [Id=" + Id + ", firstName=" + firstName + ", lastName=" + lastName + ", email=" + email
					+ ", passwordHash=" + passwordHash + ", enabled=" + enabled + ", createdAt=" + createdAt + "]";
		}


		@Override
		public int hashCode() {
			return getClass().hashCode();
		}

 
		@Override 
		public boolean equals(Object o) {
			
			if(this==o) return true;
			if(o==null || getClass()!=o.getClass()) return false;
			
			User user= (User) o;
			return Id!=null && Id.equals(user.Id);
		}
	    
	    
		
		
}
