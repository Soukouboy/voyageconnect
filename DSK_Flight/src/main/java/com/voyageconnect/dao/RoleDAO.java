package com.voyageconnect.dao;

import java.util.Optional;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.TypedQuery;

import com.voyageconnect.model.Role;

public class RoleDAO extends GenericDao<Role, Long>{

	public RoleDAO( ) {
		super(Role.class);
		// TODO Auto-generated constructor stub
	}

	/**
     * Trouve un rôle par son nom
     * 
     * @param name Nom du rôle (ex: "CLIENT", "ADMIN")
     * @return Optional contenant le rôle si trouvé
     */
    public Optional<Role> findByName(String name) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT r FROM Role r WHERE r.name = :name";
            TypedQuery<Role> query = em.createQuery(jpql, Role.class);
            query.setParameter("name", name);
            
            Role role = query.getSingleResult();
            return Optional.of(role);
            
        } catch (NoResultException e) {
            return Optional.empty();
        } finally {
            em.close();
        }
    }
    
   
    public boolean existsByName(String name) {
        return findByName(name).isPresent();
    }
	
}
