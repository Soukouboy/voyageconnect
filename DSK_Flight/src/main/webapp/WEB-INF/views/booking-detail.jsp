<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Détails de réservation - VoyageConnect</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&family=Playfair+Display:wght@400;500;600;700&display=swap" rel="stylesheet">
    <style>
        :root { --primary-color: #2563eb; --dark-color: #1e293b; --light-color: #f8fafc; --accent-color: #10b981; --gradient-primary: linear-gradient(135deg, #667eea 0%, #764ba2 100%); }
        body { font-family: 'Poppins', sans-serif; background: var(--light-color); }
        .navbar { background: white !important; box-shadow: 0 2px 20px rgba(0,0,0,0.1); }
        .navbar-brand { font-family: 'Playfair Display', serif; font-size: 28px; font-weight: 700; color: var(--primary-color) !important; }
        .hero { background: var(--gradient-primary); color: white; padding: 40px 0; text-align: center; }
        .section { padding: 40px 0; }
        .detail-card { background: white; border-radius: 15px; padding: 30px; box-shadow: 0 5px 20px rgba(0,0,0,0.1); margin-bottom: 25px; }
        .status-badge { display: inline-block; padding: 8px 16px; border-radius: 20px; font-weight: 600; font-size: 14px; }
        .status-confirmed { background: #d4edda; color: #155724; }
        .detail-row { display: flex; justify-content: space-between; padding: 15px 0; border-bottom: 1px solid #e2e8f0; }
        .detail-row:last-child { border-bottom: none; }
        .detail-label { font-weight: 600; color: var(--dark-color); }
        .detail-value { color: #64748b; }
        .btn-action { padding: 10px 20px; border-radius: 8px; font-weight: 600; text-decoration: none; transition: all 0.3s ease; margin-right: 10px; }
        .btn-primary-action { background: var(--primary-color); color: white; }
        .btn-primary-action:hover { transform: translateY(-2px); color: white; }
        .btn-outline-action { border: 1px solid #e2e8f0; color: #64748b; }
        .btn-outline-action:hover { border-color: var(--primary-color); color: var(--primary-color); }
        .footer { background: var(--dark-color); color: white; padding: 40px 0 20px; }
    </style>
</head>
<body>
    <nav class="navbar navbar-expand-lg">
        <div class="container">
            <a class="navbar-brand" href="index.jsp"><i class="fas fa-plane"></i> VoyageConnect</a>
            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav"><span class="navbar-toggler-icon"></span></button>
            <div class="collapse navbar-collapse" id="navbarNav">
                <ul class="navbar-nav ms-auto">
                    <li class="nav-item"><a class="nav-link" href="index.jsp">Accueil</a></li>
                    <li class="nav-item"><a class="nav-link" href="dashboard.jsp">Mon compte</a></li>
                </ul>
            </div>
        </div>
    </nav>

    <section class="hero">
        <div class="container">
            <h1 style="font-family: 'Playfair Display', serif; font-size: 42px; font-weight: 700;">Détails de votre réservation</h1>
        </div>
    </section>

    <section class="section">
        <div class="container">
            <div class="row">
                <div class="col-lg-8">
                    <div class="detail-card">
                        <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px;">
                            <h3 style="color: var(--dark-color); margin: 0;">Réservation #VYG-2024-001234</h3>
                            <span class="status-badge status-confirmed"><i class="fas fa-check-circle"></i> Confirmée</span>
                        </div>

                        <div class="detail-row">
                            <span class="detail-label">Destination</span>
                            <span class="detail-value">Paris, France</span>
                        </div>

                        <div class="detail-row">
                            <span class="detail-label">Date de départ</span>
                            <span class="detail-value">15 janvier 2024</span>
                        </div>

                        <div class="detail-row">
                            <span class="detail-label">Date de retour</span>
                            <span class="detail-value">19 janvier 2024</span>
                        </div>

                        <div class="detail-row">
                            <span class="detail-label">Nombre de nuits</span>
                            <span class="detail-value">4 nuits</span>
                        </div>

                        <div class="detail-row">
                            <span class="detail-label">Nombre de voyageurs</span>
                            <span class="detail-value">2 adultes</span>
                        </div>
                    </div>

                    <div class="detail-card">
                        <h4 style="margin-bottom: 20px; color: var(--dark-color);">Hébergement</h4>

                        <div class="detail-row">
                            <span class="detail-label">Hôtel</span>
                            <span class="detail-value">Hôtel Prestige Paris 5*</span>
                        </div>

                        <div class="detail-row">
                            <span class="detail-label">Chambre</span>
                            <span class="detail-value">Suite déluxe avec vue</span>
                        </div>

                        <div class="detail-row">
                            <span class="detail-label">Adresse</span>
                            <span class="detail-value">123 Champs-Élysées, 75008 Paris</span>
                        </div>

                        <div class="detail-row">
                            <span class="detail-label">Petit-déjeuner</span>
                            <span class="detail-value">Inclus</span>
                        </div>
                    </div>

                    <div class="detail-card">
                        <h4 style="margin-bottom: 20px; color: var(--dark-color);">Passagers</h4>

                        <div style="padding: 15px; background: #f8fafc; border-radius: 10px; margin-bottom: 15px;">
                            <div style="font-weight: 600; color: var(--dark-color); margin-bottom: 5px;">Passager 1</div>
                            <p style="color: #64748b; margin: 0;">Sarah Martin</p>
                        </div>

                        <div style="padding: 15px; background: #f8fafc; border-radius: 10px;">
                            <div style="font-weight: 600; color: var(--dark-color); margin-bottom: 5px;">Passager 2</div>
                            <p style="color: #64748b; margin: 0;">Jean Martin</p>
                        </div>
                    </div>

                    <div style="margin-top: 25px;">
                        <a href="dashboard.jsp" class="btn-action btn-primary-action"><i class="fas fa-arrow-left"></i> Retour au compte</a>
                        <a href="#" class="btn-action btn-outline-action"><i class="fas fa-print"></i> Imprimer</a>
                        <a href="#" class="btn-action btn-outline-action"><i class="fas fa-download"></i> Télécharger</a>
                    </div>
                </div>

                <div class="col-lg-4">
                    <div class="detail-card">
                        <h4 style="margin-bottom: 20px; color: var(--dark-color);">Récapitulatif du prix</h4>

                        <div class="detail-row">
                            <span>Hébergement (4 nuits)</span>
                            <span>996€</span>
                        </div>

                        <div class="detail-row">
                            <span>Transport</span>
                            <span>450€</span>
                        </div>

                        <div class="detail-row">
                            <span>Assurance</span>
                            <span>89€</span>
                        </div>

                        <div style="display: flex; justify-content: space-between; padding: 15px 0; border-top: 2px solid #e2e8f0; border-bottom: 2px solid #e2e8f0; font-weight: 700; color: var(--primary-color); font-size: 18px;">
                            <span>Total payé</span>
                            <span>1,535€</span>
                        </div>

                        <div class="detail-row">
                            <span>Statut du paiement</span>
                            <span style="color: var(--accent-color); font-weight: 600;"><i class="fas fa-check-circle"></i> Payé</span>
                        </div>
                    </div>

                    <div class="detail-card">
                        <h5 style="margin-bottom: 15px; color: var(--dark-color);">Besoin d'aide ?</h5>
                        <p style="color: #64748b; font-size: 14px; margin-bottom: 15px;">Contactez notre équipe de support pour toute question.</p>
                        <a href="contact.jsp" style="display: block; text-align: center; padding: 10px; background: #f8fafc; color: var(--primary-color); text-decoration: none; border-radius: 8px; font-weight: 600;">
                            <i class="fas fa-headset"></i> Contacter le support
                        </a>
                    </div>
                </div>
            </div>
        </div>
    </section>

    <footer class="footer">
        <div class="container">
            <p>&copy; 2024 VoyageConnect. Tous droits réservés.</p>
        </div>
    </footer>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
