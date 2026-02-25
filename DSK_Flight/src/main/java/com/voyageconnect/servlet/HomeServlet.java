package com.voyageconnect.servlet;

import com.voyageconnect.model.Destination;
import com.voyageconnect.model.Offer;
import com.voyageconnect.service.DestinationService;
import com.voyageconnect.service.OfferService;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

import com.voyageconnect.dao.DestinationDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet pour la page d'accueil
 */
@WebServlet({"/", "/home"})
public class HomeServlet extends HttpServlet {
    
    private OfferService offerService;
    private DestinationService destinationService;
    
    @Override
    public void init() throws ServletException {
        offerService = new OfferService();
        destinationService = new DestinationService();
    }
    
    /**
     * GET : Affiche la page d'accueil avec les offres populaires
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            // Récupérer les offres récentes (6 dernières)
            List<Offer> recentOffers = offerService.findRecentOffers(6);
            request.setAttribute("recentOffers", recentOffers);
            
            // Récupérer les offres populaires (6 plus réservées)
          //  List<Offer> popularOffers = offerService.findRecentOffers(5);
            //request.setAttribute("Offers", popularOffers);
            
            // Récupérer les offres avec les meilleures notes (6 meilleures)
      //      List<Offer> bestRatedOffers = offerService.findBestRatedOffers(6);
        //    request.setAttribute("bestRatedOffers", bestRatedOffers);
            
            // Récupérer les destinations populaires
            List<Destination> allDestinations = destinationService.findAll();
            
            List<Destination> popularDestinations = allDestinations.stream().limit(6).collect(Collectors.toList());
            request.setAttribute("destinations", popularDestinations);
            
         
            // Compter le nombre total d'offres actives
            long totalOffers = offerService.countActiveOffers();
            request.setAttribute("totalOffers", totalOffers);
            
            // Afficher la page d'accueil
            request.getRequestDispatcher("/WEB-INF/views/index.jsp").forward(request, response);
            
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Erreur lors du chargement de la page d'accueil");
            request.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(request, response);
        }
    }

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		// Rediriger les POST vers GET
        doGet(req, resp);
		 
	}
    
    
}