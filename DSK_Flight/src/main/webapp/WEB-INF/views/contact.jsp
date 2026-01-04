<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Contact - VoyageConnect</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&family=Playfair+Display:wght@400;500;600;700&display=swap" rel="stylesheet">
    <style>
        :root { --primary-color: #2563eb; --dark-color: #1e293b; --light-color: #f8fafc; --gradient-primary: linear-gradient(135deg, #667eea 0%, #764ba2 100%); }
        body { font-family: 'Poppins', sans-serif; background: var(--light-color); }
        .navbar { background: white !important; box-shadow: 0 2px 20px rgba(0,0,0,0.1); }
        .navbar-brand { font-family: 'Playfair Display', serif; font-size: 28px; font-weight: 700; color: var(--primary-color) !important; }
        .hero { background: var(--gradient-primary); color: white; padding: 60px 0; text-align: center; }
        .page-title { font-family: 'Playfair Display', serif; font-size: 48px; font-weight: 700; }
        .section { padding: 60px 0; }
        .contact-card { background: white; border-radius: 15px; padding: 30px; box-shadow: 0 5px 20px rgba(0,0,0,0.1); text-align: center; margin-bottom: 30px; }
        .contact-icon { font-size: 40px; color: var(--primary-color); margin-bottom: 15px; }
        .contact-title { font-size: 20px; font-weight: 700; margin-bottom: 10px; color: var(--dark-color); }
        .form-control { border: 2px solid #e2e8f0; border-radius: 10px; padding: 12px 15px; }
        .form-control:focus { border-color: var(--primary-color); box-shadow: 0 0 0 0.2rem rgba(37, 99, 235, 0.25); }
        .btn-send { background: var(--gradient-primary); color: white; border: none; padding: 15px 30px; border-radius: 10px; font-weight: 600; transition: all 0.3s ease; }
        .btn-send:hover { transform: translateY(-2px); color: white; }
        .footer { background: var(--dark-color); color: white; padding: 60px 0 30px; }
    </style>
</head>
<body>
    <!-- Header Include -->
    <jsp:include page="fragments/header.jsp" />

    <section class="hero">
        <div class="container">
            <h1 class="page-title">Nous contacter</h1>
            <p style="font-size: 18px; opacity: 0.9;">Nous sommes là pour vous aider 24h/24, 7j/7</p>
        </div>
    </section>

    <section class="section">
        <div class="container">
            <div class="row">
                <div class="col-lg-4 col-md-6">
                    <div class="contact-card">
                        <div class="contact-icon"><i class="fas fa-phone"></i></div>
                        <h4 class="contact-title">Téléphone</h4>
                        <p style="color: #64748b;">+33 1 23 45 67 89</p>
                        <p style="color: #64748b; font-size: 14px;">Lun-Ven: 9h-18h<br>Sam-Dim: 10h-17h</p>
                    </div>
                </div>

                <div class="col-lg-4 col-md-6">
                    <div class="contact-card">
                        <div class="contact-icon"><i class="fas fa-envelope"></i></div>
                        <h4 class="contact-title">Email</h4>
                        <p style="color: #64748b;">contact@voyageconnect.com</p>
                        <p style="color: #64748b; font-size: 14px;">Réponse sous 24h</p>
                    </div>
                </div>

                <div class="col-lg-4 col-md-6">
                    <div class="contact-card">
                        <div class="contact-icon"><i class="fas fa-map-marker-alt"></i></div>
                        <h4 class="contact-title">Adresse</h4>
                        <p style="color: #64748b;">123 Rue de Paris<br>75001 Paris, France</p>
                    </div>
                </div>
            </div>

            <div class="row" style="margin-top: 40px;">
                <div class="col-lg-8 offset-lg-2">
                    <div style="background: white; border-radius: 15px; padding: 30px; box-shadow: 0 5px 20px rgba(0,0,0,0.1);">
                        <h3 style="margin-bottom: 25px; color: var(--dark-color);">Envoyez-nous un message</h3>
                        <form>
                            <div class="row">
                                <div class="col-md-6">
                                    <div class="form-group" style="margin-bottom: 20px;">
                                        <label class="form-label">Nom</label>
                                        <input type="text" class="form-control" placeholder="Votre nom" required>
                                    </div>
                                </div>
                                <div class="col-md-6">
                                    <div class="form-group" style="margin-bottom: 20px;">
                                        <label class="form-label">Email</label>
                                        <input type="email" class="form-control" placeholder="Votre email" required>
                                    </div>
                                </div>
                            </div>

                            <div class="form-group" style="margin-bottom: 20px;">
                                <label class="form-label">Sujet</label>
                                <input type="text" class="form-control" placeholder="Sujet de votre message" required>
                            </div>

                            <div class="form-group" style="margin-bottom: 20px;">
                                <label class="form-label">Message</label>
                                <textarea class="form-control" rows="5" placeholder="Votre message" required></textarea>
                            </div>

                            <button type="submit" class="btn-send" style="width: 100%;"><i class="fas fa-paper-plane"></i> Envoyer</button>
                        </form>
                    </div>
                </div>
            </div>
        </div>
    </section>

    <!-- Footer Include -->
    <jsp:include page="fragments/footer.jsp" />

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
