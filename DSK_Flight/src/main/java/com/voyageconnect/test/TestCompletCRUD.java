package com.voyageconnect.test;

import com.voyageconnect.dao.*;
import com.voyageconnect.service.*;
import com.voyageconnect.model.*;
import com.voyageconnect.enums.*;
import com.voyageconnect.util.JPAUtil;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * Classe de test complète pour tester les opérations CRUD
 * (Create, Read, Update, Delete) sur toutes les entités
 */
public class TestCompletCRUD {

    private AuthService auth;
    private DestinationDAO destinationDAO;
    private OfferDAO offerDAO;
    private FlightDAO flightDAO;
    private HotelDAO hotelDAO;
    private ReservationDAO reservationDAO;
    private PaymentDAO paymentDAO;
    private ReviewDAO reviewDAO;
    private RoleDAO roleDAO;

   
    private long testDestinationId;
    private long testFlightId;
    private long testHotelId;
    private long testReservationId;
    private long testPaymentId;
    private long testReviewId;

    public TestCompletCRUD() {
        this. auth= new AuthService();
        this.destinationDAO = new DestinationDAO();
        this.offerDAO = new OfferDAO();
        this.flightDAO = new FlightDAO();
        this.hotelDAO = new HotelDAO();
        this.reservationDAO = new ReservationDAO();
        this.paymentDAO = new PaymentDAO();
        this.reviewDAO = new ReviewDAO();
        this.roleDAO = new RoleDAO();
    }

    public static void main(String[] args) {
       
    	List<Offer> offers;
    	OfferService offerService = new OfferService();
    	
    	offers= offerService.searchOffersByDestinationAndOfferType("Bamako");
    	for (var offer:offers) {
    		System.out.println("Offres:"+offer.toString());
    	}
    
//    	AuthService auth = new AuthService();
//    	 long testUserId;
//    	try {
//            // CREATE
//            System.out.println("✍️  CREATE: Création d'un utilisateur Admin...");
//            User user = new User();
//            user.setFirstName("Soukouboy");
//            user.setLastName("DSK");
//            user.setEmail("diadiesoukouhadia@gmail.com");
//            user.setPasswordHash("Soukouna2004");
//            user.setEnabled(true);
//          //  Role role = new Role("ADMIN");
//          //  user.addRole(role);
//            user.setCreatedAt(new Date());
//
//            User createdUser = auth.register(user);
//            testUserId = createdUser.getId();
//            System.out.println("   ✅ Utilisateur créé avec ID : " + createdUser.getId());
//            System.out.println("   ✅ Email : " + createdUser.getEmail());
//
//            // READ BY ID
//            System.out.println("📖 READ: Lecture de l'utilisateur par ID...");
//            Optional<User> foundUser = auth.findUserById(testUserId);
//            if (foundUser.isPresent()) {
//                System.out.println("   ✅ Utilisateur trouvé : " + foundUser.get().getFirstName() + " " + foundUser.get().getLastName());
//                System.out.println("Role de l'utilisateur: "+foundUser.get().getRoles().toString());
//            }
//
//            // READ BY EMAIL
//            System.out.println("📖 READ: Lecture de l'utilisateur par email...");
//            Optional<User> userByEmail = auth.findUserByEmail("diadiesoukouhadia@gmail.com");
//            if (userByEmail.isPresent()) {
//                System.out.println("   ✅ Utilisateur trouvé par email : " + userByEmail.get().getEmail());
//            }
//
//           
//
//     
//    	
//    	
//        System.out.println("\n" + "=".repeat(80));
//        System.out.println("✅ TOUS LES TESTS SONT RÉUSSIS ! 🎉");
//        System.out.println("=".repeat(80) + "\n");
//
//    } catch (Exception e) {
//        System.err.println("\n❌ ERREUR DÉTECTÉE PENDANT LES TESTS !");
//        System.err.println("=".repeat(80));
//        e.printStackTrace();
//        System.err.println("=".repeat(80) + "\n");
//    } finally {
//        JPAUtil.closeEntityManagerFactory();
//        System.out.println("🔒 EntityManagerFactory fermé.");
//    }
//

    }
            // Test Role
          //  testRole();

            // Test User
         //   testUser();

            // Test Destination
//            testDestination();
//
//            // Test Flight
//            testFlight();
//
//            // Test Hotel
//            testHotel();
//
//            // Test Reservation
//            testReservation();
//
//            // Test Payment
//            testPayment();
//
//            // Test Review
//            testReview();
//
//            // Test relations
//            testRelations();

        	


    // ==================== TESTS ROLE ====================
//    private void testRole() {
//        System.out.println("\n📌 TEST ROLE");
//        System.out.println("-".repeat(80));
//
//        try {
//            // CREATE
//            System.out.println("✍️  CREATE: Création d'un rôle...");
//            Role role = new Role();
//            role.setName("ADMIN");
//         
//            Role createdRole = roleDAO.create(role);
//            System.out.println("   ✅ Rôle créé avec ID : " + createdRole.getId());
//
//            // READ
//            System.out.println("📖 READ: Lecture du rôle par ID...");
//            Optional<Role> foundRole = roleDAO.FindById(createdRole.getId());
//            if (foundRole.isPresent()) {
//                System.out.println("   ✅ Rôle trouvé : " + foundRole.get().getName());
//            }
//
//            // UPDATE
//            System.out.println("✏️  UPDATE: Mise à jour du rôle...");
//        
//            Role updatedRole = roleDAO.update(createdRole);
//            System.out.println("   ✅ Rôle mis à jour : " + updatedRole.getName());
//
//            // READ ALL
//            System.out.println("📖 READ ALL: Lecture de tous les rôles...");
//            List<Role> allRoles = roleDAO.findAll();
//            System.out.println("   ✅ Nombre de rôles : " + allRoles.size());
//
//        } catch (Exception e) {
//            System.err.println("   ❌ Erreur lors du test Role : " + e.getMessage());
//        }
//    }

    // ==================== TESTS USER ====================
//    private void testUser() {
//        System.out.println("\n📌 TEST USER");
//        System.out.println("-".repeat(80));
//
//        try {
//            // CREATE
//            System.out.println("✍️  CREATE: Création d'un utilisateur...");
//            User user = new User();
//            user.setFirstName("Soukouboy");
//            user.setLastName("Test");
//            user.setEmail("soukounadiadie6@gmail.com");
//            user.setPasswordHash("hashed_password_123");
//            user.setEnabled(true);
//            user.setCreatedAt(new Date());
//
//            User createdUser = userDAO.create(user);
//            testUserId = createdUser.getId();
//            System.out.println("   ✅ Utilisateur créé avec ID : " + createdUser.getId());
//            System.out.println("   ✅ Email : " + createdUser.getEmail());
//
//            // READ BY ID
//            System.out.println("📖 READ: Lecture de l'utilisateur par ID...");
//            Optional<User> foundUser = userDAO.FindById(testUserId);
//            if (foundUser.isPresent()) {
//                System.out.println("   ✅ Utilisateur trouvé : " + foundUser.get().getFirstName() + " " + foundUser.get().getLastName());
//            }
//
//            // READ BY EMAIL
//            System.out.println("📖 READ: Lecture de l'utilisateur par email...");
//            Optional<User> userByEmail = userDAO.findByEmail("soukouboy.test@example.com");
//            if (userByEmail.isPresent()) {
//                System.out.println("   ✅ Utilisateur trouvé par email : " + userByEmail.get().getEmail());
//            }
//
//            // UPDATE
//            System.out.println("✏️  UPDATE: Mise à jour de l'utilisateur...");
//            createdUser.setLastName("Updated");
//            User updatedUser = userDAO.update(createdUser);
//            System.out.println("   ✅ Utilisateur mis à jour : " + updatedUser.getLastName());
//
//            // READ ALL
//            System.out.println("📖 READ ALL: Lecture de tous les utilisateurs...");
//            List<User> allUsers = userDAO.findAll();
//            System.out.println("   ✅ Nombre d'utilisateurs : " + allUsers.size());
//
//        } catch (Exception e) {
//            System.err.println("   ❌ Erreur lors du test User : " + e.getMessage());
//        }
//    }

    // ==================== TESTS DESTINATION ====================
//    private void testDestination() {
//        System.out.println("\n📌 TEST DESTINATION");
//        System.out.println("-".repeat(80));
//
//        try {
//            // CREATE
//            System.out.println("✍️  CREATE: Création d'une destination...");
//            Destination destination = new Destination();
//            destination.setCountry("Maroc");
//            destination.setCity("Casablanca");
//            destination.setRegion("Casablanca-Settat");
//            destination.setDescription("La plus grande ville du Maroc, centre économique et touristique");
//            destination.setImageUrl("https://example.com/casablanca.jpg");
//
//            Destination createdDestination = destinationDAO.create(destination);
//            testDestinationId = createdDestination.getId();
//            System.out.println("   ✅ Destination créée avec ID : " + createdDestination.getId());
//            System.out.println("   ✅ Destination : " + createdDestination.getCity() + ", " + createdDestination.getCountry());
//
//            // READ BY ID
//            System.out.println("📖 READ: Lecture de la destination par ID...");
//            Optional<Destination> foundDestination = destinationDAO.FindById(testDestinationId);
//            if (foundDestination.isPresent()) {
//                System.out.println("   ✅ Destination trouvée : " + foundDestination.get().toString());
//            }
//
//            // UPDATE
//            System.out.println("✏️  UPDATE: Mise à jour de la destination...");
//            createdDestination.setDescription("La plus grande ville du Maroc - Updated");
//            Destination updatedDestination = destinationDAO.update(createdDestination);
//            System.out.println("   ✅ Destination mise à jour : " + updatedDestination.getDescription());
//
//            // READ ALL
//            System.out.println("📖 READ ALL: Lecture de toutes les destinations...");
//            List<Destination> allDestinations = destinationDAO.findAll();
//            System.out.println("   ✅ Nombre de destinations : " + allDestinations.size());
//
//        } catch (Exception e) {
//            System.err.println("   ❌ Erreur lors du test Destination : " + e.getMessage());
//        }
//    }
//
//    // ==================== TESTS FLIGHT ====================
//    private void testFlight() {
//        System.out.println("\n📌 TEST FLIGHT (OFFER)");
//        System.out.println("-".repeat(80));
//
//        try {
//            // CREATE
//            System.out.println("✍️  CREATE: Création d'une offre vol...");
//
//            // Créer une destination pour le vol
//            Destination flightDest = new Destination();
//            flightDest.setCountry("France");
//            flightDest.setCity("Paris");
//            flightDest.setRegion("Île-de-France");
//            flightDest.setDescription("Capitale de la France");
//            Destination createdFlightDest = destinationDAO.create(flightDest);
//
//            // Créer l'offre vol
//            Offer flightOffer = new Offer();
//            flightOffer.setTitle("Vol Casablanca - Paris");
//            flightOffer.setDescription("Vol direct CDG Paris via Royal Air Maroc");
//            flightOffer.setBasePrice(450.00);
//            flightOffer.setDestination(createdFlightDest);
//            flightOffer.setActive(true);
//
//            Offer createdFlightOffer = offerDAO.create(flightOffer);
//
//            // Créer le vol
//            Flight flight = new Flight();
//            flight.setOffer(createdFlightOffer);
//            flight.setAirline("Royal Air Maroc");
//            flight.setFlightNumber("AT123");
//            flight.setDepartureAirport("CMN Casablanca");
//            flight.setArrivalAirport("CDG Paris");
//            flight.setFlightClass(FlightClass.ECONOMY);
//            flight.setDepartureTime(new Date(System.currentTimeMillis() + 86400000)); // +1 jour
//            flight.setArrivalTime(new Date(System.currentTimeMillis() + 86400000 + 14400000)); // +1 jour +4h
//
//            Flight createdFlight = flightDAO.create(flight);
//            testFlightId = createdFlight.getId();
//            System.out.println("   ✅ Vol créé avec ID : " + createdFlight.getId());
//            System.out.println("   ✅ Vol : " + createdFlight.getFlightNumber());
//
//            // READ BY ID
//            System.out.println("📖 READ: Lecture du vol par ID...");
//            Optional<Flight> foundFlight = flightDAO.FindById(testFlightId);
//            if (foundFlight.isPresent()) {
//                System.out.println("   ✅ Vol trouvé : " + foundFlight.get().getFlightNumber());
//                System.out.println("   ✅ Compagnie : " + foundFlight.get().getAirline());
//                System.out.println("   ✅ Classe : " + foundFlight.get().getFlightClass());
//            }
//
//            // READ BY AIRLINE
//            System.out.println("📖 READ: Lecture des vols par compagnie...");
//            List<Flight> flightsByAirline = flightDAO.findByAirline("Royal Air Maroc");
//            System.out.println("   ✅ Nombre de vols Royal Air Maroc : " + flightsByAirline.size());
//
//            // UPDATE
//            System.out.println("✏️  UPDATE: Mise à jour du vol...");
//            createdFlight.setFlightClass(FlightClass.BUSINESS);
//            Flight updatedFlight = flightDAO.update(createdFlight);
//            System.out.println("   ✅ Vol mis à jour. Classe : " + updatedFlight.getFlightClass());
//
//            // READ ALL
//            System.out.println("📖 READ ALL: Lecture de tous les vols...");
//            List<Flight> allFlights = flightDAO.findAll();
//            System.out.println("   ✅ Nombre de vols : " + allFlights.size());
//
//        } catch (Exception e) {
//            System.err.println("   ❌ Erreur lors du test Flight : " + e.getMessage());
//            e.printStackTrace();
//        }
//    }
//
//    // ==================== TESTS HOTEL ====================
//    private void testHotel() {}
//
//    // ==================== TESTS RESERVATION ====================
//    private void testReservation() {
//        System.out.println("\n📌 TEST RESERVATION");
//        System.out.println("-".repeat(80));
//
//        try {
//            // CREATE
//            System.out.println("✍️  CREATE: Création d'une réservation...");
//
//            // Créer un utilisateur pour la réservation
//            User reservationUser = new User();
//            reservationUser.setFirstName("Jean");
//            reservationUser.setLastName("Dupont");
//            reservationUser.setEmail("jean.dupont@example.com");
//            reservationUser.setPasswordHash("hashed_password");
//            reservationUser.setEnabled(true);
//            reservationUser.setCreatedAt(new Date());
//            User createdReservationUser = userDAO.create(reservationUser);
//
//            // Créer une offre
//            Destination reservationDest = new Destination();
//            reservationDest.setCountry("Espagne");
//            reservationDest.setCity("Barcelone");
//            reservationDest.setRegion("Catalogne");
//            reservationDest.setDescription("Capitale de la Catalogne");
//            Destination createdReservationDest = destinationDAO.create(reservationDest);
//
//            Offer reservationOffer = new Offer();
//            reservationOffer.setTitle("Séjour à Barcelone");
//            reservationOffer.setDescription("Séjour touristique à Barcelone");
//            reservationOffer.setBasePrice(800.00);
//            reservationOffer.setDestination(createdReservationDest);
//            reservationOffer.setActive(true);
//            Offer createdReservationOffer = offerDAO.create(reservationOffer);
//
//            // Créer la réservation
//            Reservation reservation = new Reservation();
//            reservation.setUser(createdReservationUser);
//            reservation.setOffer(createdReservationOffer);
//            reservation.setBookingDate(new Date());
//            reservation.setStartDate(new Date(System.currentTimeMillis() + 86400000)); // +1 jour
//            reservation.setEndDate(new Date(System.currentTimeMillis() + 86400000 * 8)); // +8 jours
//            reservation.setNumberOfPersons(2);
//            reservation.setStatus(ReservationStatus.CONFIRMED);
//            reservation.setTotalAmount(1600.00);
//
//            Reservation createdReservation = reservationDAO.create(reservation);
//            testReservationId = createdReservation.getId();
//            System.out.println("   ✅ Réservation créée avec ID : " + createdReservation.getId());
//            System.out.println("   ✅ Statut : " + createdReservation.getStatus());
//            System.out.println("   ✅ Nombre de personnes : " + createdReservation.getNumberOfPersons());
//
//            // READ BY ID
//            System.out.println("📖 READ: Lecture de la réservation par ID...");
//            Optional<Reservation> foundReservation = reservationDAO.FindById(testReservationId);
//            if (foundReservation.isPresent()) {
//                System.out.println("   ✅ Réservation trouvée. Statut : " + foundReservation.get().getStatus());
//            }
//
//            // READ BY USER
//            System.out.println("📖 READ: Lecture des réservations par utilisateur...");
//            List<Reservation> userReservations = reservationDAO.findByUser(createdReservationUser.getId());
//            System.out.println("   ✅ Nombre de réservations de l'utilisateur : " + userReservations.size());
//
//            // UPDATE
//            System.out.println("✏️  UPDATE: Mise à jour de la réservation...");
//            createdReservation.setStatus(ReservationStatus.COMPLETED);
//            Reservation updatedReservation = reservationDAO.update(createdReservation);
//            System.out.println("   ✅ Réservation mise à jour. Statut : " + updatedReservation.getStatus());
//
//            // READ ALL
//            System.out.println("📖 READ ALL: Lecture de toutes les réservations...");
//            List<Reservation> allReservations = reservationDAO.findAll();
//            System.out.println("   ✅ Nombre de réservations : " + allReservations.size());
//
//        } catch (Exception e) {
//            System.err.println("   ❌ Erreur lors du test Reservation : " + e.getMessage());
//            e.printStackTrace();
//        }
//    }

//    // ==================== TESTS PAYMENT ====================
//    private void testPayment() {
//        System.out.println("\n📌 TEST PAYMENT");
//        System.out.println("-".repeat(80));
//
//        try {
//            // CREATE
//            System.out.println("✍️  CREATE: Création d'un paiement...");
//
//            // Créer une réservation pour le paiement
//            User paymentUser = new User();
//            paymentUser.setFirstName("Marie");
//            paymentUser.setLastName("Martin");
//            paymentUser.setEmail("marie.martin@example.com");
//            paymentUser.setPasswordHash("hashed_password");
//            paymentUser.setEnabled(true);
//            paymentUser.setCreatedAt(new Date());
//            User createdPaymentUser = userDAO.create(paymentUser);
//
//            Destination paymentDest = new Destination();
//            paymentDest.setCountry("Italie");
//            paymentDest.setCity("Rome");
//            paymentDest.setRegion("Lazio");
//            paymentDest.setDescription("La ville éternelle");
//            Destination createdPaymentDest = destinationDAO.create(paymentDest);
//
//            Offer paymentOffer = new Offer();
//            paymentOffer.setTitle("Séjour à Rome");
//            paymentOffer.setDescription("Visite touristique de Rome");
//            paymentOffer.setBasePrice(1200.00);
//            paymentOffer.setDestination(createdPaymentDest);
//            paymentOffer.setActive(true);
//            Offer createdPaymentOffer = offerDAO.create(paymentOffer);
//
//            Reservation paymentReservation = new Reservation();
//            paymentReservation.setUser(createdPaymentUser);
//            paymentReservation.setOffer(createdPaymentOffer);
//            paymentReservation.setBookingDate(new Date());
//            paymentReservation.setStartDate(new Date(System.currentTimeMillis() + 86400000));
//            paymentReservation.setEndDate(new Date(System.currentTimeMillis() + 86400000 * 6));
//            paymentReservation.setNumberOfPersons(1);
//            paymentReservation.setStatus(ReservationStatus.CONFIRMED);
//            paymentReservation.setTotalAmount(1200.00);
//            Reservation createdPaymentReservation = reservationDAO.create(paymentReservation);
//
//            // Créer le paiement
//            Payment payment = new Payment();
//            payment.setReservation(createdPaymentReservation);
//            payment.setUser(createdPaymentUser);
//            payment.setAmount(1200.00);
//            payment.setMethod(PaymentMethod.PAYPAL);
//            payment.setStatus(PaymentStatus.COMPLETED);
//            payment.setTransactionId("TXN-" + System.currentTimeMillis());
//            payment.setPaymentDate(new Date());
//
//            Payment createdPayment = paymentDAO.create(payment);
//            
//            payment.complete();
//            testPaymentId = createdPayment.getId();
//            System.out.println("   ✅ Paiement créé avec ID : " + createdPayment.getId());
//            System.out.println("   ✅ Montant : " + createdPayment.getAmount());
//            System.out.println("   ✅ Méthode : " + createdPayment.getMethodName());
//
//            // READ BY ID
//            System.out.println("📖 READ: Lecture du paiement par ID...");
//            Optional<Payment> foundPayment = paymentDAO.FindById(testPaymentId);
//            if (foundPayment.isPresent()) {
//                System.out.println("   ✅ Paiement trouvé. Statut : " + foundPayment.get().getStatus());
//            }
//
//            // UPDATE
//            System.out.println("✏️  UPDATE: Mise à jour du paiement...");
//            createdPayment.setStatus(PaymentStatus.COMPLETED);
//            Payment updatedPayment = paymentDAO.update(createdPayment);
//            System.out.println("   ✅ Paiement mis à jour. Statut : " + updatedPayment.getStatus());
//
//            // READ ALL
//            System.out.println("📖 READ ALL: Lecture de tous les paiements...");
//            List<Payment> allPayments = paymentDAO.findAll();
//            System.out.println("   ✅ Nombre de paiements : " + allPayments.size());
//
//        } catch (Exception e) {
//            System.err.println("   ❌ Erreur lors du test Payment : " + e.getMessage());
//            e.printStackTrace();
//        }
//    }

    // ==================== TESTS REVIEW ====================
//    private void testReview() {
//        System.out.println("\n📌 TEST REVIEW");
//        System.out.println("-".repeat(80));
//
//        try {
//            // CREATE
//            System.out.println("✍️  CREATE: Création d'un avis...");
//
//            // Créer un utilisateur pour l'avis
//            User reviewUser = new User();
//            reviewUser.setFirstName("Pierre");
//            reviewUser.setLastName("Bernard");
//            reviewUser.setEmail("pierre.bernard@example.com");
//            reviewUser.setPasswordHash("hashed_password");
//            reviewUser.setEnabled(true);
//            reviewUser.setCreatedAt(new Date());
//            User createdReviewUser = userDAO.create(reviewUser);
//
//            // Créer une offre
//            Destination reviewDest = new Destination();
//            reviewDest.setCountry("Grèce");
//            reviewDest.setCity("Athènes");
//            reviewDest.setRegion("Attique");
//            reviewDest.setDescription("Berceau de la civilisation");
//            Destination createdReviewDest = destinationDAO.create(reviewDest);
//
//            Offer reviewOffer = new Offer();
//            reviewOffer.setTitle("Découverte d'Athènes");
//            reviewOffer.setDescription("Visite guidée d'Athènes");
//            reviewOffer.setBasePrice(600.00);
//            reviewOffer.setDestination(createdReviewDest);
//            reviewOffer.setActive(true);
//            Offer createdReviewOffer = offerDAO.create(reviewOffer);
//
//            // Créer l'avis
//            Review review = new Review();
//            review.setUser(createdReviewUser);
//            review.setOffer(createdReviewOffer);
//            review.setRating(5);
//            review.setComment("Excellent voyage ! Très recommandé !");
//           
//             
//
//            Review createdReview = reviewDAO.create(review);
//            testReviewId = createdReview.getId();
//            System.out.println("   ✅ Avis créé avec ID : " + createdReview.getId());
//            System.out.println("   ✅ Note : " + createdReview.getRating() + "/5");
//            System.out.println("   ✅ Commentaire : " + createdReview.getComment());
//
//            // READ BY ID
//            System.out.println("📖 READ: Lecture de l'avis par ID...");
//            Optional<Review> foundReview = reviewDAO.FindById(testReviewId);
//            if (foundReview.isPresent()) {
//                System.out.println("   ✅ Avis trouvé. Note : " + foundReview.get().getRating());
//            }
//
//            // UPDATE
//            System.out.println("✏️  UPDATE: Mise à jour de l'avis...");
//            createdReview.setRating(4);
//            createdReview.setComment("Très bon voyage ! Quelques détails à améliorer.");
//            Review updatedReview = reviewDAO.update(createdReview);
//            System.out.println("   ✅ Avis mis à jour. Nouvelle note : " + updatedReview.getRating());
//
//            // READ ALL
//            System.out.println("📖 READ ALL: Lecture de tous les avis...");
//            List<Review> allReviews = reviewDAO.findAll();
//            System.out.println("   ✅ Nombre d'avis : " + allReviews.size());
//
//        } catch (Exception e) {
//            System.err.println("   ❌ Erreur lors du test Review : " + e.getMessage());
//            e.printStackTrace();
//        }
//    }
//
//    // ==================== TESTS RELATIONS ====================
//    private void testRelations() {
//        System.out.println("\n📌 TEST RELATIONS ENTRE ENTITÉS");
//        System.out.println("-".repeat(80));
//
//        try {
//            System.out.println("✅ Vérification des relations User-Reservation...");
//            List<Reservation> userRes = reservationDAO.findByUser(testUserId);
//            System.out.println("   ✅ Nombre de réservations pour l'utilisateur : " + userRes.size());
//
//            System.out.println("✅ Vérification des relations Flight-Airline...");
//            List<Flight> flights = flightDAO.findByAirline("Royal Air Maroc");
//            System.out.println("   ✅ Nombre de vols Royal Air Maroc : " + flights.size());
//
//            System.out.println("✅ Vérification des relations Offer-Destination...");
//            Optional<Destination> dest = destinationDAO.FindById(testDestinationId);
//            if (dest.isPresent()) {
//                System.out.println("   ✅ Destination trouvée avec " + dest.get().getOffers().size() + " offres");
//            }
//
//            System.out.println("✅ Relations vérifiées avec succès !");
//
//        } catch (Exception e) {
//            System.err.println("   ❌ Erreur lors du test des relations : " + e.getMessage());
//            e.printStackTrace();
//        }
    
}
