<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Hôtels - VoyageConnect</title>

    <!-- CSS externes -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&family=Playfair+Display:wght@400;500;600;700&display=swap" rel="stylesheet">

    <!-- Variables + base -->
    <style>
        :root {
            --primary-color: #2563eb;
            --secondary-color: #f59e0b;
            --accent-color: #10b981;
            --dark-color: #1e293b;
            --light-color: #f8fafc;
            --text-color: #334155;
            --gradient-primary: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
        }
        body {
            font-family: 'Poppins', sans-serif;
            color: var(--text-color);
            background: var(--light-color);
        }
        .navbar { background: white !important; box-shadow: 0 2px 20px rgba(0,0,0,.1); }
        .navbar-brand { font-family: 'Playfair Display', serif; font-size: 28px; font-weight: 700; color: var(--primary-color) !important; }

        /* HERO */
        .hero { background: var(--gradient-primary); color: white; padding: 60px 0; text-align: center; }
        .page-title { font-family: 'Playfair Display', serif; font-size: 48px; font-weight: 700; }

        /* CARTES HÔTELS */
        .hotel-card {
            background: white;
            border-radius: 15px;
            overflow: hidden;
            box-shadow: 0 5px 20px rgba(0,0,0,.1);
            margin-bottom: 25px;
            transition: all .3s ease;
        }
        .hotel-card:hover { transform: translateY(-10px); box-shadow: 0 15px 40px rgba(0,0,0,.15); }
        .hotel-image { width: 100%; height: 250px; object-fit: cover; }
        .hotel-content { padding: 20px; }
        .hotel-name { font-size: 22px; font-weight: 700; color: var(--dark-color); margin-bottom: 10px; }
        .hotel-location { color: #64748b; margin-bottom: 8px; font-size: 14px; }
        .hotel-rating { color: #fbbf24; margin-bottom: 10px; font-size: 14px; }
        .hotel-price { font-size: 24px; font-weight: 700; color: var(--primary-color); margin-bottom: 15px; }
        .btn-book { background: var(--gradient-primary); color: white; border: none; padding: 12px 25px; border-radius: 10px; font-weight: 600; transition: all .3s ease; }
        .btn-book:hover { transform: translateY(-2px); color: white; }

        /* FOOTER */
        .footer { background: var(--dark-color); color: white; padding: 60px 0 30px; }
    </style>
</head>
<body>

<!-- Header -->
<jsp:include page="fragments/header.jsp" />

<!-- HERO -->
<section class="hero">
    <div class="container">
        <h1 class="page-title">Trouvez votre hôtel idéal</h1>
        <p class="mb-0" style="font-size: 18px; opacity: .9;">Séjournez dans les meilleurs hôtels du monde</p>
    </div>
</section>

<!-- LISTE DES HÔTELS -->
<section class="section">
    <div class="container">
        <div class="row">
            <c:forEach var="h" items="${hotels}">
                <div class="col-lg-4 col-md-6 mb-4">
                    <%-- carte cliquable entière --%>
                    <a href="booking?offerId=${h.id}" class="text-decoration-none text-reset">
                        <div class="hotel-card h-100">
                            <img src="${not empty h.imageUrl ? h.imageUrl : 'https://images.unsplash.com/photo-1631049307264-da0ec9d70304?ixlib=rb-4.0.3&auto=format&fit=crop&w=500&q=60'}"
                                 alt="${h.hotelName}" class="hotel-image">
                            <div class="hotel-content d-flex flex-column">
                                <h4 class="hotel-name">${h.hotelName}</h4>
                                <div class="hotel-location">
                                    <i class="fa-solid fa-location-dot me-1"></i>
                                    ${h.destination.city}, ${h.destination.country}
                                </div>

                                <%-- note moyenne + nombre d'avis --%>
                                <div class="hotel-rating">
                                    <c:forEach begin="1" end="5" var="i">
                                   <%--   <!--  -->   <i class="fa-star ${i <= h.averageRating ? 'fas' : 'far'}"></i> --%>
                                    </c:forEach>
                               <%--      <fmt:formatNumber value="${h.averageRating}" maxFractionDigits="1"/> (${h.reviewCount} avis) --%>
                                
                                </div>

                                <div class="hotel-price mt-auto">
                                    À partir de <fmt:formatNumber value="${h.basePrice}" maxFractionDigits="0"/>€ / nuit
                                </div>

                                <button class="btn-book mt-2 align-self-start">
                                    <i class="fas fa-check me-2"></i>Réserver
                                </button>
                            </div>
                        </div>
                    </a>
                </div>
            </c:forEach>
        </div>
        
        
        
    </div>
</section>

<!-- Footer -->
<jsp:include page="fragments/footer.jsp" />

<!-- JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>