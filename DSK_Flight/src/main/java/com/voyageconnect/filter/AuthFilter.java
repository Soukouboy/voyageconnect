package com.voyageconnect.filter;

import com.voyageconnect.dao.DestinationDAO;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/**
 * Filtre pour protéger les pages nécessitant une authentification
 * 
 * Ce filtre intercepte toutes les requêtes vers les URLs protégées
 * et vérifie si l'utilisateur est connecté
 */
@WebFilter(urlPatterns = {
    "/dashboard",
    "/dashboard/*",
    "/booking",
    "/booking/*",
    "/payment",
    "/payment/*",
    "/profile",
    "/profile/*",
    "/reservations",
    "/reservations/*"
})
public class AuthFilter implements Filter {
    
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        System.out.println("✅ AuthFilter initialisé");
    }
    
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) 
            throws IOException, ServletException {
        
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        
        // Récupérer la session (sans en créer une nouvelle)
        HttpSession session = httpRequest.getSession(false);
        
        // Récupérer l'URL demandée
        String requestURI = httpRequest.getRequestURI();
        String contextPath = httpRequest.getContextPath();
        
        // Vérifier si l'utilisateur est connecté
        boolean isLoggedIn = (session != null && session.getAttribute("user") != null);
        
        if (isLoggedIn) {
            // Utilisateur connecté : continuer la requête
            chain.doFilter(request, response);
        } else {
            // Utilisateur non connecté : sauvegarder l'URL et rediriger vers login
            
            // Sauvegarder l'URL complète pour redirection après connexion
            String queryString = httpRequest.getQueryString();
            String redirectUrl = requestURI;
            if (queryString != null) {
                redirectUrl += "?" + queryString;
            }
            
            // Créer une session temporaire pour stocker l'URL
            HttpSession newSession = httpRequest.getSession();
            newSession.setAttribute("redirectAfterLogin", redirectUrl);
            
            // Ajouter un message
            newSession.setAttribute("infoMessage", "Veuillez vous connecter pour accéder à cette page");
            
            // Rediriger vers la page de connexion
            httpResponse.sendRedirect(contextPath + "/login");
        }
    }
    
    @Override
    public void destroy() {
        System.out.println("❌ AuthFilter détruit");
    }
}