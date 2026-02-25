package com.voyageconnect.service;

import com.voyageconnect.dao.RoleDAO;
import com.voyageconnect.dao.UserDAO;
import com.voyageconnect.model.Role;
import com.voyageconnect.model.User;
import org.mindrot.jbcrypt.BCrypt;

import java.util.List;
import java.util.Optional;

import com.voyageconnect.util.*;

/**
 * Service d'authentification et de gestion des utilisateurs
 */
public class AuthService {
    
    private UserDAO userDAO;
    private RoleDAO roleDAO;

    private NotificationService notificationService;
    public AuthService() {
        this.userDAO = new UserDAO();
        this.roleDAO = new RoleDAO();
        this.notificationService=new NotificationService();
    }
    
    // ========================================
    // INSCRIPTION (REGISTER)
    // ========================================
    
    /**
     * Inscrit un nouvel utilisateur
     * 
     * @param email Email de l'utilisateur
     * @param password Mot de passe en clair
     * @param firstName Prénom
     * @param lastName Nom
     * @return L'utilisateur créé, ou null si l'email existe déjà
     */
    public User register(User user) {
        // 1. Vérifier si l'email existe déjà
        if (userDAO.existsByEmail(user.getEmail())) {
            throw new IllegalArgumentException("Cet email est déjà utilisé");
        }
        
        // 2. Valider les données
        validateRegistrationData(user.getEmail(), user.getPasswordHash(), user.getFirstName(), user.getLastName());
        
        // 3. Hasher le mot de passe avec BCrypt
        String passwordHash = BCrypt.hashpw(user.getPasswordHash(), BCrypt.gensalt());
        
        user.setPasswordHash(passwordHash);
        
        // 5. Assigner le rôle CLIENT par défaut
        Optional<Role> clientRole = roleDAO.findByName("ADMIN");
        if (clientRole.isPresent()) {
            user.addRole(clientRole.get());
        } else {
            throw new RuntimeException("Le rôle CLIENT n'existe pas dans la base de données");
        }
        
        // 6. Sauvegarder l'utilisateur
        User createdUser = userDAO.create(user);
        
        
        System.out.println("✅ Utilisateur inscrit : " + createdUser.getEmail());
        
      //  notificationService.sendWelcomeEmail(createdUser);
        
        notificationService.sendWelcomeEmail(createdUser);
   
        
        return createdUser;
    }
    
    
    public List<User> findAllUser(){
    	
    	return userDAO.findAll();
    	
    }
    
    // ========================================
    // CONNEXION (LOGIN)
    // ========================================
    
    /**
     * Connecte un utilisateur avec email et password
     * 
     * @param email Email de l'utilisateur
     * @param password Mot de passe en clair
     * @return L'utilisateur connecté, ou null si identifiants incorrects
     */
    public User login(String email, String password) {
        // 1. Chercher l'utilisateur par email
        Optional<User> optionalUser = userDAO.findByEmail(email);
        
        if (!optionalUser.isPresent()) {
            System.out.println("❌ Aucun utilisateur trouvé avec l'email : " + email);
            return null;
        }
        
        User user = optionalUser.get();
        
        // 2. Vérifier si le compte est activé
        if (!user.isEnabled()) {
            System.out.println("❌ Le compte est désactivé : " + email);
            throw new IllegalStateException("Votre compte a été désactivé. Contactez l'administrateur.");
        }
        
        // 3. Vérifier le mot de passe avec BCrypt
        boolean passwordMatches = BCrypt.checkpw(password, user.getPasswordHash());
        
        if (!passwordMatches) {
            System.out.println("❌ Mot de passe incorrect pour : " + email);
            return null;
        }
        
        System.out.println("✅ Connexion réussie : " + user.getEmail());
        return user;
    }
    
    // ========================================
    // VÉRIFICATIONS DE RÔLES
    // ========================================
    
    /**
     * Vérifie si un utilisateur est administrateur
     * 
     * @param user L'utilisateur à vérifier
     * @return true si l'utilisateur est admin
     */
    public boolean isAdmin(User user) {
        if (user == null) {
            return false;
        }
        return user.hasRole("ADMIN");
    }
    
    /**
     * Vérifie si un utilisateur est client
     * 
     * @param user L'utilisateur à vérifier
     * @return true si l'utilisateur est client
     */
    public boolean isClient(User user) {
        if (user == null) {
            return false;
        }
        return user.hasRole("CLIENT");
    }
    
    // ========================================
    // GESTION DU MOT DE PASSE
    // ========================================
    
    /**
     * Change le mot de passe d'un utilisateur
     * 
     * @param user L'utilisateur
     * @param oldPassword Ancien mot de passe
     * @param newPassword Nouveau mot de passe
     * @return true si le changement a réussi
     */
    public boolean changePassword(User user, String oldPassword, String newPassword) {
        // 1. Vérifier l'ancien mot de passe
        if (!BCrypt.checkpw(oldPassword, user.getPasswordHash())) {
            throw new IllegalArgumentException("L'ancien mot de passe est incorrect");
        }
        
        // 2. Valider le nouveau mot de passe
        if (newPassword == null || newPassword.length() < 6) {
            throw new IllegalArgumentException("Le nouveau mot de passe doit contenir au moins 6 caractères");
        }
        
        // 3. Hasher et sauvegarder le nouveau mot de passe
        String newPasswordHash = BCrypt.hashpw(newPassword, BCrypt.gensalt());
        user.setPasswordHash(newPasswordHash);
        userDAO.update(user);
        
        System.out.println("✅ Mot de passe changé pour : " + user.getEmail());
        return true;
    }
    
    /**
     * Réinitialise le mot de passe (sans vérifier l'ancien)
     * Utilisé par les admins ou pour "mot de passe oublié"
     * 
     * @param user L'utilisateur
     * @param newPassword Nouveau mot de passe
     */
    public void resetPassword(User user, String newPassword) {
        if (newPassword == null || newPassword.length() < 6) {
            throw new IllegalArgumentException("Le mot de passe doit contenir au moins 6 caractères");
        }
        
        String newPasswordHash = BCrypt.hashpw(newPassword, BCrypt.gensalt());
        user.setPasswordHash(newPasswordHash);
        userDAO.update(user);
        
        System.out.println("✅ Mot de passe réinitialisé pour : " + user.getEmail());
        
        // TODO: Envoyer un email de confirmation
    }
    
    // ========================================
    // GESTION DES UTILISATEURS (ADMIN)
    // ========================================
    
    /**
     * Active ou désactive un utilisateur
     * 
     * @param userId ID de l'utilisateur
     * @param enabled true pour activer, false pour désactiver
     */
    public void setUserEnabled(Long userId, boolean enabled) {
        Optional<User> optionalUser = userDAO.FindById(userId);
        
        if (optionalUser.isPresent()) {
            User user = optionalUser.get();
            user.setEnabled(enabled);
            userDAO.update(user);
            
            System.out.println("✅ Utilisateur " + (enabled ? "activé" : "désactivé") + " : " + user.getEmail());
        }
    }
    
    /**
     * Ajoute un rôle à un utilisateur (par un admin)
     * 
     * @param userId ID de l'utilisateur
     * @param roleName Nom du rôle à ajouter
     */
    public void addRoleToUser(Long userId, String roleName) {
        Optional<User> optionalUser = userDAO.FindById(userId);
        Optional<Role> optionalRole = roleDAO.findByName(roleName);
        
        if (optionalUser.isPresent() && optionalRole.isPresent()) {
            User user = optionalUser.get();
            Role role = optionalRole.get();
            
            user.addRole(role);
            userDAO.update(user);
            
            System.out.println("✅ Rôle " + roleName + " ajouté à : " + user.getEmail());
        }
    }
    
    // ========================================
    // VALIDATIONS
    // ========================================
    
    /**
     * Valide les données d'inscription
     */
    private void validateRegistrationData(String email, String password, String firstName, String lastName) {
        if (email == null || !email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            throw new IllegalArgumentException("Email invalide");
        }
        
        if (password == null || password.length() < 6) {
            throw new IllegalArgumentException("Le mot de passe doit contenir au moins 6 caractères");
        }
        
        if (firstName == null || firstName.trim().isEmpty()) {
            throw new IllegalArgumentException("Le prénom est obligatoire");
        }
        
        if (lastName == null || lastName.trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom est obligatoire");
        }
    }
    
    // ========================================
    // UTILITAIRES
    // ========================================
    
    /**
     * Trouve un utilisateur par son email
     */
    public Optional<User> findUserByEmail(String email) {
        return userDAO.findByEmail(email);
    }
    
    /**
     * Trouve un utilisateur par son ID
     */
    public Optional<User> findUserById(Long id) {
        return userDAO.FindById(id);
    }
}