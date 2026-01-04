package com.voyageconnect.service;

import com.voyageconnect.dao.NotificationDAO;
import com.voyageconnect.dao.UserDAO;
import com.voyageconnect.enums.NotificationStatus;
import com.voyageconnect.enums.NotificationType;
import com.voyageconnect.model.*;

import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Optional;
import java.util.Properties;

/**
 * Service pour gérer les notifications (emails)
 */
public class NotificationService {
    
    private NotificationDAO notificationDAO;
    private UserDAO userDAO;
    
    // Configuration SMTP (à adapter selon ton serveur)
    private static final String SMTP_HOST = "smtp.mail.me.com";
    private static final String SMTP_PORT = "587";
    private static final String SMTP_USERNAME = "soukounadiadie6@icloud.com";
    private static final String SMTP_PASSWORD = "wxqpxutvzbmxwagl";
    private static final String FROM_EMAIL = SMTP_USERNAME;
    private static final String FROM_NAME = "VoyageConnect";
    
 
    public NotificationService() {
        this.notificationDAO = new NotificationDAO();
        this.userDAO = new UserDAO();
    }
    
    // ========================================
    // ENVOI DE NOTIFICATIONS
    // ========================================
    
    /**
     * Envoie un email de bienvenue après inscription
     */
    public void sendWelcomeEmail(User user) {
        String subject = "Bienvenue sur VoyageConnect !";
        String message = buildWelcomeEmailContent(user);
        
        sendNotification(user, null, NotificationType.WELCOME, subject, message);
    }
    
    /**
     * Envoie une confirmation de réservation
     */
    public void sendBookingConfirmation(Reservation reservation) {
        String subject = "Confirmation de réservation - " + reservation.getConfirmationNumber();
        String message = buildBookingConfirmationContent(reservation);
        
        sendNotification(
            reservation.getUser(), 
            reservation, 
            NotificationType.BOOKING_CONFIRMATION, 
            subject, 
            message
        );
    }
    
    /**
     * Envoie une confirmation de paiement
     */
    public void sendPaymentConfirmation(Reservation reservation, Invoice invoice) {
        String subject = "Paiement confirmé - Facture " + invoice.getInvoiceNumber();
        String message = buildPaymentConfirmationContent(reservation, invoice);
        
        sendNotification(
            reservation.getUser(), 
            reservation, 
            NotificationType.PAYMENT_CONFIRMATION, 
            subject, 
            message
        );
    }
    
    /**
     * Envoie un rappel de départ (3 jours avant)
     */
    public void sendDepartureReminder(Reservation reservation) {
        String subject = "Rappel : Votre voyage approche !";
        String message = buildDepartureReminderContent(reservation);
        
        sendNotification(
            reservation.getUser(), 
            reservation, 
            NotificationType.DEPARTURE_REMINDER, 
            subject, 
            message
        );
    }
    
    /**
     * Envoie une demande d'avis après le voyage
     */
    public void sendReviewRequest(Reservation reservation) {
        String subject = "Comment s'est passé votre voyage ?";
        String message = buildReviewRequestContent(reservation);
        
        sendNotification(
            reservation.getUser(), 
            reservation, 
            NotificationType.REVIEW_REQUEST, 
            subject, 
            message
        );
    }
    
    /**
     * Envoie une notification d'annulation
     */
    public void sendCancellationNotification(Reservation reservation) {
        String subject = "Annulation de réservation - " + reservation.getConfirmationNumber();
        String message = buildCancellationContent(reservation);
        
        sendNotification(
            reservation.getUser(), 
            reservation, 
            NotificationType.CANCELLATION, 
            subject, 
            message
        );
    }
    
    /**
     * Envoie une notification de promotion à tous les clients
     */
    public void sendPromotionToAllClients(String promotionTitle, String promotionDescription) {
        List<User> clients = userDAO.findByRole("CLIENT");
        
        String subject = "🎉 Offre spéciale : " + promotionTitle;
        String message = buildPromotionContent(promotionTitle, promotionDescription);
        
        for (User client : clients) {
            sendNotification(client, null, NotificationType.PROMOTION, subject, message);
        }
        
        System.out.println("✅ Promotion envoyée à " + clients.size() + " clients");
    }
    
    /**
     * Envoie une alerte aux administrateurs
     */
    public void sendAdminAlert(String alertSubject, String alertMessage) {
        List<User> admins = userDAO.findByRole("ADMIN");
        
        for (User admin : admins) {
            sendNotification(admin, null, NotificationType.ADMIN_ALERT, alertSubject, alertMessage);
        }
        
        System.out.println("✅ Alerte envoyée à " + admins.size() + " administrateurs");
    }
    
    // ========================================
    // MÉTHODE GÉNÉRIQUE D'ENVOI
    // ========================================
    
    /**
     * Méthode générique pour envoyer une notification
     */
    private void sendNotification(User user, Reservation reservation, NotificationType type, 
                                 String subject, String message) {
        // 1. Créer la notification en base de données
        Notification notification = new Notification();
        notification.setUser(user);
        notification.setReservation(reservation);
        notification.setType(type);
        notification.setSubject(subject);
        notification.setMessage(message);
        notification.setStatus(NotificationStatus.PENDING);
        
        Notification created = notificationDAO.create(notification);
        
        // 2. Envoyer l'email
        boolean emailSent = sendEmail(user.getEmail(),subject, message);
        
        // 3. Mettre à jour le statut
        if (emailSent) {
            created.markAsSent();
            System.out.println("✅ Email envoyé à : " + user.getEmail());
        } else {
            created.markAsFailed();
            System.out.println("❌ Échec d'envoi à : " + user.getEmail());
        }
        
        notificationDAO.update(created);
    }
    
    // ========================================
    // ENVOI D'EMAIL AVEC JAVAMAIL
    // ========================================
    
    /**
     * Envoie un email via SMTP
     */
   public boolean sendEmail(String toEmail, String subject, String body) {
        try {
            // Configuration des propriétés SMTP
            Properties props = new Properties();
            props.put("mail.smtp.auth", "true");
            props.put("mail.smtp.starttls.enable", "true");
            props.put("mail.smtp.host", SMTP_HOST);
            props.put("mail.smtp.port", SMTP_PORT);
            props.put("mail.debug", "true");
            props.put("mail.smtp.ssl.trust", "smtp.mail.me.com");
            
            // Authentification
            Session session = Session.getInstance(props, new Authenticator() {
                @Override
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(SMTP_USERNAME, SMTP_PASSWORD);
                }
            });
            
            // Création du message
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(FROM_EMAIL, FROM_NAME));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail));
            message.setSubject(subject);
            message.setContent(body, "text/html; charset=utf-8");
            
            // Envoi
            Transport.send(message);
            
            return true;
            
        } catch (Exception e) {
            System.err.println("❌ Erreur lors de l'envoi de l'email : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    // ========================================
    // CONSTRUCTION DES CONTENUS D'EMAIL
    // ========================================
    
    private String buildWelcomeEmailContent(User user) {
        return "<html><body>" +
               "<h2>Bienvenue sur VoyageConnect, " + user.getFirstName() + " !</h2>" +
               "<p>Nous sommes ravis de vous compter parmi nous.</p>" +
               "<p>Découvrez nos offres exceptionnelles et réservez votre prochain voyage en quelques clics.</p>" +
               "<p>À bientôt,<br>L'équipe VoyageConnect</p>" +
               "</body></html>";
    }
    
    private String buildBookingConfirmationContent(Reservation reservation) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        
        return "<html><body>" +
               "<h2>Confirmation de réservation</h2>" +
               "<p>Bonjour " + reservation.getUser().getFirstName() + ",</p>" +
               "<p>Votre réservation a bien été enregistrée !</p>" +
               "<ul>" +
               "<li><strong>Numéro de confirmation :</strong> " + reservation.getConfirmationNumber() + "</li>" +
               "<li><strong>Offre :</strong> " + reservation.getOffer().getTitle() + "</li>" +
               "<li><strong>Date de départ :</strong> " + sdf.format(reservation.getStartDate()) + "</li>" +
               "<li><strong>Nombre de personnes :</strong> " + reservation.getNumberOfPersons() + "</li>" +
               "<li><strong>Montant total :</strong> " + reservation.getTotalAmount() + " €</li>" +
               "</ul>" +
               "<p>Veuillez procéder au paiement pour confirmer définitivement votre réservation.</p>" +
               "<p>Cordialement,<br>L'équipe VoyageConnect</p>" +
               "</body></html>";
    }
    
    private String buildPaymentConfirmationContent(Reservation reservation, Invoice invoice) {
        return "<html><body>" +
               "<h2>Paiement confirmé !</h2>" +
               "<p>Bonjour " + reservation.getUser().getFirstName() + ",</p>" +
               "<p>Votre paiement a bien été reçu.</p>" +
               "<p><strong>Numéro de facture :</strong> " + invoice.getInvoiceNumber() + "</p>" +
               "<p>Vous recevrez un rappel quelques jours avant votre départ.</p>" +
               "<p>Bon voyage !<br>L'équipe VoyageConnect</p>" +
               "</body></html>";
    }
    
    private String buildDepartureReminderContent(Reservation reservation) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        
        return "<html><body>" +
               "<h2>Votre voyage approche !</h2>" +
               "<p>Bonjour " + reservation.getUser().getFirstName() + ",</p>" +
               "<p>Nous vous rappelons que votre voyage commence dans 3 jours.</p>" +
               "<p><strong>Date de départ :</strong> " + sdf.format(reservation.getStartDate()) + "</p>" +
               "<p><strong>Destination :</strong> " + reservation.getOffer().getDestination().getFullName() + "</p>" +
               "<p>N'oubliez pas vos documents de voyage !</p>" +
               "<p>Bon voyage !<br>L'équipe VoyageConnect</p>" +
               "</body></html>";
    }
    
    private String buildReviewRequestContent(Reservation reservation) {
        return "<html><body>" +
               "<h2>Comment s'est passé votre voyage ?</h2>" +
               "<p>Bonjour " + reservation.getUser().getFirstName() + ",</p>" +
               "<p>Nous espérons que vous avez passé un excellent séjour !</p>" +
               "<p>Votre avis nous intéresse. Prenez quelques instants pour partager votre expérience.</p>" +
               "<p>Merci et à bientôt !<br>L'équipe VoyageConnect</p>" +
               "</body></html>";
    }
    
    private String buildCancellationContent(Reservation reservation) {
        return "<html><body>" +
               "<h2>Annulation de réservation</h2>" +
               "<p>Bonjour " + reservation.getUser().getFirstName() + ",</p>" +
               "<p>Votre réservation " + reservation.getConfirmationNumber() + " a été annulée.</p>" +
               "<p>Si vous avez des questions, n'hésitez pas à nous contacter.</p>" +
               "<p>Cordialement,<br>L'équipe VoyageConnect</p>" +
               "</body></html>";
    }
    
    private String buildPromotionContent(String title, String description) {
        return "<html><body>" +
               "<h2>🎉 " + title + "</h2>" +
               "<p>" + description + "</p>" +
               "<p>Ne manquez pas cette opportunité !</p>" +
               "<p>À bientôt,<br>L'équipe VoyageConnect</p>" +
               "</body></html>";
    }
    
    // ========================================
    // GESTION DES NOTIFICATIONS
    // ========================================
    
    /**
     * Trouve toutes les notifications d'un utilisateur
     */
    public List<Notification> findByUser(Long userId) {
        return notificationDAO.findByUser(userId);
    }
    
    /**
     * Trouve les notifications non lues d'un utilisateur
     */
    public List<Notification> findUnreadByUser(Long userId) {
        return notificationDAO.findUnreadByUser(userId);
    }
    
    /**
     * Compte les notifications non lues d'un utilisateur
     */
    public long countUnreadByUser(Long userId) {
        return notificationDAO.countUnreadByUser(userId);
    }
    
    /**
     * Marque une notification comme lue
     */
    public void markAsRead(Long notificationId) {
        Optional<Notification> notification = notificationDAO.FindById(notificationId);
        if (notification.isPresent()) {
            Notification n = notification.get();
            n.markAsRead();
            notificationDAO.update(n);
        }
    }
    
    /**
     * Marque toutes les notifications d'un utilisateur comme lues
     */
    public int markAllAsReadByUser(Long userId) {
        return notificationDAO.markAllAsReadByUser(userId);
    }
    
    /**
     * Supprime les anciennes notifications lues
     */
    public int cleanOldNotifications(int days) {
        return notificationDAO.deleteOldReadNotifications(days);
    }
    
    /**
     * Renvoie les notifications en échec
     */
    public void retryFailedNotifications() {
        List<Notification> failedNotifications = notificationDAO.findFailed();
        
        for (Notification notification : failedNotifications) {
            boolean sent = sendEmail(
                notification.getUser().getEmail(),
                notification.getSubject(),
                notification.getMessage()
            );
            
            if (sent) {
                notification.markAsSent();
            }
            
            notificationDAO.update(notification);
        }
        
        System.out.println("✅ " + failedNotifications.size() + " notifications renvoyées");
    }
}