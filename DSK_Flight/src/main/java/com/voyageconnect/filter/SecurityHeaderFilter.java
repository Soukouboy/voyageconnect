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
 * Filtre pour ajouter des headers de sécurité HTTP
 * 
 * Ces headers protègent contre diverses attaques web :
 * - XSS (Cross-Site Scripting)
 * - Clickjacking
 * - MIME sniffing
 * - etc.
 */
@WebFilter(urlPatterns = {"/*"})
public class SecurityHeaderFilter implements Filter {
    
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        System.out.println("✅ SecurityHeadersFilter initialisé");
    }
    
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) 
            throws IOException, ServletException {
        
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        
        // Protection contre le clickjacking
        // Empêche le site d'être chargé dans une iframe
        httpResponse.setHeader("X-Frame-Options", "DENY");
        
        // Protection XSS
        // Active le filtre XSS du navigateur
        httpResponse.setHeader("X-XSS-Protection", "1; mode=block");
        
        // Empêche le MIME sniffing
        // Force le navigateur à respecter le Content-Type déclaré
        httpResponse.setHeader("X-Content-Type-Options", "nosniff");
        
        // Content Security Policy (CSP)
        // Définit les sources autorisées pour le contenu
        httpResponse.setHeader("Content-Security-Policy", 
            "default-src 'self'; " +
            "script-src 'self' 'unsafe-inline' https://cdn.jsdelivr.net https://cdnjs.cloudflare.com; " +
            "style-src 'self' 'unsafe-inline' https://cdn.jsdelivr.net https://cdnjs.cloudflare.com; " +
            "img-src 'self' data: https:; " +
            "font-src 'self' https://cdn.jsdelivr.net https://cdnjs.cloudflare.com;");
        
        // Referrer Policy
        // Contrôle les informations envoyées dans le header Referer
        httpResponse.setHeader("Referrer-Policy", "strict-origin-when-cross-origin");
        
        // Permissions Policy (anciennement Feature-Policy)
        // Contrôle les fonctionnalités du navigateur
        httpResponse.setHeader("Permissions-Policy", 
            "geolocation=(), microphone=(), camera=()");
        
        // Strict Transport Security (HTTPS uniquement)
        // Force HTTPS pendant 1 an
        // ATTENTION : À activer uniquement si tu as HTTPS configuré !
        // httpResponse.setHeader("Strict-Transport-Security", "max-age=31536000; includeSubDomains");
        
        // Continuer la chaîne de filtres
        chain.doFilter(request, response);
    }
    
    @Override
    public void destroy() {
        System.out.println("❌ SecurityHeadersFilter détruit");
    }
}