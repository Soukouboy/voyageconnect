package com.voyageconnect.test;
 

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import com.voyageconnect.model.Offer;
import com.voyageconnect.model.Role;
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
     
        Long id= Long.parseLong("1");
       
      //  User user= new User("Soukouna","Diadie","06 49947330","soukounadiadie6@gmail.com","Soukouna2004");
     //  Role role = new Role ("ADMIN");
        
        Optional<User> user=authService.findUserByEmail("soukounadiadie6@gmail.com");
    //   Set<Role> roles = new HashSet<Role>();
       
        
      //  User user1 = authService.register(user);
        
       
     List <User>  users= authService.findAllUser();
     
     for (User user1:users) {
    	 
    	 System.out.println(user1.toString());
    	 
     }
        
        
        
    }
}

