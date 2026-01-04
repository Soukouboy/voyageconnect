package com.voyageconnect.servlet;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.voyageconnect.dao.DestinationDAO;
import com.voyageconnect.enums.FlightClass;
import com.voyageconnect.model.Destination;
import com.voyageconnect.model.Flight;
import com.voyageconnect.model.Offer;
import com.voyageconnect.service.OfferService;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet pour gérer les vols
 * Version améliorée utilisant OfferService unifié
 */
@WebServlet("/flights")
public class flightServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private OfferService offerService;
    private DestinationDAO destinationDAO;
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm");

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        this.offerService = new OfferService();
        this.destinationDAO = new DestinationDAO();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        try {
            String idParam = req.getParameter("id");
         //   String action = req.getParameter("action");

            req.setAttribute("flights", offerService.findHotelsWithReviews());
            // Liste de tous les vols
       
                handleListFlights(req, resp);
                return;
          

            
//
//            Optional<Offer> offerOpt = offerService.findOfferById(id);
//            if (!offerOpt.isPresent() || !(offerOpt.get() instanceof Flight)) {
//                resp.sendRedirect(req.getContextPath() + "/flights");
//                return;
//            }
//
//            Flight flight = (Flight) offerOpt.get();

           
        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("errorMessage", "Erreur lors du traitement de la requête");
            req.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        try {
            String idParam = req.getParameter("id");
            
            if (idParam != null && !idParam.isEmpty()) {
                handleUpdateFlight(req, resp, Long.parseLong(idParam));
            } else {
                handleCreateFlight(req, resp);
            }

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("errorMessage", "Erreur lors de l'enregistrement du vol");
            req.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(req, resp);
        }
    }

    // ========================================
    // MÉTHODES PRIVÉES POUR GÉRER LES ACTIONS
    // ========================================

    /**
     * Affiche la liste de tous les vols
     */
    private void handleListFlights(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        // Récupérer toutes les offres actives et filtrer uniquement les vols
        List<Offer> allOffers = offerService.findAllActiveOffers();
        List<Flight> flights = allOffers.stream()
            .filter(offer -> offer instanceof Flight)
            .map(offer -> (Flight) offer)
            .collect(Collectors.toList());

        req.setAttribute("flights", flights);
        req.getRequestDispatcher("/WEB-INF/views/vols.jsp").forward(req, resp);
    }

    /**
     * Affiche le formulaire d'édition d'un vol
     */
    private void handleEditFlight(HttpServletRequest req, HttpServletResponse resp, Flight flight) 
            throws ServletException, IOException {
        // Charger les données nécessaires pour le formulaire
        List<Destination> destinations = destinationDAO.findAll();
        
        req.setAttribute("flight", flight);
        req.setAttribute("destinations", destinations);
        req.setAttribute("flightClasses", FlightClass.values());
        req.getRequestDispatcher("/WEB-INF/views/Flight/form.jsp").forward(req, resp);
    }

    /**
     * Supprime un vol
     */
    private void handleDeleteFlight(HttpServletRequest req, HttpServletResponse resp, Long id) 
            throws IOException {
        boolean deleted = offerService.deleteOffer(id);
        
        if (deleted) {
            req.getSession().setAttribute("successMessage", "Vol supprimé avec succès");
        } else {
            req.getSession().setAttribute("errorMessage", "Erreur lors de la suppression du vol");
        }
        
        resp.sendRedirect(req.getContextPath() + "/flights");
    }

    /**
     * Active/Désactive un vol
     */
    private void handleToggleFlight(HttpServletRequest req, HttpServletResponse resp, 
                                    Long id, Flight flight) throws IOException {
        offerService.setOfferActive(id, !flight.isActive());
        
        String message = flight.isActive() ? "Vol désactivé" : "Vol activé";
        req.getSession().setAttribute("successMessage", message);
        
        resp.sendRedirect(req.getContextPath() + "/flights");
    }

    /**
     * Affiche les détails d'un vol
     */
    private void handleViewFlight(HttpServletRequest req, HttpServletResponse resp, Flight flight) 
            throws ServletException, IOException {
        req.setAttribute("flight", flight);
        req.getRequestDispatcher("/WEB-INF/views/Flight/detail.jsp").forward(req, resp);
    }

    /**
     * Crée un nouveau vol
     */
    private void handleCreateFlight(HttpServletRequest req, HttpServletResponse resp) 
            throws IOException {
        try {
            Flight flight = buildFlightFromRequest(req);
            
            // Validation
            if (!validateFlight(flight, req)) {
                handleShowForm(req, resp, flight);
                return;
            }

            // Créer le vol via OfferService
            offerService.createOffer(flight);
            
            req.getSession().setAttribute("successMessage", "Vol créé avec succès");
            resp.sendRedirect(req.getContextPath() + "/flights");
            
        } catch (Exception e) {
            e.printStackTrace();
            req.getSession().setAttribute("errorMessage", "Erreur lors de la création du vol");
            resp.sendRedirect(req.getContextPath() + "/flights");
        }
    }

    /**
     * Met à jour un vol existant
     */
    private void handleUpdateFlight(HttpServletRequest req, HttpServletResponse resp, Long id) 
            throws IOException {
        try {
            // Récupérer le vol existant
            Optional<Offer> existingOpt = offerService.findOfferById(id);
            if (!existingOpt.isPresent() || !(existingOpt.get() instanceof Flight)) {
                resp.sendRedirect(req.getContextPath() + "/flights");
                return;
            }

            Flight flight = (Flight) existingOpt.get();
            
            // Mettre à jour les champs depuis la requête
            updateFlightFromRequest(flight, req);
            
            // Validation
            if (!validateFlight(flight, req)) {
                handleShowForm(req, resp, flight);
                return;
            }

            // Mettre à jour via OfferService
            offerService.updateOffer(flight);
            
            req.getSession().setAttribute("successMessage", "Vol mis à jour avec succès");
            resp.sendRedirect(req.getContextPath() + "/flights");
            
        } catch (Exception e) {
            e.printStackTrace();
            req.getSession().setAttribute("errorMessage", "Erreur lors de la mise à jour du vol");
            resp.sendRedirect(req.getContextPath() + "/flights");
        }
    }

    /**
     * Construit un objet Flight à partir de la requête
     */
    private Flight buildFlightFromRequest(HttpServletRequest req) throws ParseException {
        Flight flight = new Flight();
        
        // Champs de base (hérités de Offer)
        flight.setTitle(req.getParameter("title"));
        flight.setDescription(req.getParameter("description"));
        flight.setBasePrice(parseDouble(req.getParameter("basePrice"), 0.0));
        flight.setActive(req.getParameter("active") != null);
        
        // Destination
        Long destinationId = parseLong(req.getParameter("destinationId"));
        if (destinationId != null) {
            Optional<Destination> destination = destinationDAO.FindById(destinationId);
            if (destination.isPresent()) {
                flight.setDestination(destination.get());
            }
        }
        
        // Champs spécifiques au vol
        flight.setAirline(req.getParameter("airline"));
        flight.setFlightNumber(req.getParameter("flightNumber"));
        flight.setDepartureAirport(req.getParameter("departureAirport"));
        flight.setArrivalAirport(req.getParameter("arrivalAirport"));
        
        // Dates
        String departureTime = req.getParameter("departureTime");
        if (departureTime != null && !departureTime.isEmpty()) {
            flight.setDepartureTime(DATE_FORMAT.parse(departureTime));
        }
        
        String arrivalTime = req.getParameter("arrivalTime");
        if (arrivalTime != null && !arrivalTime.isEmpty()) {
            flight.setArrivalTime(DATE_FORMAT.parse(arrivalTime));
        }
        
        // Classe de vol
        String flightClass = req.getParameter("flightClass");
        if (flightClass != null && !flightClass.isEmpty()) {
            try {
                flight.setFlightClass(FlightClass.valueOf(flightClass));
            } catch (IllegalArgumentException e) {
                flight.setFlightClass(FlightClass.ECONOMY);
            }
        }
        
        return flight;
    }

    /**
     * Met à jour un Flight existant depuis la requête
     */
    private void updateFlightFromRequest(Flight flight, HttpServletRequest req) throws ParseException {
        // Champs de base
        String title = req.getParameter("title");
        if (title != null) flight.setTitle(title);
        
        String description = req.getParameter("description");
        if (description != null) flight.setDescription(description);
        
        String basePriceStr = req.getParameter("basePrice");
        if (basePriceStr != null) {
            flight.setBasePrice(parseDouble(basePriceStr, flight.getBasePrice()));
        }
        
        flight.setActive(req.getParameter("active") != null);
        
        // Destination
        String destinationIdStr = req.getParameter("destinationId");
        if (destinationIdStr != null) {
            Long destinationId = parseLong(destinationIdStr);
            if (destinationId != null) {
                Optional<Destination> destination = destinationDAO.FindById(destinationId);
                if (destination.isPresent()) {
                    flight.setDestination(destination.get());
                }
            }
        }
        
        // Champs spécifiques
        String airline = req.getParameter("airline");
        if (airline != null) flight.setAirline(airline);
        
        String flightNumber = req.getParameter("flightNumber");
        if (flightNumber != null) flight.setFlightNumber(flightNumber);
        
        String departureAirport = req.getParameter("departureAirport");
        if (departureAirport != null) flight.setDepartureAirport(departureAirport);
        
        String arrivalAirport = req.getParameter("arrivalAirport");
        if (arrivalAirport != null) flight.setArrivalAirport(arrivalAirport);
        
        // Dates
        String departureTime = req.getParameter("departureTime");
        if (departureTime != null && !departureTime.isEmpty()) {
            flight.setDepartureTime(DATE_FORMAT.parse(departureTime));
        }
        
        String arrivalTime = req.getParameter("arrivalTime");
        if (arrivalTime != null && !arrivalTime.isEmpty()) {
            flight.setArrivalTime(DATE_FORMAT.parse(arrivalTime));
        }
        
        // Classe
        String flightClass = req.getParameter("flightClass");
        if (flightClass != null && !flightClass.isEmpty()) {
            try {
                flight.setFlightClass(FlightClass.valueOf(flightClass));
            } catch (IllegalArgumentException ignored) {}
        }
    }

    /**
     * Valide un vol
     */
    private boolean validateFlight(Flight flight, HttpServletRequest req) {
        boolean valid = true;
        
        if (flight.getTitle() == null || flight.getTitle().trim().isEmpty()) {
            req.setAttribute("errorTitle", "Le titre est obligatoire");
            valid = false;
        }
        
        if (flight.getBasePrice() <= 0) {
            req.setAttribute("errorPrice", "Le prix doit être supérieur à 0");
            valid = false;
        }
        
        if (flight.getDestination() == null) {
            req.setAttribute("errorDestination", "La destination est obligatoire");
            valid = false;
        }
        
        if (flight.getAirline() == null || flight.getAirline().trim().isEmpty()) {
            req.setAttribute("errorAirline", "La compagnie aérienne est obligatoire");
            valid = false;
        }
        
        if (flight.getFlightNumber() == null || flight.getFlightNumber().trim().isEmpty()) {
            req.setAttribute("errorFlightNumber", "Le numéro de vol est obligatoire");
            valid = false;
        }
        
        return valid;
    }

    /**
     * Affiche le formulaire avec les erreurs
     */
    private void handleShowForm(HttpServletRequest req, HttpServletResponse resp, Flight flight) 
            throws ServletException, IOException {
        List<Destination> destinations = destinationDAO.findAll();
        
        req.setAttribute("flight", flight);
        req.setAttribute("destinations", destinations);
        req.setAttribute("flightClasses", FlightClass.values());
        req.getRequestDispatcher("/WEB-INF/views/Flight/form.jsp").forward(req, resp);
    }

    // ========================================
    // MÉTHODES UTILITAIRES
    // ========================================

    private Long parseId(String idParam) {
        return parseLong(idParam);
    }

    private Long parseLong(String value) {
        try {
            if (value != null && !value.isEmpty()) {
                return Long.parseLong(value);
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
        return null;
    }

    private double parseDouble(String value, double defaultValue) {
        try {
            if (value != null && !value.isEmpty()) {
                return Double.parseDouble(value);
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
        return defaultValue;
    }
}