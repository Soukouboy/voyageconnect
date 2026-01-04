package com.voyageconnect.util;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

/**
 * Classe utilitaire pour gérer l'EntityManager de JPA
 * Pattern Singleton pour avoir une seule instance de l'EntityManagerFactory
 */

public class JPAUtil {

	
	 // EntityManagerFactory est thread-safe et coûteux à créer
    // On n'en crée qu'une seule instance pour toute l'application
    private static EntityManagerFactory entityManagerFactory;
    
    // Bloc statique : s'exécute une seule fois au chargement de la classe
    static {
        try {
            // Créer l'EntityManagerFactory à partir du persistence.xml
            // "VoyageConnectPU" doit correspondre au nom dans persistence.xml
            entityManagerFactory = Persistence.createEntityManagerFactory("VoyageConnectPU");
            System.out.println("✅ EntityManagerFactory créé avec succès !");
        } catch (Exception e) {
            System.err.println("❌ Erreur lors de la création de l'EntityManagerFactory");
            e.printStackTrace();
            throw new ExceptionInInitializerError(e);
        }
    }
    
    /**
     * Retourne un nouvel EntityManager
     * IMPORTANT : Chaque thread doit avoir son propre EntityManager
     * 
     * @return EntityManager
     */
	
    public static EntityManager getEntityManager() {
        if (entityManagerFactory == null) {
            throw new IllegalStateException("EntityManagerFactory n'est pas initialisé");
        }
        return entityManagerFactory.createEntityManager();
    }
    
    /**
     * Ferme l'EntityManagerFactory
     * À appeler lors de l'arrêt de l'application
     */
    public static void closeEntityManagerFactory() {
        if (entityManagerFactory != null && entityManagerFactory.isOpen()) {
            entityManagerFactory.close();
            System.out.println("✅ EntityManagerFactory fermé");
        }
    }
    
    /**
     * Ferme un EntityManager
     * À appeler après chaque utilisation
     * 
     * @param em EntityManager à fermer
     */
    
    
    public static void closeEntityManager(EntityManager em) {
        if (em != null && em.isOpen()) {
            em.close();
        }
    }
    
    
    
}
