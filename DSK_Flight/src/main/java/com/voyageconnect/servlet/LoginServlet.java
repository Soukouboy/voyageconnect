package com.voyageconnect.servlet;

import com.voyageconnect.model.Role;
import com.voyageconnect.model.User;
import com.voyageconnect.service.AuthService;
import com.voyageconnect.service.AuthService;
import com.voyageconnect.service.ReservationService;
import com.voyageconnect.service.OfferService;
import com.voyageconnect.dao.DestinationDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * Servlet de connexion améliorée avec redirection intelligente
 * Redirige vers admin.jsp pour les administrateurs, vers /home pour les utilisateurs
 */
@WebServlet(name = "LoginServlet", urlPatterns = {"/login","/admin"})
public class LoginServlet extends HttpServlet {
    
    // Services nécessaires
    private AuthService authService;

    private ReservationService reservationService;
    private OfferService offerService;
    private DestinationDAO destinationDAO;
    
    @Override
    public void init() throws ServletException {
        // Initialiser tous les services
        authService = new AuthService();
        reservationService = new ReservationService();
        offerService = new OfferService();
        destinationDAO = new DestinationDAO();
    }
    
    /**
     * GET : Vérifie si l'utilisateur est déjà connecté et redirige vers la bonne page
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        
        if (session != null && session.getAttribute("user") != null) {
            User user = (User) session.getAttribute("user");
            // Rediriger vers la page appropriée
            redirectToDashboard(request, response, user);
        } else {
            // Afficher la page de connexion
            request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
        }
    }
    
    /**
     * POST : Traite la connexion et redirige vers la bonne page selon le rôle
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Récupérer les paramètres du formulaire
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String rememberMe = request.getParameter("remember"); // Checkbox "Se souvenir de moi"
        
        try {
            // Tenter la connexion
            User user = authService.login(email, password);
            
            if (user != null) {
                // Connexion réussie : créer la session
                HttpSession session = request.getSession(true);
                initializeUserSession(session, user, rememberMe);
                
                // Rediriger vers la page appropriée selon le rôle
                redirectToDashboard(request, response, user);
                
            } else {
                // Identifiants incorrects
                handleLoginError(request, response, email, "Email ou mot de passe incorrect");
            }
            
        } catch (IllegalStateException e) {
            // Compte désactivé ou bloqué
            handleLoginError(request, response, email, e.getMessage());
            
        } catch (Exception e) {
            // Erreur technique inattendue
            e.printStackTrace();
            handleLoginError(request, response, email, "Une erreur s'est produite. Veuillez réessayer.");
        }
    }
    
    /**
     * Initialise la session utilisateur avec tous les attributs nécessaires
     */
    private void initializeUserSession(HttpSession session, User user, String rememberMe) {
        // Attributs de base
        session.setAttribute("user", user);
        session.setAttribute("userId", user.getId());
        session.setAttribute("userEmail", user.getEmail());
        session.setAttribute("userName", user.getFullName());
        session.setAttribute("userRole", user.getRoles());
        
         
        // Vérifier si c'est un administrateur
        boolean isAdmin = authService.isAdmin(user);
        session.setAttribute("isAdmin", isAdmin);
        
        // Gestion de la session (durée)
        if ("on".equals(rememberMe)) {
            session.setMaxInactiveInterval(30 * 24 * 60 * 60); // 30 jours
        } else {
            session.setMaxInactiveInterval(30 * 60); // 30 minutes
        }
        
        // Charger les données spécifiques admin si nécessaire
        if (isAdmin) {
            loadAdminData(session);
        }
    }
    
    /**
     * Charge les données nécessaires pour la page admin.jsp
     */
    private void loadAdminData(HttpSession session) {
        try {
        	
        	session.setAttribute("users", authService.findAllUser());
            // Créer un objet stats pour regrouper les comptes
            Map<String, Object> stats = new HashMap<>();
          //  stats.put("totalUsers", authService.));
        //    stats.put("totalBookings", reservationService.countThisWeek());
            stats.put("totalDestinations", destinationDAO.count());
            stats.put("pendingReviews", 0L); // À implémenter dans un ReviewService
            
            // Stocker toutes les données en session
            session.setAttribute("stats", stats);
        //    session.setAttribute("users", userService.findAll());
            session.setAttribute("reservations", reservationService.findAllReservationWithAssociation() );
            session.setAttribute("offers", offerService.findAllActiveOffers());
            session.setAttribute("destinations", destinationDAO.findAll());
            
        } catch (Exception e) {
            e.printStackTrace();
            // En cas d'erreur, stocker des listes vides
            session.setAttribute("stats", new HashMap<String, Object>());
            session.setAttribute("users", new ArrayList<>());
            session.setAttribute("reservations", new ArrayList<>());
            session.setAttribute("offers", new ArrayList<>());
            session.setAttribute("destinations", new ArrayList<>());
        }
    }
    
    /**
     * Redirige l'utilisateur vers la bonne page après connexion
     * - Admin : forward vers /WEB-INF/admin/admin.jsp (ne peut pas être accédé directement)
     * - User : redirect vers /home
     */
    private void redirectToDashboard(HttpServletRequest request, HttpServletResponse response, User user) 
            throws ServletException, IOException {
       
        if (authService.isAdmin(user)) {
            // Pour les administrateurs, on fait un FORWARD vers admin.jsp
            // Les fichiers dans WEB-INF ne sont pas accessibles par URL directe
            request.getRequestDispatcher("/WEB-INF/views/admin.jsp").forward(request, response);
            return;
        } else {
            // Pour les utilisateurs normaux, on fait un REDIRECT vers /home
           // response.sendRedirect(request.getContextPath() + "/home");
        	 request.setAttribute("errorMessage", "role "+authService.isClient(user));
        	  response.sendRedirect(request.getContextPath() + "/home");
        	  return;
        }
    }
    
    /**
     * Gère les erreurs de connexion en re-affichant le formulaire avec un message
     */
    private void handleLoginError(HttpServletRequest request, HttpServletResponse response, 
                                  String email, String errorMessage) 
            throws ServletException, IOException {
        
        request.setAttribute("errorMessage", errorMessage);
        request.setAttribute("email", email);
        request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
    }
}