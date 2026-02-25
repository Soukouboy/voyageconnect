package com.voyageconnect.servlet;

import com.voyageconnect.dao.OfferDAO;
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
import java.util.Date;
import java.util.Optional;

@WebServlet("/booking")
public class BookingServlet extends HttpServlet {

    private ReservationService reservationService;
    private OfferService offerService;
    private OfferDAO dao;

    @Override
    public void init() throws ServletException {
        reservationService = new ReservationService();
        offerService = new OfferService();
        dao= new OfferDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        // Vérifier si user connecté
        if (session == null || session.getAttribute("user") == null) {
            session = request.getSession();
            session.setAttribute("redirectAfterLogin", request.getRequestURI() + "?" + request.getQueryString());
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        try {
            // Récupérer offerId
            String offerIdStr = request.getParameter("offerId");
            User user =(User) session.getAttribute("user");

            if (offerIdStr == null || offerIdStr.isEmpty()) {
                session.setAttribute("errorMessage", "ID d'offre manquant");
                request.getRequestDispatcher("error.jsp").forward(request, response);
                return;
            }

            Long offerId = Long.parseLong(offerIdStr);
            Optional<Offer> offerOpt = dao.findByIdWithRelations(offerId);
            session.setAttribute("offer", offerOpt);

            if (!offerOpt.isPresent()) {
                session.setAttribute("errorMessage", "Offre introuvable");
                request.getRequestDispatcher("error.jsp").forward(request, response);
                return;
            }

            // Envoyer l’offre au JSP
            request.setAttribute("offer", offerOpt.get());
            
            Reservation reservation = reservationService.createReservation(user.getId(), offerId, new  Date(), null, 1);
            
            session.setAttribute("reservation", reservation);
        
            request.getRequestDispatcher("/WEB-INF/views/booking.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            String id= request.getParameter("offerId");
			session.setAttribute("errorMessage", e.getMessage() );
            request.getRequestDispatcher("error.jsp").forward(request, response);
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
            // Récupération paramètres
            String offerIdStr = request.getParameter("offerId");
            String numberOfPersonsStr = request.getParameter("numberOfPersons");

            if (offerIdStr == null || numberOfPersonsStr == null ||
                offerIdStr.isEmpty() || numberOfPersonsStr.isEmpty()) {

                // Recharger l’offre pour éviter null dans JSP
                reloadOfferToRequest(request, session);
                session.setAttribute("errorMessage", "Tous les champs sont obligatoires");
                request.getRequestDispatcher("error.jsp").forward(request, response);
                return;
            }

            Long offerId = Long.parseLong(offerIdStr);
            int numberOfPersons = Integer.parseInt(numberOfPersonsStr);

            if (numberOfPersons < 1 || numberOfPersons > 10) {
                reloadOfferToRequest(request, session);
                session.setAttribute("errorMessage", "Le nombre de personnes doit être entre 1 et 10");
                request.getRequestDispatcher("error.jsp").forward(request, response);
                return;
            }

            Optional<Offer> offerOpt = offerService.findOfferById(offerId);
            if (!offerOpt.isPresent()) {
                session.setAttribute("errorMessage", "Offre introuvable");
               request.getRequestDispatcher("error.jsp").forward(request, response);
                return;
            }

            Offer offer = offerOpt.get();

            // Création réservation
            Reservation reservation = reservationService.createReservation(
                    user.getId(),
                    offer.getId(),
                    new Date(),
                    null,
                    numberOfPersons
            );

            session.setAttribute("successMessage", "Réservation créée avec succès !");
            response.sendRedirect(request.getContextPath() + "/booking-detail?reservationId=" + reservation.getId());

        } catch (Exception e) {
            e.printStackTrace();
            reloadOfferToRequest(request, session);
            session.setAttribute("errorMessage", "Erreur lors de la création de la réservation");
            request.getRequestDispatcher("/WEB-INF/views/booking.jsp").forward(request, response);
        }
    }

    /**
     * Recharge l'offre dans request si on est en POST et qu'on fait un forward
     */
    private void reloadOfferToRequest(HttpServletRequest request, HttpSession session) {
        try {
            String offerIdStr = request.getParameter("offerId");
            if (offerIdStr != null && !offerIdStr.isEmpty()) {
                Long offerId = Long.parseLong(offerIdStr);
                Optional<Offer> offerOpt = offerService.findOfferById(offerId);
                offerOpt.ifPresent(offer -> request.setAttribute("offer", offer));
            }
        } catch (Exception ignored) {}
    }

    /**
     * Recharge l'offre dans request lors des erreurs validation POST
     */
 
}
