package com.voyageconnect.servlet;

import com.voyageconnect.enums.FlightClass;
import com.voyageconnect.model.*;
import com.voyageconnect.service.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@WebServlet("/gerer")
public class GererOffresServlet extends HttpServlet {
    
    private OfferService offerService;
     
      private DestinationService destinationService;

      @Override
      public void init() throws ServletException {
          // ✅ Initialisation simple dans init()
          this.offerService = new OfferService();
           
          this.destinationService = new DestinationService();
      }

      
    // GET : Affiche la liste
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        
        List<Offer> offers = offerService.findAllActiveOffers();
        List<Destination> destinations = destinationService.findAll();
        
        req.setAttribute("offers", offers);
        req.setAttribute("destinations", destinations);
        req.setAttribute("totalOffers", offers.size());
        
        req.getRequestDispatcher("/WEB-INF/views/create-offer.jsp").forward(req, resp);
    }

    // POST : Crée une offre
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        
        try {
            // === Récupération des données ===
            String type = req.getParameter("type"); // "VOL", "HOTEL" ou "CIRCUIT"
            
            if (type == null || type.trim().isEmpty()) {
                req.getSession().setAttribute("errorMessage", "❌ Erreur : Vous devez sélectionner un type d'offre !");
                resp.sendRedirect(req.getContextPath() + "/gerer");
                return; // IMPORTANT : arrêter l'exécution ici
            }
            
            String title = req.getParameter("title");
            String description = req.getParameter("description");
            Double price = new Double(req.getParameter("basePrice"));
            
            Long destId = Long.parseLong(req.getParameter("destinationId"));
            Optional<Destination> destination = destinationService.findById(destId);
            
            Destination dest=new Destination();
            if(destination!= null) {
            	dest=destination.get();
            }
            // === Création de l'offre spécifique ===
            Offer offer;
            
            switch (type) {
                case "VOL":
                	FlightClass classe= FlightClass.valueOf(req.getParameter("flightClass"));
                    Flight vol = new Flight();
                    vol.setTitle(title);
                    vol.setDescription(description);
                    vol.setBasePrice(price);
                    vol.setDestination(dest);
                    vol.setActive(req.getParameter("active") != null);
                    vol.setAirline(req.getParameter("airline"));
                    vol.setFlightNumber(req.getParameter("flightNumber"));
                    vol.setDepartureAirport(req.getParameter("departureAirport"));
                    vol.setArrivalAirport(req.getParameter("arrivalAirport"));
                    vol.setFlightClass(classe);
                    offer = offerService.createOffer(vol);
                    break;
                    
                case "HOTEL":
                    Hotel hotel = new Hotel();
                    hotel.setTitle(title);
                    hotel.setDescription(description);
                    hotel.setBasePrice(price);
                    hotel.setDestination(dest);
                    hotel.setActive(req.getParameter("active") != null);
                    hotel.setHotelName(req.getParameter("hotelName"));
                    hotel.setStars(Integer.parseInt(req.getParameter("stars")));
                    hotel.setAddress(req.getParameter("address"));
                    hotel.setAmenities(req.getParameter("amenities"));
                    offer = offerService.createOffer(hotel);
                    break;
                    
                case "CIRCUIT":
                    Circuit circuit = new Circuit();
                    circuit.setTitle(title);
                    circuit.setDescription(description);
                    circuit.setBasePrice(price);
                    circuit.setDestination(dest);
                    circuit.setActive(req.getParameter("active") != null);
                    circuit.setDurationDays(Integer.parseInt(req.getParameter("durationDays")));
                    circuit.setDifficulty(req.getParameter("difficulty"));
                    offer = offerService.createOffer(circuit);
                    break;
                    
                default:
                    throw new IllegalArgumentException("Type d'offre invalide");
            }
            
            // Message de succès
            req.getSession().setAttribute("message", "Offre créée avec succès !");
            req.getSession().setAttribute("message", "success");
            
        } catch (Exception e) {
            e.printStackTrace();
            req.getSession().setAttribute("errorMessage", "Erreur : " + e.getMessage());
            req.setAttribute("errorMessage",e.getMessage());
        }
        
        resp.sendRedirect(req.getContextPath() + "/gerer");
    }
}