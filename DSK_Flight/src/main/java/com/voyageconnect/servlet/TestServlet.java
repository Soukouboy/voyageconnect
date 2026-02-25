package com.voyageconnect.servlet;

import com.voyageconnect.model.User;
import com.voyageconnect.service.AuthService;

import com.voyageconnect.dao.DestinationDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/**
 * Servlet pour la connexion des utilisateurs
 */
//@WebServlet("/login")
public class TestServlet extends HttpServlet {
    
    private AuthService authService;
    
    @Override
    public void init() throws ServletException {
        authService = new AuthService();
    }
    
    /**
     * GET : Affiche le formulaire de connexion
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Si l'utilisateur est déjà connecté, rediriger vers le dashboard
        HttpSession session = request.getSession(false);
        if (session != null && session.getAttribute("user") != null) {
            response.sendRedirect(request.getContextPath() + "/dashboard");
            return;
        }
        
        // Afficher la page de connexion
        request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
    }
    
    /**
     * POST : Traite la connexion
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Récupérer les paramètres du formulaire
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String remember = request.getParameter("remember"); // Checkbox "Se souvenir de moi"
        
        try {
            // Tenter la connexion
            User user = authService.login(email, password);
            
            if (user != null) {
                // Connexion réussie : créer la session
                HttpSession session = request.getSession();
                session.setAttribute("user", user);
                session.setAttribute("userId", user.getId());
                session.setAttribute("userEmail", user.getEmail());
                session.setAttribute("userName", user.getFullName());
                session.setAttribute("isAdmin", authService.isAdmin(user));
                
                // Durée de la session
                if ("on".equals(remember)) {
                    session.setMaxInactiveInterval(30 * 24 * 60 * 60); // 30 jours
                } else {
                    session.setMaxInactiveInterval(30 * 60); // 30 minutes
                }
                
                // Rediriger selon le rôle
                if (authService.isAdmin(user)) {
                    response.sendRedirect(request.getContextPath() + "/admin/dashboard");
                } 
                else {
                        response.sendRedirect(request.getContextPath() + "/home");
                }
                
            } else {
                // Connexion échouée
                request.setAttribute("errorMessage", "Email ou mot de passe incorrect");
                request.setAttribute("email", email);
                request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
            }
            
        } catch (IllegalStateException e) {
            // Compte désactivé
            request.setAttribute("errorMessage", e.getMessage());
            request.setAttribute("email", email);
            request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
            
        } catch (Exception e) {
            // Erreur inattendue
            e.printStackTrace();
            request.setAttribute("errorMessage", "Une erreur s'est produite. Veuillez réessayer.");
            request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
        }
    }
}