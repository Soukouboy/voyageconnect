package com.voyageconnect.service;

import com.voyageconnect.dao.InvoiceDAO;
import com.voyageconnect.model.Hotel;
import com.voyageconnect.model.Invoice;
import com.voyageconnect.model.Payment;
import com.voyageconnect.model.Reservation;
import com.voyageconnect.model.User;
import com.voyageconnect.model.Offer;
import com.voyageconnect.enums.InvoiceStatus;
import com.voyageconnect.util.JPAUtil;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Optional;

public class InvoiceService {

    private final InvoiceDAO invoiceDAO = new InvoiceDAO();
    private final NotificationService notificationService = new NotificationService();
    private static final double TAX_RATE_MA = 0.20; // 20% TVA Maroc

    /** 
     * Génération automatique d'une facture après paiement réussi
     * et envoi automatique au client par email
     */
    public Invoice generateInvoice(Reservation reservation, User user, Payment payment) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();

            // Re-attacher les entités pour éviter transient errors
            reservation = em.merge(reservation);
            user = em.merge(user);
            payment = em.merge(payment);

            double totalTTC = payment.getAmount();
            double totalHT = totalTTC / (1 + TAX_RATE_MA);
            double tax = totalTTC - totalHT;

            Invoice invoice = new Invoice();
            invoice.setReservation(reservation);
            invoice.setUser(user);
            invoice.setPayment(payment);
            invoice.setTotalAmount(totalTTC);
            invoice.setTaxAmount(tax);
            invoice.setStatus(InvoiceStatus.GENERATED);

            // Générer un numéro unique
            invoice.setInvoiceNumber(buildInvoiceNumber(em));

            // Générer le contenu HTML détaillé de la facture
            String invoiceHtmlContent = generateDetailedInvoiceHTML(invoice, reservation, user, totalHT, tax, totalTTC);
            
            // Simuler la génération du PDF (path)
            String pdfPath = generateInvoicePDF(invoice, invoiceHtmlContent);
            invoice.setPdfUrl(pdfPath);

            em.persist(invoice);
            tx.commit();

            System.out.println("✅ Facture générée : " + invoice.getInvoiceNumber());

            // Envoyer automatiquement la facture par email
            sendInvoiceByEmail(invoice, invoiceHtmlContent, user);

            return invoice;

        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            System.err.println("❌ Erreur lors de la génération de facture !");
            e.printStackTrace();
            throw new RuntimeException("Erreur lors de la génération de facture", e);
        } finally {
            em.close();
        }
    }

    /**
     * Génère le contenu HTML détaillé de la facture avec toutes les informations
     */
    private String generateDetailedInvoiceHTML(Invoice invoice, Reservation reservation, 
                                              User user, double totalHT, double tax, double totalTTC) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        SimpleDateFormat sdfTime = new SimpleDateFormat("dd/MM/yyyy HH:mm");
        Offer offer = reservation.getOffer();
        
        StringBuilder html = new StringBuilder();
        html.append("<!DOCTYPE html>");
        html.append("<html>");
        html.append("<head>");
        html.append("<meta charset='UTF-8'>");
        html.append("<style>");
        html.append("body { font-family: Arial, sans-serif; margin: 20px; color: #333; }");
        html.append(".invoice-header { text-align: center; border-bottom: 3px solid #007bff; padding-bottom: 20px; margin-bottom: 30px; }");
        html.append(".invoice-header h1 { color: #007bff; margin: 0; }");
        html.append(".company-info { text-align: right; margin-bottom: 30px; }");
        html.append(".customer-info { margin-bottom: 30px; }");
        html.append(".info-section { background-color: #f8f9fa; padding: 15px; border-radius: 5px; margin-bottom: 20px; }");
        html.append(".info-section h3 { color: #007bff; margin-top: 0; border-bottom: 2px solid #007bff; padding-bottom: 5px; }");
        html.append(".details-table { width: 100%; border-collapse: collapse; margin-bottom: 20px; }");
        html.append(".details-table th { background-color: #007bff; color: white; padding: 12px; text-align: left; }");
        html.append(".details-table td { padding: 10px; border-bottom: 1px solid #ddd; }");
        html.append(".total-section { text-align: right; margin-top: 30px; }");
        html.append(".total-row { margin: 5px 0; font-size: 16px; }");
        html.append(".total-final { font-size: 20px; font-weight: bold; color: #007bff; margin-top: 10px; padding-top: 10px; border-top: 2px solid #007bff; }");
        html.append(".footer { margin-top: 50px; text-align: center; font-size: 12px; color: #666; border-top: 1px solid #ddd; padding-top: 20px; }");
        html.append(".badge { display: inline-block; padding: 5px 10px; border-radius: 3px; font-size: 12px; font-weight: bold; }");
        html.append(".badge-success { background-color: #28a745; color: white; }");
        html.append("</style>");
        html.append("</head>");
        html.append("<body>");
        
        // En-tête
        html.append("<div class='invoice-header'>");
        html.append("<h1>FACTURE</h1>");
        html.append("<p>N° ").append(invoice.getInvoiceNumber()).append("</p>");
        html.append("<p>Date d'émission : ").append(sdf.format(invoice.getIssueDate())).append("</p>");
        html.append("</div>");
        
        // Informations entreprise
        html.append("<div class='company-info'>");
        html.append("<strong>VoyageConnect</strong><br>");
        html.append("123 Avenue Mohammed V<br>");
        html.append("Casablanca, Maroc<br>");
        html.append("Tél: +212 521-3445566<br>");
        html.append("Email: contact@voyageconnect.ma<br>");
        html.append("RC: 12333 - IF: 65433A - ICE: AB12VDDX");
        html.append("</div>");
        
        // Informations client
        html.append("<div class='customer-info info-section'>");
        html.append("<h3>Informations Client</h3>");
        html.append("<strong>").append(user.getFirstName()).append(" ").append(user.getLastName()).append("</strong><br>");
        html.append("Email: ").append(user.getEmail()).append("<br>");
       
        html.append("</div>");
        
        // Informations réservation
        html.append("<div class='info-section'>");
        html.append("<h3>Détails de la Réservation</h3>");
        html.append("<strong>N° de confirmation:</strong> ").append(reservation.getConfirmationNumber());
        html.append(" <span class='badge badge-success'>CONFIRMÉE</span><br>");
        html.append("<strong>Date de réservation:</strong> ").append(sdfTime.format(reservation.getBookingDate())).append("<br>");
        html.append("<strong>Nombre de personnes:</strong> ").append(reservation.getNumberOfPersons()).append("<br>");
        html.append("<strong>Période:</strong> Du ").append(sdf.format(reservation.getStartDate()))
                   .append(" au ").append(sdf.format(reservation.getEndDate()));
        html.append("</div>");
        
        // Détails de l'offre
        html.append("<div class='info-section'>");
        html.append("<h3>📦 Détails de l'Offre</h3>");
        html.append("<table class='details-table'>");
        html.append("<tr><th>Description</th><th style='text-align: right;'>Prix Unitaire HT</th></tr>");
        
        // Titre de l'offre
        html.append("<tr>");
        html.append("<td><strong>").append(offer.getTitle()).append("</strong><br>");
        html.append("<em>").append(offer.getDescription()).append("</em></td>");
        html.append("<td style='text-align: right;'>").append(String.format("%.2f MAD", totalHT)).append("</td>");
        html.append("</tr>");
        
        // Destination
        html.append("<tr>");
        html.append("<td><strong>🌍 Destination:</strong> ")
                   .append(offer.getDestination().getFullName()).append("</td>");
        html.append("<td></td>");
        html.append("</tr>");
         
        // Informations Hôtel (si disponible)
        if (offer != null) {
            html.append("<tr>");
            html.append("<td colspan='2'>");
            html.append("<strong>🏨 Offres:</strong><br>");
         
            //html.append("• Offres ").append(offer.ge).append("<br>");
          //  html.append("• Adresse: ").append( getHotel.getAddress()).append("<br>");
            //html.append("• Catégorie: ").append("⭐".repeat( getHotel.getStars())).append("<br>");
           
            html.append("</td>");
            html.append("</tr>");
           
        }
        
        
        
        html.append("</table>");
        html.append("</div>");
        
        // Totaux
        html.append("<div class='total-section'>");
        html.append("<div class='total-row'>Total HT: <strong>").append(String.format("%.2f MAD", totalHT)).append("</strong></div>");
        html.append("<div class='total-row'>TVA (20%): <strong>").append(String.format("%.2f MAD", tax)).append("</strong></div>");
        html.append("<div class='total-final'>Total TTC: ").append(String.format("%.2f MAD", totalTTC)).append("</div>");
        html.append("</div>");
        
        // Informations paiement
        html.append("<div class='info-section' style='margin-top: 30px;'>");
        html.append("<h3>💳 Informations de Paiement</h3>");
        html.append("<strong>Statut:</strong> <span class='badge badge-success'>PAYÉ</span><br>");
        html.append("<strong>Mode de paiement:</strong> ").append(invoice.getPayment().getMethod()).append("<br>");
        html.append("<strong>Date du paiement:</strong> ").append(sdfTime.format(invoice.getPayment().getPaymentDate())).append("<br>");
        html.append("<strong>Référence transaction:</strong> ").append(invoice.getPayment().getTransactionId());
        html.append("</div>");
        
        // Pied de page
        html.append("<div class='footer'>");
        html.append("<p>Merci de votre confiance !</p>");
        html.append("<p>Cette facture est générée électroniquement et ne nécessite pas de signature.</p>");
        html.append("<p>VoyageConnect - Votre partenaire voyage de confiance</p>");
        html.append("<p>En cas de question, contactez-nous : contact@voyageconnect.ma</p>");
        html.append("</div>");
        
        html.append("</body>");
        html.append("</html>");
        
        return html.toString();
    }

    /**
     * Simule la génération d'un fichier PDF et retourne le chemin
     * En production, utilisez une bibliothèque comme iText ou Apache PDFBox
     */
    private String generateInvoicePDF(Invoice invoice, String htmlContent) {
        String year = new SimpleDateFormat("yyyy").format(new Date());
        String pdfPath = "/invoices/" + year + "/" + invoice.getInvoiceNumber() + ".pdf";
        
        // TODO: En production, générer un vrai PDF avec iText ou PDFBox
        // Exemple avec iText:
        // Document document = new Document();
        // PdfWriter.getInstance(document, new FileOutputStream(pdfPath));
        // document.open();
        // XMLWorkerHelper.getInstance().parseXHtml(writer, document, new StringReader(htmlContent));
        // document.close();
        
        System.out.println("📄 PDF généré (simulation) : " + pdfPath);
        return pdfPath;
    }

    /**
     * Envoie la facture au client par email
     */
    private void sendInvoiceByEmail(Invoice invoice, String htmlContent, User user) {
        try {
            String subject = "Votre facture VoyageConnect - " + invoice.getInvoiceNumber();
            
            // Construire le message email avec la facture intégrée
            String emailBody = buildInvoiceEmailContent(invoice, user, htmlContent);
            
            // Envoyer l'email via le NotificationService
            boolean sent = notificationService.sendEmail(user.getEmail(), subject, emailBody);
            
            if (sent) {
                invoice.markAsSent();
                invoiceDAO.update(invoice);
                System.out.println("✅ Facture envoyée par email à : " + user.getEmail());
            } else {
                System.err.println("❌ Échec d'envoi de la facture à : " + user.getEmail());
            }
            
        } catch (Exception e) {
            System.err.println("❌ Erreur lors de l'envoi de la facture par email");
            e.printStackTrace();
        }
    }

    /**
     * Construit le contenu de l'email contenant la facture
     */
    private String buildInvoiceEmailContent(Invoice invoice, User user, String invoiceHtml) {
        StringBuilder email = new StringBuilder();
        email.append("<!DOCTYPE html>");
        email.append("<html>");
        email.append("<head><meta charset='UTF-8'></head>");
        email.append("<body style='font-family: Arial, sans-serif;'>");
        
        // Message d'introduction
        email.append("<div style='background-color: #007bff; color: white; padding: 20px; text-align: center;'>");
        email.append("<h1>VoyageConnect</h1>");
        email.append("<p>Votre facture est prête !</p>");
        email.append("</div>");
        
        email.append("<div style='padding: 20px;'>");
        email.append("<p>Bonjour ").append(user.getFirstName()).append(",</p>");
        email.append("<p>Nous vous remercions pour votre réservation.</p>");
        email.append("<p>Veuillez trouver ci-dessous votre facture détaillée pour votre voyage.</p>");
        email.append("</div>");
        
        // Intégrer la facture complète dans l'email
        email.append(invoiceHtml);
        
        // Message de clôture
        email.append("<div style='padding: 20px; background-color: #f8f9fa; margin-top: 30px;'>");
        email.append("<p><strong>Préparez votre voyage :</strong></p>");
        email.append("<ul>");
        email.append("<li>Vérifiez vos documents de voyage (passeport, visa si nécessaire)</li>");
        email.append("<li>Consultez les informations pratiques sur votre destination</li>");
        email.append("<li>Contactez-nous pour toute question : contact@voyageconnect.ma</li>");
        email.append("</ul>");
        email.append("<p>Nous vous souhaitons un excellent voyage !</p>");
        email.append("<p>Cordialement,<br><strong>L'équipe VoyageConnect</strong></p>");
        email.append("</div>");
        
        email.append("</body>");
        email.append("</html>");
        
        return email.toString();
    }

    /**
     * Méthode publique pour renvoyer une facture existante par email
     */
    public void resendInvoiceByEmail(Long invoiceId) {
        Optional<Invoice> optInvoice = invoiceDAO.FindById(invoiceId);
        
        if (optInvoice.isPresent()) {
            Invoice invoice = optInvoice.get();
            Reservation reservation = invoice.getReservation();
            User user = invoice.getUser();
            
            double totalHT = invoice.getAmountExcludingTax();
            double tax = invoice.getTaxAmount();
            double totalTTC = invoice.getTotalAmount();
            
            String htmlContent = generateDetailedInvoiceHTML(invoice, reservation, user, totalHT, tax, totalTTC);
            sendInvoiceByEmail(invoice, htmlContent, user);
        } else {
            System.err.println("❌ Facture introuvable : ID=" + invoiceId);
        }
    }

    // ========================================
    // MÉTHODES CRUD EXISTANTES
    // ========================================

    /** CREATE */
    public Invoice createInvoice(Invoice invoice) {
        return invoiceDAO.create(invoice);
    }

    /** READ: par ID */
    public Optional<Invoice> getInvoice(Long id) {
        return invoiceDAO.FindById(id);
    }

    /** READ: toutes */
    public List<Invoice> getAllInvoices() {
        return invoiceDAO.findAll();
    }

    /** UPDATE */
    public Invoice updateInvoice(Invoice invoice) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Invoice merged = em.merge(invoice);
            tx.commit();
            return merged;
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw new RuntimeException("Erreur lors de la mise à jour de facture", e);
        } finally {
            em.close();
        }
    }

    /** DELETE */
    public void deleteInvoice(Long id) {
        invoiceDAO.delete(id);
        System.out.println("🗑 Facture supprimée ID=" + id);
    }

    /** READ: par user */
    public List<Invoice> getInvoicesByUser(Long userId) {
        return invoiceDAO.findByUser(userId);
    }

    /** READ: par numéro */
    public Optional<Invoice> getByNumber(String number) {
        return invoiceDAO.findByInvoiceNumber(number);
    }

    /** READ: par statut */
    public List<Invoice> getByStatus(InvoiceStatus status) {
        return invoiceDAO.findByStatus(status);
    }

    /** Génération numéro safe avec timestamp */
    private String buildInvoiceNumber(EntityManager em) {
        int year = new Date().getYear() + 1900;
        long seq = (System.currentTimeMillis() % 1_000_000);
        return "INV-" + year + "-" + String.format("%06d", seq);
    }

    /** Génération JSP-friendly : CRUD loader anti-lazy */
    public List<Invoice> getAllInvoicesSafe() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            List<Invoice> list = em.createQuery(
                "SELECT i FROM Invoice i " +
                "JOIN FETCH i.user " +
                "JOIN FETCH i.payment " +
                "JOIN FETCH i.reservation", Invoice.class)
                .getResultList();
            em.getTransaction().commit();
            return list;
        } finally {
            em.close();
        }
    }
}