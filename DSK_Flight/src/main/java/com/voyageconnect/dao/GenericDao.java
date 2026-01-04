package com.voyageconnect.dao;

import java.util.List;
import java.util.Optional;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;

import com.voyageconnect.util.JPAUtil;

public class GenericDao <T,ID> implements IGenericDao<T, ID> {
    // Classe de l'entité (ex: User.class, Role.class)
    protected Class<T> entityClass;
    
    /**
     * Constructeur
     * @param entityClass La classe de l'entité à gérer
     */
    public GenericDao(Class<T> entityClass) {
        this.entityClass = entityClass;
    }

	
	@Override
	public T create(T entity) {
		// TODO Auto-generated method stub
		EntityManager em=JPAUtil.getEntityManager();
		
		 EntityTransaction tx = null;
		 try {
	            tx = em.getTransaction();
	            tx.begin();
	            
	            em.persist(entity); // INSERT INTO
	            
	            tx.commit();
	            return entity;
	            
	        } catch (Exception e) {
	            if (tx != null && tx.isActive()) {
	                tx.rollback();
	            }
	            throw new RuntimeException("Erreur lors de la création de " + entityClass.getSimpleName(), e);
	        } finally {
	            em.close();
	        }
	}

	@Override
	public Optional<T> FindById(ID id) {
		 EntityManager em = JPAUtil.getEntityManager();
	        
	        try {
	            T entity = em.find(entityClass, id); // SELECT * FROM table WHERE id = ?
	            return Optional.ofNullable(entity);
	        } finally {
	            em.close();
	        }
	}

	@Override
	public List<T> findAll() {
		 EntityManager em = JPAUtil.getEntityManager();
	        
	        try {
	            String jpql = "SELECT e FROM " + entityClass.getSimpleName() + " e";
	            TypedQuery<T> query = em.createQuery(jpql, entityClass);
	            return query.getResultList();
	            
	        } finally {
	            em.close();
	        }
	}

	@Override
	public T update(T entity) {
		EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = null;
        
        try {
            tx = em.getTransaction();
            tx.begin();
            
            T updatedEntity = em.merge(entity); // UPDATE table SET ... WHERE id = ?
            
            tx.commit();
            return updatedEntity;
            
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            throw new RuntimeException("Erreur lors de la mise à jour de " + entityClass.getSimpleName(), e);
        } finally {
            em.close();
        }
	}

	@Override
	public boolean delete(ID id) {
		 EntityManager em = JPAUtil.getEntityManager();
	        EntityTransaction tx = null;
	        
	        try {
	            tx = em.getTransaction();
	            tx.begin();
	            
	            T entity = em.find(entityClass, id);
	            if (entity != null) {
	                em.remove(entity); // DELETE FROM table WHERE id = ?
	                tx.commit();
	                return true;
	            }
	            
	            tx.commit();
	            return false;
	            
	        } catch (Exception e) {
	            if (tx != null && tx.isActive()) {
	                tx.rollback();
	            }
	            throw new RuntimeException("Erreur lors de la suppression de " + entityClass.getSimpleName(), e);
	        } finally {
	            em.close();
	        }
	}
	
	
	 /**
     * Compte le nombre total d'entités
     * 
     * @return Le nombre d'entités
     */
    public long count() {
        EntityManager em = JPAUtil.getEntityManager();
        
        try {
            String jpql = "SELECT COUNT(e) FROM " + entityClass.getSimpleName() + " e";
            TypedQuery<Long> query = em.createQuery(jpql, Long.class);
            return query.getSingleResult();
        } finally {
            em.close();
        }
    }
    
   
   
    
    /**
     * Obtient un EntityManager (pour les DAO enfants qui ont besoin de requêtes personnalisées)
     * 
     * @return Un nouvel EntityManager
     */
    protected EntityManager getEntityManager() {
        return JPAUtil.getEntityManager();
    }
    
   

	
	
}
