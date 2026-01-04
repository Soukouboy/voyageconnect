package com.voyageconnect.model;

import javax.persistence.*;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;
/**
 * Entité représentant un rôle utilisateur (CLIENT, ADMIN)
 */
@Entity
@Table(name = "roles")
public class Role  implements Serializable{

	  private static final long serialVersionUID = 1L;
	    
	// ========================
    // ATTRIBUTS
    // ========================
	
	  @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;
	    
	    @Column(name = "name", nullable = false, unique = true, length = 50)
	    private String name;
	    
	    // Relation Many-to-Many avec User
	    // mappedBy = "roles" signifie que c'est User qui gère la relation
	    @ManyToMany(mappedBy = "roles")
	    private Set<User> users = new HashSet<>();
	    
	    // ========================
	    // CONSTRUCTEURS
	    // ========================
	    
	    public Role() {
	        // Constructeur vide requis par JPA
	    }
	    
	    public Role(String name) {
	        this.name = name;
	    }

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public Set<User> getUsers() {
			return users;
		}

		public void setUsers(Set<User> users) {
			this.users = users;
		}

		@Override
		public String toString() {
			return "Role [id=" + id + ", name=" + name + "]";
		}
	   
		 /**
	     * IMPORTANT : equals() et hashCode() basés sur l'ID
	     * Nécessaire pour que JPA gère correctement les collections
	     */
	    @Override
	    public boolean equals(Object o) {
	        if (this == o) return true;
	        if (o == null || getClass() != o.getClass()) return false;
	        Role role = (Role) o;
	        return id != null && id.equals(role.id);
	    }
	    
	    @Override
	    public int hashCode() {
	        return getClass().hashCode();
	    }
		
	  
}
