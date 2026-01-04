package com.voyageconnect.servlet;

import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.voyageconnect.dao.DestinationDAO;
import com.voyageconnect.model.Destination;
import com.voyageconnect.model.Flight;
import com.voyageconnect.model.Hotel;
import com.voyageconnect.model.Offer;
import com.voyageconnect.service.OfferService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet pour gérer les hôtels
 * Version améliorée utilisant OfferService unifié
 */
@WebServlet("/hotels")
public class HotelServlet extends HttpServlet {
    
    private OfferService offerService;
    private DestinationDAO destinationDAO;
    
    @Override
    public void init() throws ServletException {
        this.offerService = new OfferService();
        this.destinationDAO = new DestinationDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        try {
            String idParam = req.getParameter("id");
            String action = req.getParameter("action");
 
            handleListHotels(req, resp);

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
            req.setAttribute("hotels", offerService.findHotelsWithReviews());
            if (idParam != null && !idParam.isEmpty()) {
                handleUpdateHotel(req, resp, Long.parseLong(idParam));
            } else {
                handleCreateHotel(req, resp);
            }

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("errorMessage", "Erreur lors de l'enregistrement de l'hôtel");
            req.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(req, resp);
        }
    }

    // ========================================
    // MÉTHODES PRIVÉES POUR GÉRER LES ACTIONS
    // ========================================

    /**
     * Affiche la liste de tous les hôtels
     */
    private void handleListHotels(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        // Récupérer toutes les offres actives et filtrer uniquement les hôtels
        List<Offer> allOffers = offerService.findAllActiveOffers();
        List<Hotel> hotels = allOffers.stream()
            .filter(offer -> offer instanceof Hotel)
            .map(offer -> (Hotel) offer)
            .collect(Collectors.toList());

        req.setAttribute("hotels", hotels);
        req.getRequestDispatcher("/WEB-INF/views/hotels.jsp").forward(req, resp);
    }

    /**
     * Affiche le formulaire d'édition d'un hôtel
     */
   
   
    /**
     * Active/Désactive un hôtel
     */
 
    /**
     * Affiche les détails d'un hôtel
     */
    private void handleViewHotel(HttpServletRequest req, HttpServletResponse resp, Hotel hotel) 
            throws ServletException, IOException {
        req.setAttribute("hotel", hotel);
        req.getRequestDispatcher("/WEB-INF/views/Hotel/detail.jsp").forward(req, resp);
    }

    /**
     * Crée un nouvel hôtel
     */
    private void handleCreateHotel(HttpServletRequest req, HttpServletResponse resp) 
            throws IOException {
        try {
            Hotel hotel = buildHotelFromRequest(req);
            
            // Validation
            if (!validateHotel(hotel, req)) {
                handleShowForm(req, resp, hotel);
                return;
            }

            // Créer l'hôtel via OfferService
            offerService.createOffer(hotel);
            
            req.getSession().setAttribute("successMessage", "Hôtel créé avec succès");
            resp.sendRedirect(req.getContextPath() + "/hotels");
            
        } catch (Exception e) {
            e.printStackTrace();
            req.getSession().setAttribute("errorMessage", "Erreur lors de la création de l'hôtel");
            resp.sendRedirect(req.getContextPath() + "/hotels");
        }
    }

    /**
     * Met à jour un hôtel existant
     */
    private void handleUpdateHotel(HttpServletRequest req, HttpServletResponse resp, Long id) 
            throws IOException {
        try {
            // Récupérer l'hôtel existant
            Optional<Offer> existingOpt = offerService.findOfferById(id);
            if (!existingOpt.isPresent() || !(existingOpt.get() instanceof Hotel)) {
                resp.sendRedirect(req.getContextPath() + "/hotels");
                return;
            }

            Hotel hotel = (Hotel) existingOpt.get();
            
            // Mettre à jour les champs depuis la requête
            updateHotelFromRequest(hotel, req);
            
            // Validation
            if (!validateHotel(hotel, req)) {
                handleShowForm(req, resp, hotel);
                return;
            }

            // Mettre à jour via OfferService
            offerService.updateOffer(hotel);
            
            req.getSession().setAttribute("successMessage", "Hôtel mis à jour avec succès");
            resp.sendRedirect(req.getContextPath() + "/hotels");
            
        } catch (Exception e) {
            e.printStackTrace();
            req.getSession().setAttribute("errorMessage", "Erreur lors de la mise à jour de l'hôtel");
            resp.sendRedirect(req.getContextPath() + "/hotels");
        }
    }

    /**
     * Construit un objet Hotel à partir de la requête
     */
    private Hotel buildHotelFromRequest(HttpServletRequest req) {
        Hotel hotel = new Hotel();
        
        // Champs de base (hérités de Offer)
        hotel.setTitle(req.getParameter("title"));
        hotel.setDescription(req.getParameter("description"));
        hotel.setBasePrice(parseDouble(req.getParameter("basePrice"), 0.0));
        hotel.setActive(req.getParameter("active") != null);
        
        // Destination
        Long destinationId = parseLong(req.getParameter("destinationId"));
        if (destinationId != null) {
            Optional<Destination> destination = destinationDAO.FindById(destinationId);
            if (destination.isPresent()) {
                hotel.setDestination(destination.get());
            }
        }
        
        // Champs spécifiques à l'hôtel
        hotel.setHotelName(req.getParameter("hotelName"));
        hotel.setAddress(req.getParameter("address"));
        hotel.setStars(parseInt(req.getParameter("stars"), 3));
        hotel.setAmenities(req.getParameter("amenities"));
        
        return hotel;
    }

    /**
     * Met à jour un Hotel existant depuis la requête
     */
    private void updateHotelFromRequest(Hotel hotel, HttpServletRequest req) {
        // Champs de base
        String title = req.getParameter("title");
        if (title != null) hotel.setTitle(title);
        
        String description = req.getParameter("description");
        if (description != null) hotel.setDescription(description);
        
        String basePriceStr = req.getParameter("basePrice");
        if (basePriceStr != null) {
            hotel.setBasePrice(parseDouble(basePriceStr, hotel.getBasePrice()));
        }
        
        hotel.setActive(req.getParameter("active") != null);
        
        // Destination
        String destinationIdStr = req.getParameter("destinationId");
        if (destinationIdStr != null) {
            Long destinationId = parseLong(destinationIdStr);
            if (destinationId != null) {
                Optional<Destination> destination = destinationDAO.FindById(destinationId);
                if (destination.isPresent()) {
                    hotel.setDestination(destination.get());
                }
            }
        }
        
        // Champs spécifiques
        String hotelName = req.getParameter("hotelName");
        if (hotelName != null) hotel.setHotelName(hotelName);
        
        String address = req.getParameter("address");
        if (address != null) hotel.setAddress(address);
        
        String starsStr = req.getParameter("stars");
        if (starsStr != null) {
            hotel.setStars(parseInt(starsStr, hotel.getStars()));
        }
        
        String amenities = req.getParameter("amenities");
        if (amenities != null) hotel.setAmenities(amenities);
    }

    /**
     * Valide un hôtel
     */
    private boolean validateHotel(Hotel hotel, HttpServletRequest req) {
        boolean valid = true;
        
        if (hotel.getTitle() == null || hotel.getTitle().trim().isEmpty()) {
            req.setAttribute("errorTitle", "Le titre est obligatoire");
            valid = false;
        }
        
        if (hotel.getBasePrice() <= 0) {
            req.setAttribute("errorPrice", "Le prix doit être supérieur à 0");
            valid = false;
        }
        
        if (hotel.getDestination() == null) {
            req.setAttribute("errorDestination", "La destination est obligatoire");
            valid = false;
        }
        
        if (hotel.getHotelName() == null || hotel.getHotelName().trim().isEmpty()) {
            req.setAttribute("errorHotelName", "Le nom de l'hôtel est obligatoire");
            valid = false;
        }
        
        if (hotel.getStars() < 1 || hotel.getStars() > 5) {
            req.setAttribute("errorStars", "Le nombre d'étoiles doit être entre 1 et 5");
            valid = false;
        }
        
        return valid;
    }

    /**
     * Affiche le formulaire avec les erreurs
     */
    private void handleShowForm(HttpServletRequest req, HttpServletResponse resp, Hotel hotel) 
            throws ServletException, IOException {
        List<Destination> destinations = destinationDAO.findAll();
        
        req.setAttribute("hotel", hotel);
        req.setAttribute("destinations", destinations);
        req.getRequestDispatcher("/WEB-INF/views/Hotel/form.jsp").forward(req, resp);
    }

    // ========================================
    // MÉTHODES UTILITAIRES
    // ========================================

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

    private int parseInt(String value, int defaultValue) {
        try {
            if (value != null && !value.isEmpty()) {
                return Integer.parseInt(value);
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
        return defaultValue;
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