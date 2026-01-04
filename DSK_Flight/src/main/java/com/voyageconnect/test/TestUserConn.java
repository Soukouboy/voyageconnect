package com.voyageconnect.test;
 

import com.voyageconnect.model.User;
import com.voyageconnect.service.AuthService;
import com.voyageconnect.service.NotificationService;
import com.voyageconnect.service.OfferService;
import com.voyageconnect.util.JPAUtil;

/**
 * Test du système d'authentification
 */
public class TestUserConn {
    
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  TEST DU SYSTÈME D'AUTHENTIFICATION");
        System.out.println("========================================\n");
        
        AuthService authService = new AuthService();
        
        try {
            // ==========================================
   
        	OfferService offerService = new OfferService();

        	
            
   } catch (Exception e) {
            System.err.println("\n❌ ERREUR DÉTECTÉE !");
            System.err.println("=====================================");
            e.printStackTrace();
            System.err.println("=====================================");
        } finally {
            // Fermer l'EntityManagerFactory
            JPAUtil.closeEntityManagerFactory();
            System.out.println("\n🔒 Ressources fermées.");
        }
    }
  
}

