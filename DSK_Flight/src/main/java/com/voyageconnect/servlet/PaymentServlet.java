package com.voyageconnect.servlet;

import com.voyageconnect.enums.PaymentMethod;
import com.voyageconnect.model.Payment;
import com.voyageconnect.model.Reservation;
import com.voyageconnect.model.User;
import com.voyageconnect.service.PaymentService;
import com.voyageconnect.service.ReservationService;
import com.voyageconnect.dao.DestinationDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.Optional;

/**
 * Servlet pour gérer les paiements
 */
@WebServlet("/payment")
public class PaymentServlet extends HttpServlet {
    
    private PaymentService paymentService;
    private ReservationService reservationService;
    
    @Override
    public void init() throws ServletException {
        paymentService = new PaymentService();
        reservationService = new ReservationService();
    }
    
    /**
     * GET : Affiche le formulaire de paiement
     * URL : /payment?reservationId=123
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
            // Récupérer l'ID de la réservation
            String reservationIdStr = request.getParameter("reservationId");
            
            if (reservationIdStr == null || reservationIdStr.isEmpty()) {
                response.sendRedirect(request.getContextPath() + "/dashboard");
                return;
            }
            
            Long reservationId = Long.parseLong(reservationIdStr);
            
            // Récupérer la réservation
            Optional<Reservation> reservationOpt = reservationService.findById(reservationId);
            
            if (!reservationOpt.isPresent()) {
                request.setAttribute("errorMessage", "Réservation non trouvée");
                request.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(request, response);
                return;
            }
            
            Reservation reservation = reservationOpt.get();
            
            // Vérifier que la réservation appartient à l'utilisateur
            if (!reservation.getUser().getId().equals(user.getId())) {
                request.setAttribute("errorMessage", "Accès non autorisé");
                request.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(request, response);
                return;
            }
            
            // Vérifier que la réservation n'est pas déjà payée
            if (reservation.isPaid()) {
                request.setAttribute("errorMessage", "Cette réservation est déjà payée");
                response.sendRedirect(request.getContextPath() + "/dashboard");
                return;
            }
            
            // Ajouter la réservation aux attributs
            request.setAttribute("reservation", reservation);
            
            // Afficher le formulaire de paiement
            request.getRequestDispatcher("/WEB-INF/views/payment.jsp").forward(request, response);
            
        } catch (NumberFormatException e) {
            request.setAttribute("errorMessage", "ID de réservation invalide");
            request.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(request, response);
            
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Erreur lors du chargement du formulaire");
            request.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(request, response);
        }
    }
    
    /**
     * POST : Traite le paiement
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Vérifier que l'utilisateur est connecté
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        User user = (User) session.getAttribute("user");
        
        try {
            // Récupérer les paramètres du formulaire
            String reservationIdStr = request.getParameter("reservationId");
            String paymentMethodStr = request.getParameter("paymentMethod");
            String cardNumber = request.getParameter("cardNumber");
            String cardName = request.getParameter("cardName");
            String cardExpiry = request.getParameter("cardExpiry");
            String cardCvv = request.getParameter("cardCvv");
            
            // Valider les paramètres
            if (reservationIdStr == null || paymentMethodStr == null) {
                request.setAttribute("errorMessage", "Méthode de paiement requise");
                doGet(request, response);
                return;
            }
            
            Long reservationId = Long.parseLong(reservationIdStr);
            PaymentMethod paymentMethod = PaymentMethod.valueOf(paymentMethodStr);
            
            // Si paiement par carte, valider les informations
            if (paymentMethod == PaymentMethod.CREDIT_CARD) {
                if (cardNumber == null || cardNumber.isEmpty() ||
                    cardName == null || cardName.isEmpty() ||
                    cardExpiry == null || cardExpiry.isEmpty() ||
                    cardCvv == null || cardCvv.isEmpty()) {
                    
                    request.setAttribute("errorMessage", "Toutes les informations de carte sont requises");
                    doGet(request, response);
                    return;
                }
                
                // Valider le format du numéro de carte (simple validation)
                cardNumber = cardNumber.replaceAll("\\s+", "");
                if (cardNumber.length() < 13 || cardNumber.length() > 19) {
                    request.setAttribute("errorMessage", "Numéro de carte invalide");
                    doGet(request, response);
                    return;
                }
            }
            
            // Traiter le paiement
            Payment payment = paymentService.processPayment(
                reservationId,
                user.getId(),
                paymentMethod,
                cardNumber
            );
            
            // Supprimer la réservation en attente de la session
            session.removeAttribute("pendingReservation");
            
            // Message de succès
            session.setAttribute("successMessage", 
                "Paiement réussi ! Votre réservation est confirmée.");
            
            // Rediriger vers la page de confirmation
            response.sendRedirect(request.getContextPath() + "/payment/success?paymentId=" + payment.getId());
            
        } catch (NumberFormatException e) {
            request.setAttribute("errorMessage", "Données invalides");
            doGet(request, response);
            
        } catch (IllegalArgumentException e) {
            request.setAttribute("errorMessage", e.getMessage());
            doGet(request, response);
            
        } catch (RuntimeException e) {
            // Le paiement a échoué
            request.setAttribute("errorMessage", e.getMessage());
            doGet(request, response);
            
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Erreur lors du traitement du paiement");
            doGet(request, response);
        }
    }
}