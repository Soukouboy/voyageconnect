package com.voyageconnect.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;

import com.voyageconnect.model.Destination;

public class DestinationDAO extends GenericDao<Destination, Long>{

	public DestinationDAO() {
		super(Destination.class);
	}
	
	 public List<Destination> findByCountry(String country) {
	        EntityManager em = getEntityManager();
	        
	        try {
	            String jpql = "SELECT d FROM Destination d WHERE LOWER(d.country) = LOWER(:country)";
	            TypedQuery<Destination> query = em.createQuery(jpql, Destination.class);
	            query.setParameter("country", country);
	            return query.getResultList();
	        } finally {
	            em.close();
	        }
	    }
	    
	    /**
	     * Recherche des destinations par pays ou ville
	     * 
	     * @param keyword Mot-clé de recherche
	     * @return Liste des destinations correspondantes
	     */
	    public List<Destination> searchByCountryOrCity(String keyword) {
	        EntityManager em = getEntityManager();
	        
	        try {
	            String jpql = "SELECT d FROM Destination d WHERE " +
	                         "LOWER(d.country) LIKE LOWER(:keyword) OR " +
	                         "LOWER(d.city) LIKE LOWER(:keyword) OR " +
	                         "LOWER(d.region) LIKE LOWER(:keyword)";
	            TypedQuery<Destination> query = em.createQuery(jpql, Destination.class);
	            query.setParameter("keyword", "%" + keyword + "%");
	            return query.getResultList();
	        } finally {
	            em.close();
	        }
	    }
	    
	    /**
	     * Trouve toutes les destinations distinctes par pays
	     * 
	     * @return Liste des pays disponibles
	     */
	    public List<String> findAllCountries() {
	        EntityManager em = getEntityManager();
	        
	        try {
	            String jpql = "SELECT DISTINCT d.country FROM Destination d ORDER BY d.country";
	            TypedQuery<String> query = em.createQuery(jpql, String.class);
	            return query.getResultList();
	        } finally {
	            em.close();
	        }
	    }
	    
	    /**
	     * Trouve les destinations les plus populaires (avec le plus d'offres)
	     * 
	     * @param limit Nombre de destinations à retourner
	     * @return Liste des destinations populaires
	     */
	    public List<Destination> findMostPopular(int limit) {
	        EntityManager em = getEntityManager();
	        
	        try {
	            String jpql = "SELECT d FROM Destination d " +
	                         "LEFT JOIN d.offers o " +
	                         "GROUP BY d " +
	                         "ORDER BY COUNT(o) DESC";
	            TypedQuery<Destination> query = em.createQuery(jpql, Destination.class);
	            query.setMaxResults(limit);
	            return query.getResultList();
	        } finally {
	            em.close();
	        }
	    }
	
}
