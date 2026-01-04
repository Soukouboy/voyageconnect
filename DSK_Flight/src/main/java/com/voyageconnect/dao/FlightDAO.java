package com.voyageconnect.dao;

import com.voyageconnect.enums.FlightClass;
import com.voyageconnect.model.Flight;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import java.util.Date;
import java.util.List;

/**
 * DAO pour l'entité Flight
 */
public class FlightDAO extends GenericDao<Flight, Long> {
    
    public FlightDAO() {
        super(Flight.class);
    }
    
    /**
     * Trouve les vols par compagnie aérienne
     * 
     * @param airline Nom de la compagnie
     * @return Liste des vols de cette compagnie
     */
    public List<Flight> findByAirline(String airline) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT f FROM Flight f WHERE LOWER(f.airline) = LOWER(:airline) AND f.active = true";
            TypedQuery<Flight> query = em.createQuery(jpql, Flight.class);
            query.setParameter("airline", airline);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Trouve les vols par aéroport de départ
     * 
     * @param departureAirport Aéroport de départ
     * @return Liste des vols depuis cet aéroport
     */
    public List<Flight> findByDepartureAirport(String departureAirport) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT f FROM Flight f WHERE LOWER(f.departureAirport) LIKE LOWER(:airport) AND f.active = true";
            TypedQuery<Flight> query = em.createQuery(jpql, Flight.class);
            query.setParameter("airport", "%" + departureAirport + "%");
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Trouve les vols par classe (ECONOMY, BUSINESS, FIRST_CLASS)
     * 
     * @param flightClass Classe de vol
     * @return Liste des vols de cette classe
     */
    public List<Flight> findByFlightClass(FlightClass flightClass) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT f FROM Flight f WHERE f.flightClass = :flightClass AND f.active = true";
            TypedQuery<Flight> query = em.createQuery(jpql, Flight.class);
            query.setParameter("flightClass", flightClass);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Trouve les vols partant dans une période donnée
     * 
     * @param startDate Date de début
     * @param endDate Date de fin
     * @return Liste des vols dans cette période
     */
    public List<Flight> findByDepartureDateRange(Date startDate, Date endDate) {
        EntityManager em = getEntityManager();
        
        try {
            String jpql = "SELECT f FROM Flight f WHERE " +
                         "f.departureTime BETWEEN :startDate AND :endDate " +
                         "AND f.active = true " +
                         "ORDER BY f.departureTime ASC";
            TypedQuery<Flight> query = em.createQuery(jpql, Flight.class);
            query.setParameter("startDate", startDate);
            query.setParameter("endDate", endDate);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Recherche de vols avec critères multiples
     * 
     * @param departureAirport Aéroport de départ (optionnel)
     * @param arrivalAirport Aéroport d'arrivée (optionnel)
     * @param departureDate Date de départ (optionnel)
     * @param flightClass Classe de vol (optionnel)
     * @return Liste des vols correspondants
     */
    public List<Flight> searchFlights(String departureAirport, String arrivalAirport, 
                                     Date departureDate, FlightClass flightClass) {
        EntityManager em = getEntityManager();
        
        try {
            StringBuilder jpql = new StringBuilder("SELECT f FROM Flight f WHERE f.active = true");
            
            if (departureAirport != null && !departureAirport.isEmpty()) {
                jpql.append(" AND LOWER(f.departureAirport) LIKE LOWER(:departureAirport)");
            }
            if (arrivalAirport != null && !arrivalAirport.isEmpty()) {
                jpql.append(" AND LOWER(f.arrivalAirport) LIKE LOWER(:arrivalAirport)");
            }
            if (departureDate != null) {
                jpql.append(" AND DATE(f.departureTime) = DATE(:departureDate)");
            }
            if (flightClass != null) {
                jpql.append(" AND f.flightClass = :flightClass");
            }
            
            jpql.append(" ORDER BY f.departureTime ASC");
            
            TypedQuery<Flight> query = em.createQuery(jpql.toString(), Flight.class);
            
            if (departureAirport != null && !departureAirport.isEmpty()) {
                query.setParameter("departureAirport", "%" + departureAirport + "%");
            }
            if (arrivalAirport != null && !arrivalAirport.isEmpty()) {
                query.setParameter("arrivalAirport", "%" + arrivalAirport + "%");
            }
            if (departureDate != null) {
                query.setParameter("departureDate", departureDate);
            }
            if (flightClass != null) {
                query.setParameter("flightClass", flightClass);
            }
            
            return query.getResultList();
        } finally {
            em.close();
        }
    }
}