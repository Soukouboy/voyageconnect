<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Hôtels - VoyageConnect</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&family=Playfair+Display:wght@400;500;600;700&display=swap" rel="stylesheet">
    <style>
        :root { --primary-color: #2563eb; --secondary-color: #f59e0b; --accent-color: #10b981; --dark-color: #1e293b; --light-color: #f8fafc; --text-color: #334155; --gradient-primary: linear-gradient(135deg, #667eea 0%, #764ba2 100%); }
        body { font-family: 'Poppins', sans-serif; color: var(--text-color); background: var(--light-color); }
        .navbar { background: white !important; box-shadow: 0 2px 20px rgba(0,0,0,0.1); }
        .navbar-brand { font-family: 'Playfair Display', serif; font-size: 28px; font-weight: 700; color: var(--primary-color) !important; }
        .hero { background: var(--gradient-primary); color: white; padding: 60px 0; text-align: center; }
        .page-title { font-family: 'Playfair Display', serif; font-size: 48px; font-weight: 700; }
        .section { padding: 60px 0; }
        .hotel-card { background: white; border-radius: 15px; overflow: hidden; box-shadow: 0 5px 20px rgba(0,0,0,0.1); margin-bottom: 25px; transition: all 0.3s ease; }
        .hotel-card:hover { transform: translateY(-10px); box-shadow: 0 15px 40px rgba(0,0,0,0.15); }
        .hotel-image { width: 100%; height: 250px; object-fit: cover; }
        .hotel-content { padding: 20px; }
        .hotel-name { font-size: 22px; font-weight: 700; color: var(--dark-color); margin-bottom: 10px; }
        .hotel-rating { color: #fbbf24; margin-bottom: 10px; font-size: 14px; }
        .hotel-price { font-size: 24px; font-weight: 700; color: var(--primary-color); margin-bottom: 15px; }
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
            <h1 class="page-title">Trouvez votre hôtel idéal</h1>
            <p style="font-size: 18px; opacity: 0.9;">Séjournez dans les meilleurs hôtels du monde</p>
        </div>
    </section>

    <section class="section">
        <div class="container">
            <div class="row">
                <div class="col-lg-4 col-md-6">
                    <div class="hotel-card">
                        <img src="https://images.unsplash.com/photo-1631049307264-da0ec9d70304?ixlib=rb-4.0.3&auto=format&fit=crop&w=500&q=60" alt="Hotel" class="hotel-image">
                        <div class="hotel-content">
                            <h4 class="hotel-name">Hôtel Prestige Paris</h4>
                            <div class="hotel-rating"><i class="fas fa-star"></i><i class="fas fa-star"></i><i class="fas fa-star"></i><i class="fas fa-star"></i><i class="fas fa-star"></i> 5.0 (245 avis)</div>
                            <p style="color: #64748b; margin-bottom: 10px;">Paris, France • À proximité de la Tour Eiffel</p>
                            <div class="hotel-price">À partir de 249€/nuit</div>
                            <a href="booking.jsp" class="btn-book"><i class="fas fa-check"></i> Réserver</a>
                        </div>
                    </div>
                </div>

                <div class="col-lg-4 col-md-6">
                    <div class="hotel-card">
                        <img src="https://images.unsplash.com/photo-1631049307264-da0ec9d70304?ixlib=rb-4.0.3&auto=format&fit=crop&w=500&q=60" alt="Hotel" class="hotel-image">
                        <div class="hotel-content">
                            <h4 class="hotel-name">Tokyo Imperial Hotel</h4>
                            <div class="hotel-rating"><i class="fas fa-star"></i><i class="fas fa-star"></i><i class="fas fa-star"></i><i class="fas fa-star"></i><i class="fas fa-star"></i> 4.8 (312 avis)</div>
                            <p style="color: #64748b; margin-bottom: 10px;">Tokyo, Japon • Centre-ville</p>
                            <div class="hotel-price">À partir de 199€/nuit</div>
                            <a href="booking.jsp" class="btn-book"><i class="fas fa-check"></i> Réserver</a>
                        </div>
                    </div>
                </div>

                <div class="col-lg-4 col-md-6">
                    <div class="hotel-card">
                        <img src="https://images.unsplash.com/photo-1631049307264-da0ec9d70304?ixlib=rb-4.0.3&auto=format&fit=crop&w=500&q=60" alt="Hotel" class="hotel-image">
                        <div class="hotel-content">
                            <h4 class="hotel-name">Dubaï Luxury Resort</h4>
                            <div class="hotel-rating"><i class="fas fa-star"></i><i class="fas fa-star"></i><i class="fas fa-star"></i><i class="fas fa-star"></i><i class="fas fa-star-half-alt"></i> 4.9 (528 avis)</div>
                            <p style="color: #64748b; margin-bottom: 10px;">Dubaï, EAU • Bord de mer</p>
                            <div class="hotel-price">À partir de 189€/nuit</div>
                            <a href="booking.jsp" class="btn-book"><i class="fas fa-check"></i> Réserver</a>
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
