package com.voyageconnect.servlet;

import com.voyageconnect.model.Offer;
import com.voyageconnect.model.Reservation;
import com.voyageconnect.model.User;
import com.voyageconnect.service.OfferService;
import com.voyageconnect.service.ReservationService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Optional;

@WebServlet("/booking")
public class BookingServlet extends HttpServlet {
    
    private ReservationService reservationService;
    private OfferService offerService;
    
    @Override
    public void init() throws ServletException {
        reservationService = new ReservationService();
        offerService = new OfferService();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            session = request.getSession();
            session.setAttribute("redirectAfterLogin", request.getRequestURI() + "?" + request.getQueryString());
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        try {
            String offerIdStr = request.getParameter("id"); // Changé de "offerId" à "id" pour correspondre aux liens JSP
            
            if (offerIdStr == null || offerIdStr.isEmpty()) {
                session.setAttribute("errorMessage", "ID d'offre manquant");
                response.sendRedirect(request.getContextPath() + "/destinations");
                return;
            }
            
            Long offerId = Long.parseLong(offerIdStr);
            Optional<Offer> offerOpt = offerService.findOfferById(offerId);
            
            if (!offerOpt.isPresent()) {
                session.setAttribute("errorMessage", "Offre introuvable");
                response.sendRedirect(request.getContextPath() + "/booking");
                return;
            }
            
            request.setAttribute("offer", offerOpt.get());
            request.getRequestDispatcher("/WEB-INF/views/booking.jsp").forward(request, response);
            
        } catch (Exception e) {
            e.printStackTrace();
            session.setAttribute("errorMessage", "Erreur lors du chargement de la réservation");
            response.sendRedirect(request.getContextPath() + "/destinations");
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        User user = (User) session.getAttribute("user");
        
        try {
            String offerIdStr = request.getParameter("id");
            String numberOfPersonsStr = request.getParameter("numberOfPersons");
            
            if (offerIdStr == null || numberOfPersonsStr == null) {
                session.setAttribute("errorMessage", "Tous les champs sont obligatoires");
                doGet(request, response);
                return;
            }
            
            Long offerId = Long.parseLong(offerIdStr);
            int numberOfPersons = Integer.parseInt(numberOfPersonsStr);
            
            if (numberOfPersons < 1 || numberOfPersons > 10) {
                session.setAttribute("errorMessage", "Le nombre de personnes doit être entre 1 et 10");
                doGet(request, response);
                return;
            }
            
            // Création de la réservation sans dates (simplifié)
            Reservation reservation = reservationService.createReservation(
                user.getId(),
                offerId,
                new Date(), // Date actuelle comme date de début
                null,
                numberOfPersons
            );
            
            session.setAttribute("successMessage", "Réservation créée avec succès !");
            response.sendRedirect(request.getContextPath() + "/booking-detail?id=" + reservation.getId());
            
        } catch (Exception e) {
            e.printStackTrace();
            session.setAttribute("errorMessage", "Erreur lors de la création de la réservation");
            doGet(request, response);
        }
    }
}