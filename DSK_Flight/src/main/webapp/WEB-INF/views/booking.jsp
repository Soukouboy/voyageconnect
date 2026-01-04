<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Réserver - VoyageConnect</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&family=Playfair+Display:wght@400;500;600;700&display=swap" rel="stylesheet">
    <style>
        :root { --primary-color: #2563eb; --dark-color: #1e293b; --light-color: #f8fafc; --gradient-primary: linear-gradient(135deg, #667eea 0%, #764ba2 100%); }
        body { font-family: 'Poppins', sans-serif; background: var(--light-color); }
        .navbar { background: white !important; box-shadow: 0 2px 20px rgba(0,0,0,0.1); }
        .navbar-brand { font-family: 'Playfair Display', serif; font-size: 28px; font-weight: 700; color: var(--primary-color) !important; }
        .hero { background: var(--gradient-primary); color: white; padding: 40px 0; text-align: center; }
        .page-title { font-family: 'Playfair Display', serif; font-size: 42px; font-weight: 700; }
        .section { padding: 40px 0; }
        .form-card { background: white; border-radius: 15px; padding: 30px; box-shadow: 0 5px 20px rgba(0,0,0,0.1); margin-bottom: 25px; }
        .form-label { font-weight: 600; color: var(--dark-color); margin-bottom: 8px; }
        .form-control { border: 2px solid #e2e8f0; border-radius: 10px; padding: 12px 15px; }
        .form-control:focus { border-color: var(--primary-color); box-shadow: 0 0 0 0.2rem rgba(37, 99, 235, 0.25); }
        .price-summary { background: #f8fafc; border-radius: 10px; padding: 20px; margin-bottom: 20px; }
        .price-item { display: flex; justify-content: space-between; margin-bottom: 10px; }
        .total-price { border-top: 2px solid #e2e8f0; padding-top: 10px; font-weight: 700; color: var(--primary-color); }
        .btn-confirm { background: var(--gradient-primary); color: white; border: none; padding: 15px 30px; border-radius: 10px; font-weight: 600; width: 100%; transition: all 0.3s ease; }
        .btn-confirm:hover { transform: translateY(-2px); color: white; }
        .footer { background: var(--dark-color); color: white; padding: 40px 0 20px; }
    </style>
</head>
<body>
    <!-- Header Include -->
    <jsp:include page="fragments/header.jsp" />

    <section class="hero">
        <div class="container">
            <h1 class="page-title">Finaliser votre réservation</h1>
        </div>
    </section>

    <section class="section">
        <div class="container">
            <div class="row">
                <div class="col-lg-8">
                    <div class="form-card">
                        <h3 style="margin-bottom: 25px; color: var(--dark-color);">Informations du voyageur</h3>
                        
                        <div class="row">
                            <div class="col-md-6">
                                <div class="form-group" style="margin-bottom: 20px;">
                                    <label class="form-label">Prénom</label>
                                    <input type="text" class="form-control" placeholder="Votre prénom" required>
                                </div>
                            </div>
                            <div class="col-md-6">
                                <div class="form-group" style="margin-bottom: 20px;">
                                    <label class="form-label">Nom</label>
                                    <input type="text" class="form-control" placeholder="Votre nom" required>
                                </div>
                            </div>
                        </div>

                        <div class="form-group" style="margin-bottom: 20px;">
                            <label class="form-label">Email</label>
                            <input type="email" class="form-control" placeholder="votre@email.com" required>
                        </div>

                        <div class="form-group" style="margin-bottom: 20px;">
                            <label class="form-label">Téléphone</label>
                            <input type="tel" class="form-control" placeholder="+33 6 12 34 56 78" required>
                        </div>

                        <div class="form-group" style="margin-bottom: 20px;">
                            <label class="form-label">Adresse</label>
                            <input type="text" class="form-control" placeholder="Votre adresse" required>
                        </div>

                        <div class="row">
                            <div class="col-md-6">
                                <div class="form-group" style="margin-bottom: 20px;">
                                    <label class="form-label">Ville</label>
                                    <input type="text" class="form-control" placeholder="Ville" required>
                                </div>
                            </div>
                            <div class="col-md-6">
                                <div class="form-group" style="margin-bottom: 20px;">
                                    <label class="form-label">Code postal</label>
                                    <input type="text" class="form-control" placeholder="Code postal" required>
                                </div>
                            </div>
                        </div>
                    </div>

                    <div class="form-card">
                        <h3 style="margin-bottom: 25px; color: var(--dark-color);">Méthode de paiement</h3>
                        
                        <div class="form-group" style="margin-bottom: 20px;">
                            <label class="form-label">Numéro de carte</label>
                            <input type="text" class="form-control" placeholder="1234 5678 9012 3456" required>
                        </div>

                        <div class="row">
                            <div class="col-md-6">
                                <div class="form-group" style="margin-bottom: 20px;">
                                    <label class="form-label">Date d'expiration</label>
                                    <input type="text" class="form-control" placeholder="MM/YY" required>
                                </div>
                            </div>
                            <div class="col-md-6">
                                <div class="form-group" style="margin-bottom: 20px;">
                                    <label class="form-label">CVV</label>
                                    <input type="text" class="form-control" placeholder="123" required>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>

                <div class="col-lg-4">
                    <div class="form-card">
                        <h4 style="margin-bottom: 20px; color: var(--dark-color);">Résumé de la réservation</h4>
                        
                        <div class="price-summary">
                            <div class="price-item">
                                <span>Voyage</span>
                                <span>1,890€</span>
                            </div>
                            <div class="price-item">
                                <span>Hébergement</span>
                                <span>450€</span>
                            </div>
                            <div class="price-item">
                                <span>Assurance</span>
                                <span>75€</span>
                            </div>
                            <div class="price-item total-price">
                                <span>Total</span>
                                <span>2,415€</span>
                            </div>
                        </div>

                        <div class="form-check" style="margin-bottom: 20px;">
                            <input type="checkbox" class="form-check-input" id="terms" required>
                            <label class="form-check-label" for="terms">
                                J'accepte les <a href="#" style="color: var(--primary-color);">conditions générales</a>
                            </label>
                        </div>

                        <button class="btn-confirm">
                            <i class="fas fa-lock me-2"></i>Confirmer la réservation
                        </button>

                        <p style="text-align: center; color: #64748b; font-size: 12px; margin-top: 15px;">
                            Paiement sécurisé par SSL
                        </p>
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
