package com.voyageconnect.servlet;

import com.voyageconnect.model.Notification;
import com.voyageconnect.model.Reservation;
import com.voyageconnect.model.User;
import com.voyageconnect.service.NotificationService;
import com.voyageconnect.service.ReservationService;

import com.voyageconnect.dao.DestinationDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

/**
 * Servlet pour le tableau de bord client
 */
@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {
    
    private ReservationService reservationService;
    private NotificationService notificationService;
    
    @Override
    public void init() throws ServletException {
        reservationService = new ReservationService();
        notificationService = new NotificationService();
    }
    
    /**
     * GET : Affiche le tableau de bord
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Vérifier que l'utilisateur est connecté
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        User user = (User) session.getAttribute("user");
        
        try {
            // Récupérer toutes les réservations de l'utilisateur
            List<Reservation> allReservations = reservationService.findByUser(user.getId());
            int reservationsCount=allReservations.size();
            session.setAttribute("allReservations", allReservations);
            
            // Récupérer les réservations à venir
            List<Reservation> upcomingReservations = reservationService.findUpcomingByUser(user.getId());
            session.setAttribute("upcomingReservations", upcomingReservations);
            
            // Récupérer les notifications non lues
            List<Notification> unreadNotifications = notificationService.findUnreadByUser(user.getId());
            session.setAttribute("unreadNotifications", unreadNotifications);
            
            // Compter les notifications non lues
            long unreadCount = notificationService.countUnreadByUser(user.getId());
            session.setAttribute("unreadCount", unreadCount);
            
            // Statistiques
            session.setAttribute("totalReservations", allReservations.size());
            session.setAttribute("upcomingCount", upcomingReservations.size());
            
            // Afficher le dashboard
            request.getRequestDispatcher("/WEB-INF/views/dashboard.jsp").forward(request, response);
            
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Erreur lors du chargement du tableau de bord");
            request.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(request, response);
        }
    }
}