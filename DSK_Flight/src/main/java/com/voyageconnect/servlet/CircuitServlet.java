package com.voyageconnect.servlet;

import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.voyageconnect.dao.DestinationDAO;
import com.voyageconnect.model.Circuit;
import com.voyageconnect.model.CircuitStep;
import com.voyageconnect.model.Destination;
import com.voyageconnect.model.Offer;
import com.voyageconnect.service.OfferService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet pour gérer les circuits
 * Version améliorée utilisant OfferService unifié
 */
@WebServlet("/circuits")
public class CircuitServlet extends HttpServlet {
    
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

            // Liste de tous les circuits
            if (idParam == null || idParam.isEmpty()) {
                handleListCircuits(req, resp);
                return;
            }

            // Actions sur un circuit spécifique
            Long id = parseLong(idParam);
            if (id == null) {
                resp.sendRedirect(req.getContextPath() + "/circuits");
                return;
            }

            Optional<Offer> offerOpt = offerService.findOfferById(id);
            if (!offerOpt.isPresent() || !(offerOpt.get() instanceof Circuit)) {
                resp.sendRedirect(req.getContextPath() + "/circuits");
                return;
            }

            Circuit circuit = (Circuit) offerOpt.get();

            // Gestion des différentes actions
            if ("edit".equals(action)) {
                handleEditCircuit(req, resp, circuit);
            } else if ("delete".equals(action)) {
                handleDeleteCircuit(req, resp, id);
            } else if ("toggle".equals(action)) {
                handleToggleCircuit(req, resp, id, circuit);
            } else {
                handleViewCircuit(req, resp, circuit);
            }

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
                handleUpdateCircuit(req, resp, Long.parseLong(idParam));
            } else {
                handleCreateCircuit(req, resp);
            }

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("errorMessage", "Erreur lors de l'enregistrement du circuit");
            req.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(req, resp);
        }
    }

    // ========================================
    // MÉTHODES PRIVÉES POUR GÉRER LES ACTIONS
    // ========================================

    /**
     * Affiche la liste de tous les circuits
     */
    private void handleListCircuits(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        // Récupérer toutes les offres actives et filtrer uniquement les circuits
        List<Offer> allOffers = offerService.findAllActiveOffers();
        List<Circuit> circuits = allOffers.stream()
            .filter(offer -> offer instanceof Circuit)
            .map(offer -> (Circuit) offer)
            .collect(Collectors.toList());

        req.setAttribute("circuits", circuits);
        req.getRequestDispatcher("/WEB-INF/views/Circuit/circuits.jsp").forward(req, resp);
    }

    /**
     * Affiche le formulaire d'édition d'un circuit
     */
    private void handleEditCircuit(HttpServletRequest req, HttpServletResponse resp, Circuit circuit) 
            throws ServletException, IOException {
        List<Destination> destinations = destinationDAO.findAll();
        
        req.setAttribute("circuit", circuit);
        req.setAttribute("destinations", destinations);
        req.getRequestDispatcher("/WEB-INF/views/Circuit/form.jsp").forward(req, resp);
    }

    /**
     * Supprime un circuit
     */
    private void handleDeleteCircuit(HttpServletRequest req, HttpServletResponse resp, Long id) 
            throws IOException {
        boolean deleted = offerService.deleteOffer(id);
        
        if (deleted) {
            req.getSession().setAttribute("successMessage", "Circuit supprimé avec succès");
        } else {
            req.getSession().setAttribute("errorMessage", "Erreur lors de la suppression du circuit");
        }
        
        resp.sendRedirect(req.getContextPath() + "/circuits");
    }

    /**
     * Active/Désactive un circuit
     */
    private void handleToggleCircuit(HttpServletRequest req, HttpServletResponse resp, 
                                    Long id, Circuit circuit) throws IOException {
        offerService.setOfferActive(id, !circuit.isActive());
        
        String message = circuit.isActive() ? "Circuit désactivé" : "Circuit activé";
        req.getSession().setAttribute("successMessage", message);
        
        resp.sendRedirect(req.getContextPath() + "/circuits");
    }

    /**
     * Affiche les détails d'un circuit
     */
    private void handleViewCircuit(HttpServletRequest req, HttpServletResponse resp, Circuit circuit) 
            throws ServletException, IOException {
        req.setAttribute("circuit", circuit);
        req.getRequestDispatcher("/WEB-INF/views/Circuit/detail.jsp").forward(req, resp);
    }

    /**
     * Crée un nouveau circuit
     */
    private void handleCreateCircuit(HttpServletRequest req, HttpServletResponse resp) 
            throws IOException {
        try {
            Circuit circuit = buildCircuitFromRequest(req);
            
            // Validation
            if (!validateCircuit(circuit, req)) {
                handleShowForm(req, resp, circuit);
                return;
            }

            // Créer le circuit via OfferService
            offerService.createOffer(circuit);
            
            req.getSession().setAttribute("successMessage", "Circuit créé avec succès");
            resp.sendRedirect(req.getContextPath() + "/circuits");
            
        } catch (Exception e) {
            e.printStackTrace();
            req.getSession().setAttribute("errorMessage", "Erreur lors de la création du circuit");
            resp.sendRedirect(req.getContextPath() + "/circuits");
        }
    }

    /**
     * Met à jour un circuit existant
     */
    private void handleUpdateCircuit(HttpServletRequest req, HttpServletResponse resp, Long id) 
            throws IOException {
        try {
            // Récupérer le circuit existant
            Optional<Offer> existingOpt = offerService.findOfferById(id);
            if (!existingOpt.isPresent() || !(existingOpt.get() instanceof Circuit)) {
                resp.sendRedirect(req.getContextPath() + "/circuits");
                return;
            }

            Circuit circuit = (Circuit) existingOpt.get();
            
            // Mettre à jour les champs depuis la requête
            updateCircuitFromRequest(circuit, req);
            
            // Validation
            if (!validateCircuit(circuit, req)) {
                handleShowForm(req, resp, circuit);
                return;
            }

            // Mettre à jour via OfferService
            offerService.updateOffer(circuit);
            
            req.getSession().setAttribute("successMessage", "Circuit mis à jour avec succès");
            resp.sendRedirect(req.getContextPath() + "/circuits");
            
        } catch (Exception e) {
            e.printStackTrace();
            req.getSession().setAttribute("errorMessage", "Erreur lors de la mise à jour du circuit");
            resp.sendRedirect(req.getContextPath() + "/circuits");
        }
    }

    /**
     * Construit un objet Circuit à partir de la requête
     */
    private Circuit buildCircuitFromRequest(HttpServletRequest req) {
        Circuit circuit = new Circuit();
        
        // Champs de base (hérités de Offer)
        circuit.setTitle(req.getParameter("title"));
        circuit.setDescription(req.getParameter("description"));
        circuit.setBasePrice(parseDouble(req.getParameter("basePrice"), 0.0));
        circuit.setActive(req.getParameter("active") != null);
        
        // Destination
        Long destinationId = parseLong(req.getParameter("destinationId"));
        if (destinationId != null) {
            Optional<Destination> destination = destinationDAO.FindById(destinationId);
            if (destination.isPresent()) {
                circuit.setDestination(destination.get());
            }
        }
        
        // Champs spécifiques au circuit
        circuit.setDurationDays(parseInt(req.getParameter("durationDays"), 7));
        circuit.setDifficulty(req.getParameter("difficulty"));
        
        // Gérer les étapes du circuit
        buildCircuitSteps(circuit, req);
        
        return circuit;
    }

    /**
     * Met à jour un Circuit existant depuis la requête
     */
    private void updateCircuitFromRequest(Circuit circuit, HttpServletRequest req) {
        // Champs de base
        String title = req.getParameter("title");
        if (title != null) circuit.setTitle(title);
        
        String description = req.getParameter("description");
        if (description != null) circuit.setDescription(description);
        
        String basePriceStr = req.getParameter("basePrice");
        if (basePriceStr != null) {
            circuit.setBasePrice(parseDouble(basePriceStr, circuit.getBasePrice()));
        }
        
        circuit.setActive(req.getParameter("active") != null);
        
        // Destination
        String destinationIdStr = req.getParameter("destinationId");
        if (destinationIdStr != null) {
            Long destinationId = parseLong(destinationIdStr);
            if (destinationId != null) {
                Optional<Destination> destination = destinationDAO.FindById(destinationId);
                if (destination.isPresent()) {
                    circuit.setDestination(destination.get());
                }
            }
        }
        
        // Champs spécifiques
        String durationStr = req.getParameter("durationDays");
        if (durationStr != null) {
            circuit.setDurationDays(parseInt(durationStr, circuit.getDurationDays()));
        }
        
        String difficulty = req.getParameter("difficulty");
        if (difficulty != null) circuit.setDifficulty(difficulty);
        
        // Mettre à jour les étapes
        // Supprimer les anciennes étapes
        circuit.getSteps().clear();
        
        // Ajouter les nouvelles étapes
        buildCircuitSteps(circuit, req);
    }

    /**
     * Construit les étapes du circuit depuis la requête
     * Format attendu : step[0][dayNumber], step[0][location], etc.
     */
    private void buildCircuitSteps(Circuit circuit, HttpServletRequest req) {
        int stepIndex = 0;
        
        // Parcourir les étapes envoyées dans le formulaire
        while (true) {
            String dayNumberStr = req.getParameter("step[" + stepIndex + "][dayNumber]");
            
            // Si aucun dayNumber pour cet index, on arrête
            if (dayNumberStr == null || dayNumberStr.isEmpty()) {
                break;
            }
            
            CircuitStep step = new CircuitStep();
            step.setDayNumber(parseInt(dayNumberStr, stepIndex + 1));
            step.setLocation(req.getParameter("step[" + stepIndex + "][location]"));
            step.setDescription(req.getParameter("step[" + stepIndex + "][description]"));
            step.setAccommodation(req.getParameter("step[" + stepIndex + "][accommodation]"));
            
            // Ajouter l'étape au circuit
            circuit.addStep(step);
            
            stepIndex++;
        }
    }

    /**
     * Valide un circuit
     */
    private boolean validateCircuit(Circuit circuit, HttpServletRequest req) {
        boolean valid = true;
        
        if (circuit.getTitle() == null || circuit.getTitle().trim().isEmpty()) {
            req.setAttribute("errorTitle", "Le titre est obligatoire");
            valid = false;
        }
        
        if (circuit.getBasePrice() <= 0) {
            req.setAttribute("errorPrice", "Le prix doit être supérieur à 0");
            valid = false;
        }
        
        if (circuit.getDestination() == null) {
            req.setAttribute("errorDestination", "La destination est obligatoire");
            valid = false;
        }
        
        if (circuit.getDurationDays() == null || circuit.getDurationDays() < 1) {
            req.setAttribute("errorDuration", "La durée doit être d'au moins 1 jour");
            valid = false;
        }
        
        if (circuit.getDifficulty() == null || circuit.getDifficulty().trim().isEmpty()) {
            req.setAttribute("errorDifficulty", "La difficulté est obligatoire");
            valid = false;
        }
        
        if (circuit.getSteps().isEmpty()) {
            req.setAttribute("errorSteps", "Le circuit doit contenir au moins une étape");
            valid = false;
        }
        
        return valid;
    }

    /**
     * Affiche le formulaire avec les erreurs
     */
    private void handleShowForm(HttpServletRequest req, HttpServletResponse resp, Circuit circuit) 
            throws ServletException, IOException {
        List<Destination> destinations = destinationDAO.findAll();
        
        req.setAttribute("circuit", circuit);
        req.setAttribute("destinations", destinations);
        req.setAttribute("difficulties", new String[]{"EASY", "MODERATE", "DIFFICULT"});
        req.getRequestDispatcher("/WEB-INF/views/Circuit/form.jsp").forward(req, resp);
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