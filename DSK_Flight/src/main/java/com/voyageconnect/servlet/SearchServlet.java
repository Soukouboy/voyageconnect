package com.voyageconnect.servlet;


import com.voyageconnect.model.Offer;
 
import com.voyageconnect.service.OfferService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
 
/**
 * Servlet pour la recherche d'offres
 */
@WebServlet("/search")
public class SearchServlet extends HttpServlet {
    
    private OfferService offerService;
   
    
    @Override
    public void init() throws ServletException {
        super.init();
        this.offerService = new OfferService();
        
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Récupérer les paramètres de recherche
        String destination = request.getParameter("destination");
        String startDateStr = request.getParameter("departure");
        String endDateStr = request.getParameter("retourdate");
        String travelersStr = request.getParameter("voyageurs");
        String type = request.getParameter("type"); // une seule valeur
  
 
        	try {
                // Appel du service de recherche
                List<Offer> results = offerService.searchOffersByDestinationAndOfferType(destination);
                request.setAttribute("offers", results);
                
                request.setAttribute("searchDestination", destination);
                request.setAttribute("searchStartDate", startDateStr);
                request.setAttribute("searchEndDate", endDateStr);
                request.setAttribute("searchTravelers", travelersStr);
              //  request.setAttribute("resultCount", searchResults.size());
                //request.setAttribute("offers", searchResults);
                
                // Rediriger vers la page de résultats
                request.getRequestDispatcher("/WEB-INF/views/search.jsp").forward(request, response);

                
            } catch (IllegalArgumentException e) {
                // Gestion des erreurs de validation
                request.setAttribute("errorMessage", e.getMessage());
            } catch (Exception e) {
                // Gestion des erreurs techniques
                e.printStackTrace();
                request.setAttribute("errorMessage", "Erreur lors de la recherche");
            }
          
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doGet(request, response);
    }
}