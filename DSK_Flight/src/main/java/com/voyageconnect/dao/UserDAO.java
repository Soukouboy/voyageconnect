package com.voyageconnect.dao;

import java.util.List;
import java.util.Optional;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.TypedQuery;

import com.voyageconnect.model.User;

public class UserDAO extends GenericDao<User, Long>{

	public UserDAO() {
		super(User.class);
		
	}
	
	
	  /**
     * Trouve un utilisateur par son email
     * 
     * @param email Email de l'utilisateur
     * @return Optional contenant l'utilisateur si trouvé
     */
    public Optional<User> findByEmail(String email) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT u FROM User u WHERE u.email = :email";
            TypedQuery<User> query = em.createQuery(jpql, User.class);
            query.setParameter("email", email);
            
            User user = query.getSingleResult();
            return Optional.of(user);
            
        } catch (NoResultException e) {
            return Optional.empty();
        } finally {
            em.close();
        }
    }
    
    /**
     * Vérifie si un email existe déjà
     * 
     * @param email Email à vérifier
     * @return true si l'email existe
     */
    public boolean existsByEmail(String email) {
        return findByEmail(email).isPresent();
    }
    
    /**
     * Trouve tous les utilisateurs actifs
     * 
     * @return Liste des utilisateurs actifs
     */
    public List<User> findAllActive() {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT u FROM User u WHERE u.enabled = true";
            TypedQuery<User> query = em.createQuery(jpql, User.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Trouve tous les utilisateurs avec un rôle spécifique
     * 
     * @param roleName Nom du rôle (ex: "ADMIN", "CLIENT")
     * @return Liste des utilisateurs ayant ce rôle
     */
    public List<User> findByRole(String roleName) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT DISTINCT u FROM User u JOIN u.roles r WHERE r.name = :roleName";
            TypedQuery<User> query = em.createQuery(jpql, User.class);
            query.setParameter("roleName", roleName);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Recherche des utilisateurs par nom ou prénom
     * 
     * @param keyword Mot-clé de recherche
     * @return Liste des utilisateurs correspondants
     */
    public List<User> searchByName(String keyword) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT u FROM User u WHERE " +
                         "LOWER(u.firstName) LIKE LOWER(:keyword) OR " +
                         "LOWER(u.lastName) LIKE LOWER(:keyword)";
            TypedQuery<User> query = em.createQuery(jpql, User.class);
            query.setParameter("keyword", "%" + keyword + "%");
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Compte le nombre d'utilisateurs par rôle
     * 
     * @param roleName Nom du rôle
     * @return Nombre d'utilisateurs ayant ce rôle
     */
    public long countByRole(String roleName) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT COUNT(DISTINCT u) FROM User u JOIN u.roles r WHERE r.name = :roleName";
            TypedQuery<Long> query = em.createQuery(jpql, Long.class);
            query.setParameter("roleName", roleName);
            return query.getSingleResult();
        } finally {
            em.close();
        }
    }
}
