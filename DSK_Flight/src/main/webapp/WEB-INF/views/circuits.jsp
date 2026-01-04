<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Circuits - VoyageConnect</title>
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
        .circuit-card { background: white; border-radius: 15px; overflow: hidden; box-shadow: 0 5px 20px rgba(0,0,0,0.1); margin-bottom: 25px; }
        .circuit-card:hover { transform: translateY(-10px); box-shadow: 0 15px 40px rgba(0,0,0,0.15); }
        .circuit-image { width: 100%; height: 250px; object-fit: cover; }
        .circuit-content { padding: 20px; }
        .circuit-title { font-size: 22px; font-weight: 700; color: var(--dark-color); margin-bottom: 10px; }
        .circuit-days { color: #64748b; font-size: 14px; margin-bottom: 10px; }
        .circuit-price { font-size: 24px; font-weight: 700; color: var(--primary-color); margin-bottom: 15px; }
        .btn-book { background: var(--gradient-primary); color: white; border: none; padding: 12px 25px; border-radius: 10px; font-weight: 600; transition: all 0.3s ease; }
        .btn-book:hover { transform: translateY(-2px); color: white; }
        .footer { background: var(--dark-color); color: white; padding: 60px 0 30px; }
    </style>
</head>
<body>
      <!-- Header Include -->
    <jsp:include page="/WEB-INF/views/fragments/header.jsp" />



    <section class="hero">
        <div class="container">
            <h1 class="page-title">Nos circuits organisés</h1>
            <p style="font-size: 18px; opacity: 0.9;">Des expériences de voyage complètes et inoubliables</p>
        </div>
    </section>

    <section class="section">
        <div class="container">
            <div class="row">
                <div class="col-lg-4 col-md-6">
                    <div class="circuit-card">
                        <img src="https://images.unsplash.com/photo-1488646953014-85cb44e25828?ixlib=rb-4.0.3&auto=format&fit=crop&w=500&q=60" alt="Circuit" class="circuit-image">
                        <div class="circuit-content">
                            <h4 class="circuit-title">Japon Traditionnel</h4>
                            <p class="circuit-days"><i class="fas fa-calendar-alt"></i> 10 jours • Guide inclus</p>
                            <p style="color: #64748b; margin-bottom: 10px;">Découvrez la beauté du Japon traditionnel avec visite des temples et des jardins zen.</p>
                            <div class="circuit-price">À partir de 1,890€/personne</div>
                            <a href="booking.jsp" class="btn-book"><i class="fas fa-check"></i> S'inscrire</a>
                        </div>
                    </div>
                </div>

                <div class="col-lg-4 col-md-6">
                    <div class="circuit-card">
                        <img src="https://images.unsplash.com/photo-1502602898657-3e91760cbb34?ixlib=rb-4.0.3&auto=format&fit=crop&w=500&q=60" alt="Circuit" class="circuit-image">
                        <div class="circuit-content">
                            <h4 class="circuit-title">Europe Classique</h4>
                            <p class="circuit-days"><i class="fas fa-calendar-alt"></i> 14 jours • Guide inclus</p>
                            <p style="color: #64748b; margin-bottom: 10px;">Explorez les capitales européennes : Paris, Rome, Barcelone et plus...</p>
                            <div class="circuit-price">À partir de 2,490€/personne</div>
                            <a href="booking.jsp" class="btn-book"><i class="fas fa-check"></i> S'inscrire</a>
                        </div>
                    </div>
                </div>

                <div class="col-lg-4 col-md-6">
                    <div class="circuit-card">
                        <img src="https://images.unsplash.com/photo-1539037116277-4db20889f2d4?ixlib=rb-4.0.3&auto=format&fit=crop&w=500&q=60" alt="Circuit" class="circuit-image">
                        <div class="circuit-content">
                            <h4 class="circuit-title">Asie du Sud-Est</h4>
                            <p class="circuit-days"><i class="fas fa-calendar-alt"></i> 12 jours • Guide inclus</p>
                            <p style="color: #64748b; margin-bottom: 10px;">Découvrez les temples, plages et marchés animés de Thaïlande, Cambodge et Vietnam.</p>
                            <div class="circuit-price">À partir de 1,690€/personne</div>
                            <a href="booking.jsp" class="btn-book"><i class="fas fa-check"></i> S'inscrire</a>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </section>

       <!-- Header Include -->
    <jsp:include page="/WEB-INF/views/fragments/footer.jsp" />


    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
