package com.voyageconnect.servlet;

import com.voyageconnect.model.Availability;
import com.voyageconnect.model.Offer;
import com.voyageconnect.model.Review;
import com.voyageconnect.service.OfferService;
import com.voyageconnect.service.ReviewService;

import com.voyageconnect.dao.DestinationDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

/**
 * Servlet pour afficher les détails d'une offre
 */
@WebServlet("/offer")
public class OfferDetailServlet extends HttpServlet {
    
    private OfferService offerService;
    private ReviewService reviewService;
    
    @Override
    public void init() throws ServletException {
        offerService = new OfferService();
        reviewService = new ReviewService();
    }
    
    /**
     * GET : Affiche les détails d'une offre
     * URL : /offer?id=123
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            // Récupérer l'ID de l'offre
            String offerIdStr = request.getParameter("id");
            
            if (offerIdStr == null || offerIdStr.isEmpty()) {
                response.sendRedirect(request.getContextPath() + "/search");
                return;
            }
            
            Long offerId = Long.parseLong(offerIdStr);
            
            // Récupérer l'offre
            Optional<Offer> offerOpt = offerService.findOfferById(offerId);
            
            if (!offerOpt.isPresent()) {
                request.setAttribute("errorMessage", "Offre non trouvée");
                request.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(request, response);
                return;
            }
            
            Offer offer = offerOpt.get();
            
            // Vérifier si l'offre est active
            if (!offer.isActive()) {
                request.setAttribute("errorMessage", "Cette offre n'est plus disponible");
                request.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(request, response);
                return;
            }
            
            // Récupérer les disponibilités
            List<Availability> availabilities = offerService.getAvailabilities(offerId);
            request.setAttribute("availabilities", availabilities);
            
            // Récupérer les avis
            List<Review> reviews = reviewService.findByOffer(offerId);
            request.setAttribute("reviews", reviews);
            
            // Statistiques des avis
            ReviewService.ReviewStatistics stats = reviewService.getReviewStatistics(offerId);
            request.setAttribute("reviewStats", stats);
            
            // Note moyenne
            double averageRating = reviewService.calculateAverageRating(offerId);
            request.setAttribute("averageRating", averageRating);
            
            // Nombre d'avis
            long reviewCount = reviewService.countByOffer(offerId);
            request.setAttribute("reviewCount", reviewCount);
            
            // Ajouter l'offre aux attributs
            request.setAttribute("offer", offer);
            
            // Afficher la page de détails
            request.getRequestDispatcher("/WEB-INF/views/offer-detail.jsp").forward(request, response);
            
        } catch (NumberFormatException e) {
            request.setAttribute("errorMessage", "ID d'offre invalide");
            request.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(request, response);
            
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Erreur lors du chargement de l'offre");
            request.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(request, response);
        }
    }
}