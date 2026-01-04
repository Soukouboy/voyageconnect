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

import java.io.IOException;

/**
 * Filtre pour forcer l'encodage UTF-8
 * 
 * IMPORTANT : Ce filtre évite les problèmes d'accents et de caractères spéciaux
 * Il doit être le premier filtre à s'exécuter
 */
@WebFilter(urlPatterns = {"/*"})
public class EncodingFilter implements Filter {
    
    private static final String ENCODING = "UTF-8";
    
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        System.out.println("✅ EncodingFilter initialisé (UTF-8)");
    }
    
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) 
            throws IOException, ServletException {
        
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        
        // Forcer l'encodage UTF-8 pour la requête
        if (httpRequest.getCharacterEncoding() == null) {
            httpRequest.setCharacterEncoding(ENCODING);
        }
        
        // Forcer l'encodage UTF-8 pour la réponse
        httpResponse.setCharacterEncoding(ENCODING);
        httpResponse.setContentType("text/html; charset=UTF-8");
        
        // Continuer la chaîne de filtres
        chain.doFilter(request, response);
    }
    
    @Override
    public void destroy() {
        System.out.println("❌ EncodingFilter détruit");
    }
}