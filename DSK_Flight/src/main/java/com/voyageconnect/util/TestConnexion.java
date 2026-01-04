
package com.voyageconnect.util;

import com.voyageconnect.model.*;
import com.voyageconnect.service.OfferService;
import com.voyageconnect.dao.DestinationDAO;
import com.voyageconnect.enums.FlightClass;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import java.math.BigDecimal;
import java.util.Calendar;
import java.util.Date;
import java.util.List;


public class TestConnexion {

 
		
		
		public static void main(String[] args) {
			 System.out.println("=".repeat(60));
		        System.out.println("DÉMARRAGE DES TESTS - OFFER SERVICE");
		        System.out.println("=".repeat(60) + "\n");
		        
		        try {
		            OfferService offerService = new OfferService();
		            DestinationDAO destinationDAO = new DestinationDAO();
		            
		            // IMPORTANT : Créer et PERSISTER la destination AVANT de créer les offres
		            System.out.println("\n" + "=".repeat(60));
		            System.out.println("ÉTAPE PRÉALABLE: CRÉATION DE LA DESTINATION");
		            System.out.println("=".repeat(60));
		            Destination destination = createAndSaveDestination(destinationDAO);
		            System.out.println("✅ Destination créée et persistée : " + destination.getCity() + " (ID: " + destination.getId() + ")");
		            
		            // TEST 1: Création d'un vol
		            System.out.println("\n" + "=".repeat(60));
		            System.out.println("TEST 1: CRÉATION D'UN VOL");
		            System.out.println("=".repeat(60));
		            Flight flight = createTestFlight(destination);
		            Flight createdFlight = (Flight) offerService.createOffer(flight);
		            offerService.displayOfferDetails(createdFlight.getId());
		            
		            // TEST 2: Création d'un circuit
		            System.out.println("\n" + "=".repeat(60));
		            System.out.println("TEST 2: CRÉATION D'UN CIRCUIT");
		            System.out.println("=".repeat(60));
		            Circuit circuit = createTestCircuit(destination);
		            Circuit createdCircuit = (Circuit) offerService.createOffer(circuit);
		            offerService.displayOfferDetails(createdCircuit.getId());
		            
		            // TEST 3: Création d'un autre vol avec des paramètres différents
		            System.out.println("\n" + "=".repeat(60));
		            System.out.println("TEST 3: CRÉATION D'UN VOL BUSINESS");
		            System.out.println("=".repeat(60));
		            Flight businessFlight = createBusinessFlight(destination);
		            Flight createdBusinessFlight = (Flight) offerService.createOffer(businessFlight);
		            offerService.displayOfferDetails(createdBusinessFlight.getId());
		            
		            // TEST 4: Recherche de toutes les offres actives
		            System.out.println("\n" + "=".repeat(60));
		            System.out.println("TEST 4: RECHERCHE DE TOUTES LES OFFRES ACTIVES");
		            System.out.println("=".repeat(60));
		            List<Offer> allOffers = offerService.findAllActiveOffers();
		            System.out.println("Nombre d'offres actives trouvées: " + allOffers.size());
		            for (Offer offer : allOffers) {
		                System.out.println("  - " + offer.getTitle() + " (" + offer.getClass().getSimpleName() + ") - " + offer.getBasePrice() + " DH");
		            }
		            
		            // TEST 5: Recherche par mot-clé
		            System.out.println("\n" + "=".repeat(60));
		            System.out.println("TEST 5: RECHERCHE PAR MOT-CLÉ (Marrakech)");
		            System.out.println("=".repeat(60));
		            List<Offer> searchResults = offerService.searchOffers("Marrakech");
		            System.out.println("Nombre de résultats: " + searchResults.size());
		            for (Offer offer : searchResults) {
		                System.out.println("  - " + offer.getTitle());
		            }
		            
		            // TEST 6: Recherche par fourchette de prix
		            System.out.println("\n" + "=".repeat(60));
		            System.out.println("TEST 6: RECHERCHE PAR FOURCHETTE DE PRIX (500-2000 DH)");
		            System.out.println("=".repeat(60));
		            List<Offer> priceRangeResults = offerService.findByPriceRange(
		                new BigDecimal("500"), 
		                new BigDecimal("2000")
		            );
		            System.out.println("Nombre de résultats: " + priceRangeResults.size());
		            for (Offer offer : priceRangeResults) {
		                System.out.println("  - " + offer.getTitle() + " - " + offer.getBasePrice() + " DH");
		            }
		            
		            // TEST 7: Mise à jour d'une offre
		            System.out.println("\n" + "=".repeat(60));
		            System.out.println("TEST 7: MISE À JOUR D'UNE OFFRE");
		            System.out.println("=".repeat(60));
		            createdFlight.setDescription("Description mise à jour - Vol confortable vers Marrakech");
		            createdFlight.setBasePrice(1300.0);
		            Flight updatedFlight = (Flight) offerService.updateOffer(createdFlight);
		            offerService.displayOfferDetails(updatedFlight.getId());
		            
		            // TEST 8: Désactivation d'une offre
		            System.out.println("\n" + "=".repeat(60));
		            System.out.println("TEST 8: DÉSACTIVATION D'UNE OFFRE");
		            System.out.println("=".repeat(60));
		            offerService.setOfferActive(createdCircuit.getId(), false);
		            System.out.println("Nombre d'offres actives après désactivation: " + offerService.countActiveOffers());
		            
		            // TEST 9: Ajout de disponibilités
		            System.out.println("\n" + "=".repeat(60));
		            System.out.println("TEST 9: AJOUT DE DISPONIBILITÉS");
		            System.out.println("=".repeat(60));
		            Calendar cal = Calendar.getInstance();
		            cal.add(Calendar.DAY_OF_MONTH, 15);
		            Date futureDate1 = cal.getTime();
		            
		            cal.add(Calendar.DAY_OF_MONTH, 7);
		            Date futureDate2 = cal.getTime();
		            
		            offerService.addAvailability(createdFlight.getId(), futureDate1, 50, 0.0);
		            offerService.addAvailability(createdFlight.getId(), futureDate2, 40, 10.0);
		            
		            List<Availability> availabilities = offerService.getAvailabilities(createdFlight.getId());
		            System.out.println("Nombre de disponibilités pour le vol: " + availabilities.size());
		            
		            // TEST 10: Recherche avancée
		            System.out.println("\n" + "=".repeat(60));
		            System.out.println("TEST 10: RECHERCHE AVANCÉE");
		            System.out.println("=".repeat(60));
		            List<Offer> advancedResults = offerService.advancedSearch(
		                destination.getId(),  // Destination
		                null,                 // Tous les types
		                new BigDecimal("1000"), // Prix min
		                new BigDecimal("5000")  // Prix max
		            );
		            System.out.println("Résultats de recherche avancée: " + advancedResults.size());
		            for (Offer offer : advancedResults) {
		                System.out.println("  - " + offer.getTitle() + " (" + offer.getClass().getSimpleName() + ") - " + offer.getBasePrice() + " DH");
		            }
		            
		            // TEST 11: Statistiques
		            System.out.println("\n" + "=".repeat(60));
		            System.out.println("TEST 11: STATISTIQUES");
		            System.out.println("=".repeat(60));
		            System.out.println("Total d'offres actives: " + offerService.countActiveOffers());
		            System.out.println("Offres pour la destination: " + offerService.countOffersByDestination(destination.getId()));
		            
		            // TEST 12: Suppression d'une offre
		            System.out.println("\n" + "=".repeat(60));
		            System.out.println("TEST 12: SUPPRESSION D'UNE OFFRE");
		            System.out.println("=".repeat(60));
		            boolean deleted = offerService.deleteOffer(createdBusinessFlight.getId());
		            System.out.println("Offre supprimée: " + deleted);
		            System.out.println("Total d'offres actives après suppression: " + offerService.countActiveOffers());
		            
		            System.out.println("\n" + "=".repeat(60));
		            System.out.println("✅ TOUS LES TESTS SONT TERMINÉS AVEC SUCCÈS !");
		            System.out.println("=".repeat(60));
		            
		        } catch (Exception e) {
		            System.err.println("❌ ERREUR LORS DES TESTS: " + e.getMessage());
		            e.printStackTrace();
		        } finally {
		            // Fermer Hibernate
		            JPAUtil.closeEntityManagerFactory();
		        }
		    }
		    
		    /**
		     * Crée ET PERSISTE une destination de test
		     * IMPORTANT : La destination doit être sauvegardée AVANT d'être utilisée dans les offres
		     */
		    private static Destination createAndSaveDestination(DestinationDAO destinationDAO) {
		        Destination destination = new Destination();
		        destination.setCity("Marrakech");
		        destination.setCountry("Maroc");
		        destination.setDescription("La perle du Sud, ville impériale magnifique");
		        destination.setImageUrl("https://www.bing.com/images/search?view=detailV2&ccid=/WDdJJbi&id=0E1AD01306DA1E068232DA66A49DB5B31ED0C83C&thid=OIP._WDdJJbiosJPtDb9s7ZvqgHaFj&mediaurl=https://visitmarrakech.com/wp-content/uploads/2025/07/558981872.jpg&exph=768&expw=1024&q=marrakech&ck=5769B5B660EA750C40D67F16584D459E&idpp=rc&form=rc2idp");
		     //   destination.setActive(true);
		        
		        // PERSISTER la destination en base de données
		        return destinationDAO.create(destination);
		    }
		    
		    /**
		     * Crée un vol de test (classe économique)
		     * ATTENTION : La destination doit être déjà persistée (avoir un ID)
		     */
		    private static Flight createTestFlight(Destination destination) {
		        Calendar cal = Calendar.getInstance();
		        Date departureTime = cal.getTime();
		        
		        cal.add(Calendar.HOUR, 3);
		        Date arrivalTime = cal.getTime();
		        
		        Flight flight = new Flight();
		        flight.setTitle("Vol Paris - Marrakech");
		        flight.setDescription("Vol direct avec Royal Air Maroc en classe économique");
		        flight.setBasePrice(1200.0);
		        flight.setDestination(destination); // Destination déjà persistée
		        flight.setAirline("Royal Air Maroc");
		        flight.setFlightNumber("AT123");
		        flight.setDepartureTime(departureTime);
		        flight.setArrivalTime(arrivalTime);
		        flight.setDepartureAirport("CDG Paris");
		        flight.setArrivalAirport("CMN Casablanca");
		        flight.setFlightClass(FlightClass.ECONOMY);
		        flight.setActive(true);
		        
		        return flight;
		    }
		    
		    /**
		     * Crée un vol Business de test
		     * ATTENTION : La destination doit être déjà persistée (avoir un ID)
		     */
		    private static Flight createBusinessFlight(Destination destination) {
		        Calendar cal = Calendar.getInstance();
		        cal.add(Calendar.DAY_OF_MONTH, 7);
		        Date departureTime = cal.getTime();
		        
		        cal.add(Calendar.HOUR, 4);
		        Date arrivalTime = cal.getTime();
		        
		        Flight flight = new Flight();
		        flight.setTitle("Vol Business Lyon - Marrakech");
		        flight.setDescription("Vol direct en classe Business avec Air France");
		        flight.setBasePrice(2800.0);
		        flight.setDestination(destination); // Destination déjà persistée
		        flight.setAirline("Air France");
		        flight.setFlightNumber("AF456");
		        flight.setDepartureTime(departureTime);
		        flight.setArrivalTime(arrivalTime);
		        flight.setDepartureAirport("LYS Lyon");
		        flight.setArrivalAirport("RAK Marrakech");
		        flight.setFlightClass(FlightClass.BUSINESS);
		        flight.setActive(true);
		        
		        return flight;
		    }
		    
		    /**
		     * Crée un circuit de test
		     * ATTENTION : La destination doit être déjà persistée (avoir un ID)
		     */
		    private static Circuit createTestCircuit(Destination destination) {
		        Circuit circuit = new Circuit();
		        circuit.setTitle("Circuit Impérial du Maroc");
		        circuit.setDescription("Découvrez les 4 villes impériales: Marrakech, Fès, Meknès et Rabat");
		        circuit.setBasePrice(3500.0);
		        circuit.setDestination(destination); // Destination déjà persistée
		        circuit.setDurationDays(7);
		        circuit.setDifficulty("EASY");
		        circuit.setActive(true);
		        
		        // Ajouter des étapes au circuit
		        CircuitStep step1 = new CircuitStep();
		        step1.setDayNumber(1);
		        step1.setLocation("Marrakech");
		        step1.setDescription("Arrivée à Marrakech, visite de la place Jemaa el-Fna");
		        step1.setAccommodation("Riad traditionnel");
		        circuit.addStep(step1);
		        
		        CircuitStep step2 = new CircuitStep();
		        step2.setDayNumber(2);
		        step2.setLocation("Marrakech");
		        step2.setDescription("Visite des jardins Majorelle et de la Koutoubia");
		        step2.setAccommodation("Riad traditionnel");
		        circuit.addStep(step2);
		        
		        CircuitStep step3 = new CircuitStep();
		        step3.setDayNumber(3);
		        step3.setLocation("Fès");
		        step3.setDescription("Route vers Fès, découverte de la médina");
		        step3.setAccommodation("Hôtel 4 étoiles");
		        circuit.addStep(step3);
		        
		        CircuitStep step4 = new CircuitStep();
		        step4.setDayNumber(4);
		        step4.setLocation("Meknès");
		        step4.setDescription("Visite de Meknès et de Volubilis");
		        step4.setAccommodation("Hôtel 3 étoiles");
		        circuit.addStep(step4);
		        
		        CircuitStep step5 = new CircuitStep();
		        step5.setDayNumber(5);
		        step5.setLocation("Rabat");
		        step5.setDescription("Découverte de la capitale: Tour Hassan, Kasbah des Oudayas");
		        step5.setAccommodation("Hôtel 4 étoiles");
		        circuit.addStep(step5);
		        
		        CircuitStep step6 = new CircuitStep();
		        step6.setDayNumber(6);
		        step6.setLocation("Casablanca");
		        step6.setDescription("Visite de la Mosquée Hassan II");
		        step6.setAccommodation("Hôtel 4 étoiles");
		        circuit.addStep(step6);
		        
		        CircuitStep step7 = new CircuitStep();
		        step7.setDayNumber(7);
		        step7.setLocation("Casablanca");
		        step7.setDescription("Temps libre et départ");
		        step7.setAccommodation("Vol retour");
		        circuit.addStep(step7);
		        
		        return circuit;
	    }
		
		
	}
	

