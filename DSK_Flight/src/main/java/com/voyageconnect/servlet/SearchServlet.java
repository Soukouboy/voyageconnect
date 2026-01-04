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
@WebServlet(name = "SearchServlet", urlPatterns = {"/search"})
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
            // Parser les dates
            Date startDate = null;
            Date endDate = null;
            Integer travelers = 1;
            
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            
            if (startDateStr != null && !startDateStr.trim().isEmpty()) {
                startDate = sdf.parse(startDateStr);
            }
            
            if (endDateStr != null && !endDateStr.trim().isEmpty()) {
                endDate = sdf.parse(endDateStr);
            }
            
            if (travelersStr != null && !travelersStr.trim().isEmpty()) {
                travelers = Integer.parseInt(travelersStr);
            }
            
            // Effectuer la recherche
           List<Offer> searchResults ;
            
          
            
             
            request.setAttribute("searchDestination", destination);
            request.setAttribute("searchStartDate", startDateStr);
            request.setAttribute("searchEndDate", endDateStr);
            request.setAttribute("searchTravelers", travelersStr);
          //  request.setAttribute("resultCount", searchResults.size());
            //request.setAttribute("offers", searchResults);
            
            switch(type) {
            case "vol":
             //   offerService = offerService.findFlightsByDestination(city);
                break;
            case "hotel":
               // offerService = offerService.findHotelsByDestination(city);
                break;
            case "circuit":
                //offerService = offerService.findCircuitsByDestination(city);
                break;
            default:
                //offerService = List.of();
        }
        
            

            // Rediriger vers la page de résultats
            request.getRequestDispatcher("/WEB-INF/views/search.jsp").forward(request, response);
            
        } catch (ParseException e) {
            System.err.println("❌ Erreur de parsing de date");
            e.printStackTrace();
            request.setAttribute("errorMessage", "Format de date invalide");
            request.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(request, response);
        } catch (Exception e) {
            System.err.println("❌ Erreur lors de la recherche");
            e.printStackTrace();
            request.setAttribute("errorMessage", "Une erreur est survenue lors de la recherche");
            request.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(request, response);
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doGet(request, response);
    }
}