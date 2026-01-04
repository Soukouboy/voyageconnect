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
 * Filtre pour protéger les pages d'administration
 * 
 * Ce filtre vérifie que l'utilisateur connecté a le rôle ADMIN
 */
@WebFilter(urlPatterns = {
    "/admin",
    "/admin/*"
})
public class AdminFilter implements Filter {
    
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        System.out.println("✅ AdminFilter initialisé");
    }
    
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) 
            throws IOException, ServletException {
        
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        
        // Récupérer la session
        HttpSession session = httpRequest.getSession(false);
        
        // Vérifier si l'utilisateur est connecté
        boolean isLoggedIn = (session != null && session.getAttribute("user") != null);
        
        if (!isLoggedIn) {
            // Pas connecté : rediriger vers login
            String contextPath = httpRequest.getContextPath();
            httpResponse.sendRedirect(contextPath + "/login");
            return;
        }
        
        // Vérifier si l'utilisateur est admin
        Boolean isAdmin = (Boolean) session.getAttribute("isAdmin");
        
        if (isAdmin != null && isAdmin) {
            // C'est un admin : continuer la requête
            chain.doFilter(request, response);
        } else {
            // Pas admin : erreur 403 (Accès interdit)
            httpResponse.sendError(HttpServletResponse.SC_FORBIDDEN, 
                "Accès refusé : vous n'avez pas les permissions nécessaires");
        }
    }
    
    @Override
    public void destroy() {
        System.out.println("❌ AdminFilter détruit");
    }
}