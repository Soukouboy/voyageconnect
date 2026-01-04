package com.voyageconnect.test;


import com.voyageconnect.dao.*;
import com.voyageconnect.enums.FlightClass;
import com.voyageconnect.enums.PaymentMethod;
import com.voyageconnect.enums.PaymentStatus;
import com.voyageconnect.enums.ReservationStatus;
import com.voyageconnect.model.*;
import com.voyageconnect.service.*;
import com.voyageconnect.util.JPAUtil;

import java.awt.Paint;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Optional;

/**
 * Démonstration complète du workflow VoyageConnect
 * 
 * Workflow :
 * 1. Créer des destinations
 * 2. Créer plusieurs offres (Vols, Hôtels, Circuits) avec images
 * 3. Créer un utilisateur
 * 4. Créer une réservation
 * 5. Créer un paiement
 * 6. Confirmer la réservation
 * 7. Générer et envoyer la facture
 */
public class MainDemo {
    
    private static OfferService offerService;
    private static DestinationDAO destinationDAO;
    private static AuthService userService;
    private static ReservationService reservationService;
    private static PaymentService paymentService;
    private static InvoiceService invoiceService;
    private static RoleDAO roleDAO;
    
    public static void main(String[] args) {
        System.out.println("=".repeat(70));
        System.out.println("🌍 DÉMONSTRATION COMPLÈTE - VOYAGE CONNECT");
        System.out.println("=".repeat(70) + "\n");
        
        try {
            // Initialisation des services
            initializeServices();
            
            // ÉTAPE 1 : Créer les destinations
            System.out.println("\n" + "=".repeat(70));
            System.out.println("📍 ÉTAPE 1 : CRÉATION DES DESTINATIONS");
            System.out.println("=".repeat(70));
            Destination marrakech = createDestination("Tokyo", "Japon", "Le pays du soleil Levant");
            Destination paris = createDestination("Bamako", "Mali", "Trésor de l'Afrique");
            Destination dubai = createDestination("Chine", "EAU", "Pays des arts martiaux");
            
            // ÉTAPE 2 : Créer les offres
            System.out.println("\n" + "=".repeat(70));
            System.out.println("✈️ ÉTAPE 2 : CRÉATION DES OFFRES");
            System.out.println("=".repeat(70));
            
            // 2.1 Créer des vols
            Flight flight1 = createFlight("Vol Bamako-Tokyo", marrakech, 1200.0, 
                                         "Emirates", "AT123", "/images/flights/ram-paris-marrakech.jpg");
            Flight flight2 = createFlight("Vol Business Chine-Bamako", paris, 2800.0, 
                                         "Qatar AirWays", "EK073", "/images/flights/emirates-dubai-paris.jpg");
            
            // 2.2 Créer des hôtels
            Hotel hotel1 = createHotel("La vieille dame", marrakech, 450.0, 5, 
                                      "/images/hotels/mamounia.jpg");
            Hotel hotel2 = createHotel("Riad Dar Anika", marrakech, 180.0, 4, 
                                      "/images/hotels/riad-anika.jpg");
            Hotel hotel3 = createHotel("Atlantis The Palm", dubai, 650.0, 5, 
                                      "/images/hotels/atlantis.jpg");
            
            // 2.3 Créer des circuits
            Circuit circuit1 = createCircuit("Circuit Impérial du Maroc", marrakech, 3500.0, 7, 
                                           "/images/circuits/imperial-tour.jpg");
            Circuit circuit2 = createCircuit("Désert et Kasbahs", marrakech, 1800.0, 4, 
                                           "/images/circuits/desert-kasbahs.jpg");
            
            // ÉTAPE 3 : Créer un utilisateur
            System.out.println("\n" + "=".repeat(70));
            System.out.println("👤 ÉTAPE 3 : CRÉATION DE L'UTILISATEUR");
            System.out.println("=".repeat(70));
            User user = createUser("Ahmed", "Bennani", "livreaudiooo06@gmail.com", "+212612345678");
            
            // ÉTAPE 4 : Créer des disponibilités
            System.out.println("\n" + "=".repeat(70));
            System.out.println("📅 ÉTAPE 4 : AJOUT DES DISPONIBILITÉS");
            System.out.println("=".repeat(70));
            addAvailabilities(flight1);
            addAvailabilities(hotel1);
            addAvailabilities(circuit1);
            
            // ÉTAPE 5 : Créer une réservation
            System.out.println("\n" + "=".repeat(70));
            System.out.println("🎫 ÉTAPE 5 : CRÉATION DE LA RÉSERVATION");
            System.out.println("=".repeat(70));
            Reservation reservation = createReservation(user, circuit1, 2);
            
            // ÉTAPE 6 : Créer le paiement
            System.out.println("\n" + "=".repeat(70));
            System.out.println("💳 ÉTAPE 6 : TRAITEMENT DU PAIEMENT");
            System.out.println("=".repeat(70));
            Payment payment = createPayment(reservation, user);
            
            // ÉTAPE 7 : Confirmer la réservation
            System.out.println("\n" + "=".repeat(70));
            System.out.println("✅ ÉTAPE 7 : CONFIRMATION DE LA RÉSERVATION");
            System.out.println("=".repeat(70));
            confirmReservation(reservation);
            
            // ÉTAPE 8 : Générer et envoyer la facture
            System.out.println("\n" + "=".repeat(70));
            System.out.println("🧾 ÉTAPE 8 : GÉNÉRATION ET ENVOI DE LA FACTURE");
            System.out.println("=".repeat(70));
            Invoice invoice = generateAndSendInvoice(reservation, payment, user);
            
            // ÉTAPE 9 : Afficher le récapitulatif
            System.out.println("\n" + "=".repeat(70));
            System.out.println("📊 RÉCAPITULATIF FINAL");
            System.out.println("=".repeat(70));
            displaySummary(user, reservation, payment, invoice);
            
            // ÉTAPE 10 : Statistiques
            System.out.println("\n" + "=".repeat(70));
            System.out.println("📈 STATISTIQUES DE L'APPLICATION");
            System.out.println("=".repeat(70));
            displayStatistics();
            
            System.out.println("\n" + "=".repeat(70));
            System.out.println("✅ DÉMONSTRATION TERMINÉE AVEC SUCCÈS !");
            System.out.println("=".repeat(70));
            
        } catch (Exception e) {
            System.err.println("\n❌ ERREUR LORS DE LA DÉMONSTRATION :");
            e.printStackTrace();
        } finally {
            JPAUtil.closeEntityManagerFactory();
        }
    }
    
    // ========================================
    // INITIALISATION
    // ========================================
    
    private static void initializeServices() {
        System.out.println("🔧 Initialisation des services...");
        offerService = new OfferService();
        destinationDAO = new DestinationDAO();
        userService = new AuthService();
        reservationService = new ReservationService();
        paymentService = new PaymentService();
        invoiceService = new InvoiceService();
        roleDAO = new RoleDAO();
        System.out.println("✅ Services initialisés\n");
    }
    
    // ========================================
    // CRÉATION DES DESTINATIONS
    // ========================================
    
    private static Destination createDestination(String city, String country, String description) {
        Destination destination = new Destination();
        destination.setCity(city);
        destination.setCountry(country);
        destination.setDescription(description);
        destination.setRegion(getRegion(country));
        destination.setImageUrl("/images/destinations/" + city.toLowerCase() + ".jpg");
       
        
        Destination created = destinationDAO.create(destination);
        System.out.println("✅ Destination créée : " + city + ", " + country + " (ID: " + created.getId() + ")");
        
        return created;
    }
    
    private static String getRegion(String country) {
        switch (country.toLowerCase()) {
            case "maroc": return "Afrique du Nord";
            case "france": return "Europe de l'Ouest";
            case "eau": return "Moyen-Orient";
            default: return "International";
        }
    }
    
    // ========================================
    // CRÉATION DES OFFRES
    // ========================================
    
    private static Flight createFlight(String title, Destination destination, double price,
                                      String airline, String flightNumber, String imageUrl) {
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, 15);
        Date departureTime = cal.getTime();
        
        cal.add(Calendar.HOUR, 3);
        Date arrivalTime = cal.getTime();
        
        Flight flight = new Flight();
        flight.setTitle(title);
        flight.setDescription("Vol direct avec " + airline + ". Embarquement prioritaire et bagages inclus.");
        flight.setBasePrice(price);
        flight.setDestination(destination);
        flight.setAirline(airline);
        flight.setFlightNumber(flightNumber);
        flight.setDepartureTime(departureTime);
        flight.setArrivalTime(arrivalTime);
        flight.setDepartureAirport("CDG Paris");
        flight.setArrivalAirport(destination.getCity() + " Airport");
        flight.setFlightClass(price > 2000 ? FlightClass.BUSINESS : FlightClass.ECONOMY);
        flight.setImageUrl(imageUrl);
        flight.setActive(true);
        
        Flight created = (Flight) offerService.createOffer(flight);
        System.out.println("✈️  Vol créé : " + title + " - " + price + " DH (ID: " + created.getId() + ")");
        
        return created;
    }
    
    private static Hotel createHotel(String name, Destination destination, double pricePerNight,
                                    int stars, String imageUrl) {
        Hotel hotel = new Hotel();
        hotel.setTitle(name + " - " + destination.getCity());
        hotel.setDescription("Hôtel " + stars + " étoiles situé au cœur de " + destination.getCity() + 
                           ". Petit-déjeuner inclus, WiFi gratuit, piscine et spa.");
        hotel.setBasePrice(pricePerNight);
        hotel.setDestination(destination);
        hotel.setHotelName(name);
        hotel.setStars(stars);
        hotel.setAddress("Centre-ville, " + destination.getCity());
        hotel.setAmenities("WiFi gratuit, Piscine, Spa, Restaurant, Parking, Climatisation");
        hotel.setImageUrl(imageUrl);
        hotel.setActive(true);
        
        Hotel created = (Hotel) offerService.createOffer(hotel);
        System.out.println("🏨 Hôtel créé : " + name + " (" + stars + "⭐) - " + pricePerNight + " DH/nuit (ID: " + created.getId() + ")");
        
        return created;
    }
    
    private static Circuit createCircuit(String title, Destination destination, double price,
                                        int durationDays, String imageUrl) {
        Circuit circuit = new Circuit();
        circuit.setTitle(title);
        circuit.setDescription("Circuit complet de " + durationDays + " jours incluant hébergement, " +
                             "transport, guide francophone et visites.");
        circuit.setBasePrice(price);
        circuit.setDestination(destination);
        circuit.setDurationDays(durationDays);
        circuit.setDifficulty("EASY");
        circuit.setImageUrl(imageUrl);
        circuit.setActive(true);
        
        // Ajouter des étapes
        addCircuitSteps(circuit, durationDays);
        
        Circuit created = (Circuit) offerService.createOffer(circuit);
        System.out.println("🗺️  Circuit créé : " + title + " (" + durationDays + " jours) - " + price + " DH (ID: " + created.getId() + ")");
        
        return created;
    }
    
    private static void addCircuitSteps(Circuit circuit, int durationDays) {
        String[] locations = {"Marrakech", "Ouarzazate", "Vallée du Dadès", "Merzouga", 
                            "Gorges du Todra", "Fès", "Meknès"};
        String[] accommodations = {"Riad traditionnel", "Hôtel 4*", "Auberge berbère", 
                                  "Camp dans le désert", "Kasbah", "Riad", "Hôtel"};
        
        for (int i = 0; i < durationDays; i++) {
            CircuitStep step = new CircuitStep();
            step.setDayNumber(i + 1);
            step.setLocation(locations[i % locations.length]);
            step.setDescription("Jour " + (i + 1) + " : Visite de " + locations[i % locations.length] + 
                              " et découverte de ses merveilles.");
            step.setAccommodation(accommodations[i % accommodations.length]);
            circuit.addStep(step);
        }
    }
    
    // ========================================
    // CRÉATION DE L'UTILISATEUR
    // ========================================
    
    private static User createUser(String firstName, String lastName, String email, String phone) {
        // Créer ou récupérer le rôle CLIENT
        Role clientRole = getOrCreateRole("CLIENT");
        
        User user = new User();
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setEmail(email);
        user.setNumber(phone);
        user.setPasswordHash("$2a$10$dummyHashForDemo"); // Hash BCrypt simulé
        user.setEnabled(true);
        user.getRoles().add(clientRole);
        
        User created = userService.register(user);
        System.out.println("✅ Utilisateur créé : " + firstName + " " + lastName);
        System.out.println("   📧 Email : " + email);
        System.out.println("   📱 Téléphone : " + phone);
        System.out.println("   🆔 ID : " + created.getId());
        
        return created;
    }
    
    private static Role getOrCreateRole(String roleName) {
        Optional<Role> existingRole = roleDAO.findByName(roleName);
        
        if (existingRole.isPresent()) {
            return existingRole.get();
        }
        
        Role role = new Role();
        role.setName(roleName);
        return roleDAO.create(role);
    }
    
    // ========================================
    // AJOUT DES DISPONIBILITÉS
    // ========================================
    
    private static void addAvailabilities(Offer offer) {
        Calendar cal = Calendar.getInstance();
        
        // Ajouter 5 disponibilités sur les 2 prochains mois
        for (int i = 0; i < 5; i++) {
            cal.add(Calendar.DAY_OF_MONTH, 7); // Chaque semaine
            Date availableDate = cal.getTime();
            
            offerService.addAvailability(offer.getId(), availableDate, 20, 0.0);
        }
        
        System.out.println("   📅 5 disponibilités ajoutées pour : " + offer.getTitle());
    }
    
    // ========================================
    // CRÉATION DE LA RÉSERVATION
    // ========================================
    
    private static Reservation createReservation(User user, Offer offer, int numberOfPersons) {
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, 20);
        Date startDate = cal.getTime();
        
        if (offer instanceof Circuit) {
            Circuit circuit = (Circuit) offer;
            cal.add(Calendar.DAY_OF_MONTH, circuit.getDurationDays());
        } else {
            cal.add(Calendar.DAY_OF_MONTH, 3); // Séjour de 3 jours par défaut
        }
        Date endDate = cal.getTime();
        
        Reservation reservation = new Reservation();
        reservation.setUser(user);
        reservation.setOffer(offer);
        reservation.setStartDate(startDate);
        reservation.setEndDate(endDate);
        reservation.setNumberOfPersons(numberOfPersons);
        reservation.setTotalAmount(offer.getBasePrice() * numberOfPersons);
        reservation.setStatus(ReservationStatus.PENDING);
        reservation.setConfirmationNumber(generateConfirmationNumber());
        
        Reservation created = reservationService.createReservation(reservation.getUser().getId(),reservation.getOffer().getId(),startDate,endDate,numberOfPersons);
        System.out.println("✅ Réservation créée");
        System.out.println("   🎫 Numéro de confirmation : " + created.getConfirmationNumber());
        System.out.println("   📦 Offre : " + offer.getTitle());
        System.out.println("   👥 Nombre de personnes : " + numberOfPersons);
        System.out.println("   💰 Montant total : " + created.getTotalAmount() + " DH");
        System.out.println("   📅 Du " + startDate + " au " + endDate);
        System.out.println("   📊 Statut : " + created.getStatus());
        
        return created;
    }
    
    private static String generateConfirmationNumber() {
        return "VC-" + System.currentTimeMillis() + "-" + ((int)(Math.random() * 1000));
    }
    
    // ========================================
    // CRÉATION DU PAIEMENT
    // ========================================
    
    private static Payment createPayment(Reservation reservation, User user) {
        Payment payment = new Payment();
        payment.setReservation(reservation);
        payment.setUser(user);
        payment.setAmount(reservation.getTotalAmount());
        payment.setMethod(PaymentMethod.CREDIT_CARD);
        payment.setStatus(PaymentStatus.COMPLETED);
        payment.setTransactionId("TXN-" + System.currentTimeMillis());
        
        Payment created = paymentService.processPayment(payment.getReservation().getId(),payment.getUser().getId(),PaymentMethod.BANK_TRANSFER,"123-133-134-123");
        System.out.println("✅ Paiement traité avec succès");
        System.out.println("   💳 Méthode : " + created.getMethod());
        System.out.println("   💰 Montant : " + created.getAmount() + " DH");
        System.out.println("   🔢 Transaction ID : " + created.getTransactionId());
        System.out.println("   ✅ Statut : " + created.getStatus());
        
        return created;
    }
    
    // ========================================
    // CONFIRMATION DE LA RÉSERVATION
    // ========================================
    
    private static void confirmReservation(Reservation reservation) {
      //  reservation.setStatus(ReservationStatus.CONFIRMED);
        reservationService.confirmReservation(reservation);
        
        System.out.println("✅ Réservation confirmée");
        System.out.println("   🎫 Numéro : " + reservation.getConfirmationNumber());
        System.out.println("   📊 Nouveau statut : " + reservation.getStatus());
        System.out.println("   📧 Email de confirmation envoyé à : " + reservation.getUser().getEmail());
    }
    
    // ========================================
    // GÉNÉRATION ET ENVOI DE LA FACTURE
    // ========================================
    
    private static Invoice generateAndSendInvoice(Reservation reservation, Payment payment, User user) {
        Invoice invoice = new Invoice();
        invoice.setInvoiceNumber(generateInvoiceNumber());
        invoice.setReservation(reservation);
        invoice.setPayment(payment);
        invoice.setUser(user);
        invoice.setTotalAmount(reservation.getTotalAmount());
        invoice.setTaxAmount(reservation.getTotalAmount() * 0.20); // TVA 20%
       
        invoice.setPdfUrl("/invoices/" + invoice.getInvoiceNumber() + ".pdf");
        
        Invoice created = invoiceService.generateInvoice(invoice.getReservation(),invoice.getUser(),invoice.getPayment());
        
        System.out.println("✅ Facture générée avec succès");
        System.out.println("   🧾 Numéro de facture : " + created.getInvoiceNumber());
        System.out.println("   💰 Montant HT : " + String.format("%.2f", created.getTotalAmount() - created.getTaxAmount()) + " DH");
        System.out.println("   💰 TVA (20%) : " + String.format("%.2f", created.getTaxAmount()) + " DH");
        System.out.println("   💰 Montant TTC : " + String.format("%.2f", created.getTotalAmount()) + " DH");
        System.out.println("   📄 PDF : " + created.getPdfUrl());
        System.out.println("   📧 Facture envoyée par email à : " + user.getEmail());
        
        // Simuler l'envoi de l'email
        sendInvoiceByEmail(user, created);
        
        return created;
    }
    
    private static String generateInvoiceNumber() {
        Calendar cal = Calendar.getInstance();
        int year = cal.get(Calendar.YEAR);
        int month = cal.get(Calendar.MONTH) + 1;
        return String.format("INV-%d%02d-%05d", year, month, (int)(Math.random() * 100000));
    }
    
    private static void sendInvoiceByEmail(User user, Invoice invoice) {
        System.out.println("\n📧 ═══════════════════════════════════════════════════");
        System.out.println("   ENVOI DE LA FACTURE PAR EMAIL");
        System.out.println("   ═══════════════════════════════════════════════════");
        System.out.println("   De : noreply@voyageconnect.com");
        System.out.println("   À : " + user.getEmail());
        System.out.println("   Sujet : Votre facture VoyageConnect - " + invoice.getInvoiceNumber());
        System.out.println("   ───────────────────────────────────────────────────");
        System.out.println("   Bonjour " + user.getFirstName() + " " + user.getLastName() + ",");
        System.out.println("");
        System.out.println("   Merci pour votre réservation !");
        System.out.println("   Vous trouverez ci-joint votre facture.");
        System.out.println("");
        System.out.println("   Facture N° : " + invoice.getInvoiceNumber());
        System.out.println("   Montant TTC : " + String.format("%.2f", invoice.getTotalAmount()) + " DH");
        System.out.println("");
        System.out.println("   Cordialement,");
        System.out.println("   L'équipe VoyageConnect");
        System.out.println("   ═══════════════════════════════════════════════════");
        System.out.println("   ✅ Email envoyé avec succès !");
        System.out.println("   ═══════════════════════════════════════════════════\n");
    }
    
    // ========================================
    // AFFICHAGE DU RÉCAPITULATIF
    // ========================================
    
    private static void displaySummary(User user, Reservation reservation, Payment payment, Invoice invoice) {
        System.out.println("\n┌" + "─".repeat(68) + "┐");
        System.out.println("│" + center("RÉCAPITULATIF DE LA TRANSACTION", 68) + "│");
        System.out.println("├" + "─".repeat(68) + "┤");
        
        // Client
        System.out.println("│ 👤 CLIENT" + " ".repeat(58) + "│");
        System.out.println("│    Nom : " + padRight(user.getFirstName() + " " + user.getLastName(), 56) + "│");
        System.out.println("│    Email : " + padRight(user.getEmail(), 54) + "│");
        System.out.println("│    Téléphone : " + padRight(user.getNumber(), 50) + "│");
        System.out.println("├" + "─".repeat(68) + "┤");
        
        // Réservation
        System.out.println("│ 🎫 RÉSERVATION" + " ".repeat(53) + "│");
        System.out.println("│    N° : " + padRight(reservation.getConfirmationNumber(), 57) + "│");
        System.out.println("│    Offre : " + padRight(reservation.getOffer().getTitle(), 54) + "│");
        System.out.println("│    Personnes : " + padRight(String.valueOf(reservation.getNumberOfPersons()), 50) + "│");
        System.out.println("│    Statut : " + padRight(reservation.getStatus().toString(), 53) + "│");
        System.out.println("├" + "─".repeat(68) + "┤");
        
        // Paiement
        System.out.println("│ 💳 PAIEMENT" + " ".repeat(56) + "│");
        System.out.println("│    Transaction : " + padRight(payment.getTransactionId(), 48) + "│");
        System.out.println("│    Méthode : " + padRight(payment.getMethod().toString(), 52) + "│");
        System.out.println("│    Statut : " + padRight(payment.getStatus().toString(), 53) + "│");
        System.out.println("├" + "─".repeat(68) + "┤");
        
        // Facture
        System.out.println("│ 🧾 FACTURE" + " ".repeat(57) + "│");
        System.out.println("│    N° : " + padRight(invoice.getInvoiceNumber(), 57) + "│");
        System.out.println("│    Montant HT : " + padRight(String.format("%.2f DH", invoice.getTotalAmount() - invoice.getTaxAmount()), 49) + "│");
        System.out.println("│    TVA (20%) : " + padRight(String.format("%.2f DH", invoice.getTaxAmount()), 50) + "│");
        System.out.println("│    Montant TTC : " + padRight(String.format("%.2f DH", invoice.getTotalAmount()), 48) + "│");
       // System.out.println("│    Statut : " + padRight(invoice.getStatus(), 53) + "│");
        System.out.println("└" + "─".repeat(68) + "┘");
    }
    
    // ========================================
    // AFFICHAGE DES STATISTIQUES
    // ========================================
    
    private static void displayStatistics() {
        long totalOffers = offerService.countActiveOffers();
     //   long totalUsers = userService.;
       // long totalReservations = reservationService.count();
        
//        System.out.println("📊 Offres actives : " + totalOffers);
//        System.out.println("👥 Utilisateurs : " + totalUsers);
//        System.out.println("🎫 Réservations : " + totalReservations);
        
        // Statistiques par type d'offre
        List<Offer> allOffers = offerService.findAllActiveOffers();
        long flights = allOffers.stream().filter(o -> o instanceof Flight).count();
        long hotels = allOffers.stream().filter(o -> o instanceof Hotel).count();
        long circuits = allOffers.stream().filter(o -> o instanceof Circuit).count();
        
        System.out.println("\n📈 Répartition des offres :");
        System.out.println("   ✈️  Vols : " + flights);
        System.out.println("   🏨 Hôtels : " + hotels);
        System.out.println("   🗺️  Circuits : " + circuits);
    }
    
    // ========================================
    // MÉTHODES UTILITAIRES
    // ========================================
    
    private static String center(String text, int width) {
        int padding = (width - text.length()) / 2;
        return " ".repeat(padding) + text + " ".repeat(width - text.length() - padding);
    }
    
    private static String padRight(String text, int width) {
        if (text.length() >= width) {
            return text.substring(0, width);
        }
        return text + " ".repeat(width - text.length());
    }
}