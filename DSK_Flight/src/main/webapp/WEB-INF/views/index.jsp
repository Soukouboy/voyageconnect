<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.*" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>VoyageConnect - Votre agence de voyage en ligne</title>
    
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css" rel="stylesheet">
    
    <!-- Google Fonts -->
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&family=Playfair+Display:wght@400;500;600;700&display=swap" rel="stylesheet">
    
    <!-- AOS Animation -->
    <link href="https://unpkg.com/aos@2.3.1/dist/aos.css" rel="stylesheet">
    
    <!-- Splide Carousel -->
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/@splidejs/splide@4.1.4/dist/css/splide.min.css">
    
    <style>
        :root {
            --primary-color: #2563eb;
            --secondary-color: #f59e0b;
            --accent-color: #10b981;
            --dark-color: #1e293b;
            --light-color: #f8fafc;
            --text-color: #334155;
            --gradient-primary: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            --gradient-secondary: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
            --gradient-accent: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
        }

        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: 'Poppins', sans-serif;
            line-height: 1.6;
            color: var(--text-color);
            overflow-x: hidden;
        }

        .navbar {
            background: rgba(255, 255, 255, 0.95) !important;
            backdrop-filter: blur(10px);
            box-shadow: 0 2px 20px rgba(0, 0, 0, 0.1);
            padding: 15px 0;
            transition: all 0.3s ease;
        }

        .navbar-brand {
            font-family: 'Playfair Display', serif;
            font-size: 28px;
            font-weight: 700;
            color: var(--primary-color) !important;
        }

        .navbar-nav .nav-link {
            font-weight: 500;
            margin: 0 10px;
            color: var(--text-color) !important;
            transition: all 0.3s ease;
            position: relative;
        }

        .navbar-nav .nav-link:hover {
            color: var(--primary-color) !important;
        }

        .navbar-nav .nav-link::after {
            content: '';
            position: absolute;
            width: 0;
            height: 2px;
            bottom: -5px;
            left: 50%;
            background: var(--primary-color);
            transition: all 0.3s ease;
            transform: translateX(-50%);
        }

        .navbar-nav .nav-link:hover::after {
            width: 100%;
        }

        .btn-primary {
            background: var(--gradient-primary);
            border: none;
            padding: 12px 30px;
            border-radius: 50px;
            font-weight: 600;
            transition: all 0.3s ease;
            box-shadow: 0 4px 15px rgba(37, 99, 235, 0.3);
        }

        .btn-primary:hover {
            transform: translateY(-2px);
            box-shadow: 0 8px 25px rgba(37, 99, 235, 0.4);
        }

        .btn-outline-primary {
            border: 2px solid var(--primary-color);
            color: var(--primary-color);
            padding: 10px 25px;
            border-radius: 50px;
            font-weight: 600;
            transition: all 0.3s ease;
        }

        .btn-outline-primary:hover {
            background: var(--primary-color);
            color: white;
            transform: translateY(-2px);
        }

        /* Hero Section */
        .hero {
            height: 100vh;
            position: relative;
            overflow: hidden;
            display: flex;
            align-items: center;
        }

        .hero-bg {
            position: absolute;
            top: 0;
            left: 0;
            width: 100%;
            height: 100%;
            z-index: -1;
        }

        .hero-bg::before {
            content: '';
            position: absolute;
            top: 0;
            left: 0;
            width: 100%;
            height: 100%;
            background: linear-gradient(135deg, rgba(16, 185, 129, 0.8), rgba(37, 99, 235, 0.8));
            z-index: 1;
        }

        .hero-content {
            color: white;
            z-index: 2;
            position: relative;
        }

        .hero h1 {
            font-family: 'Playfair Display', serif;
            font-size: 64px;
            font-weight: 700;
            margin-bottom: 20px;
            line-height: 1.2;
        }

        .hero p {
            font-size: 20px;
            margin-bottom: 30px;
            opacity: 0.9;
        }

        .search-container {
            background: white;
            border-radius: 20px;
            padding: 30px;
            box-shadow: 0 20px 60px rgba(0, 0, 0, 0.2);
            margin-top: 40px;
        }

        .search-tabs {
            display: flex;
            margin-bottom: 25px;
            border-bottom: 1px solid #e2e8f0;
        }

        .search-tab {
            padding: 12px 25px;
            background: none;
            border: none;
            font-weight: 600;
            color: #64748b;
            cursor: pointer;
            transition: all 0.3s ease;
            position: relative;
        }

        .search-tab.active {
            color: var(--primary-color);
        }

        .search-tab.active::after {
            content: '';
            position: absolute;
            bottom: -1px;
            left: 0;
            width: 100%;
            height: 3px;
            background: var(--primary-color);
            border-radius: 3px 3px 0 0;
        }

        .form-control, .form-select {
            border: 2px solid #e2e8f0;
            border-radius: 12px;
            padding: 15px 20px;
            font-size: 16px;
            transition: all 0.3s ease;
        }

        .form-control:focus, .form-select:focus {
            border-color: var(--primary-color);
            box-shadow: 0 0 0 0.2rem rgba(37, 99, 235, 0.25);
        }

        /* Popular Destinations */
        .section {
            padding: 100px 0;
        }

        .section-title {
            font-family: 'Playfair Display', serif;
            font-size: 42px;
            font-weight: 600;
            text-align: center;
            margin-bottom: 15px;
            color: var(--dark-color);
        }

        .section-subtitle {
            text-align: center;
            font-size: 18px;
            color: #64748b;
            margin-bottom: 60px;
            max-width: 600px;
            margin-left: auto;
            margin-right: auto;
        }

        .destination-card {
            position: relative;
            border-radius: 20px;
            overflow: hidden;
            margin-bottom: 30px;
            transition: all 0.3s ease;
            cursor: pointer;
            height: 400px;
        }

        .destination-card:hover {
            transform: translateY(-10px);
            box-shadow: 0 20px 60px rgba(0, 0, 0, 0.2);
        }

        .destination-card img {
            width: 100%;
            height: 100%;
            object-fit: cover;
            transition: all 0.3s ease;
        }

        .destination-card:hover img {
            transform: scale(1.1);
        }

        .destination-overlay {
            position: absolute;
            bottom: 0;
            left: 0;
            right: 0;
            background: linear-gradient(transparent, rgba(0, 0, 0, 0.8));
            color: white;
            padding: 30px;
        }

        .destination-overlay h3 {
            font-family: 'Playfair Display', serif;
            font-size: 28px;
            margin-bottom: 8px;
        }

        .destination-overlay p {
            opacity: 0.9;
            margin-bottom: 15px;
        }

        .price-tag {
            background: var(--secondary-color);
            color: white;
            padding: 8px 20px;
            border-radius: 50px;
            font-weight: 600;
            display: inline-block;
        }

        /* Features */
        .features {
            background: var(--light-color);
        }

        .feature-icon {
            width: 80px;
            height: 80px;
            background: var(--gradient-primary);
            border-radius: 20px;
            display: flex;
            align-items: center;
            justify-content: center;
            margin: 0 auto 25px;
            font-size: 32px;
            color: white;
        }

        .feature h3 {
            font-size: 24px;
            font-weight: 600;
            margin-bottom: 15px;
            color: var(--dark-color);
        }

        .feature p {
            color: #64748b;
            line-height: 1.7;
        }

        /* Testimonials */
        .testimonial-card {
            background: white;
            padding: 40px;
            border-radius: 20px;
            box-shadow: 0 10px 40px rgba(0, 0, 0, 0.1);
            margin: 20px;
            text-align: center;
        }

        .testimonial-avatar {
            width: 80px;
            height: 80px;
            border-radius: 50%;
            margin: 0 auto 20px;
            object-fit: cover;
        }

        .testimonial-text {
            font-style: italic;
            font-size: 18px;
            margin-bottom: 20px;
            color: var(--text-color);
        }

        .testimonial-author {
            font-weight: 600;
            color: var(--dark-color);
        }

        .testimonial-role {
            color: #64748b;
            font-size: 14px;
        }

        /* Footer */
        .footer {
            background: var(--dark-color);
            color: white;
            padding: 80px 0 30px;
        }

        .footer-brand {
            font-family: 'Playfair Display', serif;
            font-size: 32px;
            font-weight: 700;
            margin-bottom: 20px;
        }

        .footer p {
            opacity: 0.8;
            line-height: 1.8;
        }

        .footer h5 {
            font-weight: 600;
            margin-bottom: 20px;
            color: white;
        }

        .footer-links {
            list-style: none;
            padding: 0;
        }

        .footer-links li {
            margin-bottom: 12px;
        }

        .footer-links a {
            color: rgba(255, 255, 255, 0.8);
            text-decoration: none;
            transition: all 0.3s ease;
        }

        .footer-links a:hover {
            color: white;
            padding-left: 5px;
        }

        .social-links {
            display: flex;
            gap: 15px;
            margin-top: 20px;
        }

        .social-links a {
            width: 45px;
            height: 45px;
            background: rgba(255, 255, 255, 0.1);
            border-radius: 50%;
            display: flex;
            align-items: center;
            justify-content: center;
            color: white;
            transition: all 0.3s ease;
        }

        .social-links a:hover {
            background: var(--primary-color);
            transform: translateY(-3px);
        }

        .footer-bottom {
            border-top: 1px solid rgba(255, 255, 255, 0.1);
            padding-top: 30px;
            margin-top: 50px;
            text-align: center;
            opacity: 0.7;
        }

        /* Responsive */
        @media (max-width: 768px) {
            .hero h1 {
                font-size: 42px;
            }
            
            .hero p {
                font-size: 18px;
            }
            
            .section-title {
                font-size: 32px;
            }
            
            .search-container {
                padding: 20px;
                margin-top: 20px;
            }
            
            .destination-card {
                height: 300px;
            }
        }

        /* Animations */
        @keyframes fadeInUp {
            from {
                opacity: 0;
                transform: translateY(30px);
            }
            to {
                opacity: 1;
                transform: translateY(0);
            }
        }

        .animate-fadeInUp {
            animation: fadeInUp 0.8s ease-out;
        }

        /* Loading Animation */
        .loader {
            position: fixed;
            top: 0;
            left: 0;
            width: 100%;
            height: 100%;
            background: white;
            display: flex;
            align-items: center;
            justify-content: center;
            z-index: 9999;
            transition: opacity 0.5s ease;
        }

        .loader.hidden {
            opacity: 0;
            pointer-events: none;
        }

        .loader-content {
            text-align: center;
        }

        .loader-spinner {
            width: 60px;
            height: 60px;
            border: 4px solid #f3f3f3;
            border-top: 4px solid var(--primary-color);
            border-radius: 50%;
            animation: spin 1s linear infinite;
            margin: 0 auto 20px;
        }

        @keyframes spin {
            0% { transform: rotate(0deg); }
            100% { transform: rotate(360deg); }
        }
    </style>
</head>
<body>
    <!-- Loader -->
    <div class="loader" id="loader">
        <div class="loader-content">
            <div class="loader-spinner"></div>
            <p>Chargement...</p>
        </div>
    </div>

    <!-- Header Include -->
    <jsp:include page="fragments/header.jsp" />

    <!-- Hero Section -->
    <section class="hero" id="home">
        <div class="hero-bg">
            <img src="https://images.unsplash.com/photo-1488646953014-85cb44e25828?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=1935&q=80" 
                 alt="Voyage" class="w-100 h-100 object-fit-cover">
        </div>
        
        <div class="container">
            <div class="row justify-content-center">
                <div class="col-lg-10 text-center">
                    <div class="hero-content" data-aos="fade-up">
                        <h1>Découvrez le monde avec nous</h1>
                        <p>Réservez vos voyages, vols et hôtels en toute simplicité. Des milliers de destinations vous attendent.</p>
                        
                        <div class="search-container">
                            <div class="search-tabs">
                                <button class="search-tab active" data-tab="vols" name="type" value="VOLS">
                                    <i class="fas fa-plane me-2"></i>Vols
                                </button>
                                <button class="search-tab" data-tab="hotels" name="type" value="HOTELS">
                                    <i class="fas fa-hotel me-2"></i>Hôtels
                                </button>
                                <button class="search-tab" data-tab="circuits" name="type" value="CIRCUIS">
                                    <i class="fas fa-map-marked-alt me-2"></i>Circuits
                                </button>
                            </div>
                              <c:url value="/search" var="link">	 
								</c:url>
                            
                            <form class="row g-3" id="searchForm" method="post" action="${link }">
                                <div class="col-md-4">
                                    <label class="form-label">Destination</label>
                                    <input type="text" class="form-control" name ="destination" required placeholder="Où voulez-vous aller ?">
                                </div>
                                <div class="col-md-3">
                                    <label class="form-label">Date de départ</label>
                                    <input type="date" class="form-control" required name="departure"/>
                                </div>
                                <div class="col-md-3">
                                    <label class="form-label">Date de retour</label>
                                    <input type="date" class="form-control" name="retourdate">
                                </div>
                                <div class="col-md-2">
                                    <label class="form-label">Voyageurs</label>
                                    <select class="form-select" name="voyageurs">
                                        <option value="1">1 adulte</option>
                                        <option value="2">2 adultes</option>
                                        <option value="3">2 adultes, 1 enfant</option>
                                        <option value="4">2 adultes, 2 enfants</option>
                                    </select>
                                </div>
                                <div class="col-12 text-center">
                                    <button type="submit" class="btn btn-primary btn-lg px-5">
                                        <i class="fas fa-search me-2"></i>Rechercher
                                    </button>
                                </div>
                            </form>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </section>

    <!-- Popular Destinations -->
    <section class="section">
        <div class="container">
            <div class="text-center" data-aos="fade-up">
                <h2 class="section-title">Destinations populaires</h2>
                <p class="section-subtitle">Découvrez les endroits les plus prisés par nos voyageurs du monde entier</p>
            </div>
            
        <c:choose>
                <c:when test="${not empty destinations}">
                    <div class="row">
                        <c:forEach var="destination" items="${destinations}" varStatus="status">
                            <div class="col-lg-4 col-md-6" data-aos="fade-up" data-aos-delay="${status.index * 100}">
                                <div class="destination-card" onclick="window.location.href='offers?destination=${destination.id}'">
                                    <img src="${not empty destination.imageUrl ? destination.imageUrl : 'https://images.unsplash.com/photo-1488646953014-85cb44e25828?w=800'}" 
                                         alt="${destination.city}">
                                    <div class="destination-overlay">
                                        <h3>${destination.city}</h3>
                                        <p>${destination.country}</p>
                                        <c:if test="${not empty destination.description}">
                                            <p style="font-size: 14px;">${destination.description}</p>
                                        </c:if>
                                        <span class="price-tag">
                                            <i class="fas fa-map-marker-alt me-1"></i>Explorer
                                        </span>
                                    </div>
                                </div>
                            </div>
                            
                            <%-- Limiter à 6 destinations --%>
                            <c:if test="${status.index >= 5}">
                                <c:set var="end" value="true"/>
                            </c:if>
                            <c:if test="${end}">
                                <c:set var="end" value="false"/>
                                <%-- Sort de la boucle après 6 éléments --%>
                            </c:if>
                        </c:forEach>
                    </div>
                    
                    <div class="text-center mt-5" data-aos="fade-up">
                        <a href="destinations" class="btn btn-outline-primary btn-lg">
                            Voir toutes les destinations <i class="fas fa-arrow-right ms-2"></i>
                        </a>
                    </div>
                </c:when>
                <c:otherwise>
                    <div class="empty-state">
                        <i class="fas fa-globe"></i>
                        <h4>Aucune destination disponible</h4>
                        <p>Les destinations seront bientôt disponibles.</p>
                    </div>
                </c:otherwise>
            </c:choose>
        </div>
    </section>
    
    
    <!-- Features -->
    <section class="section" style="background: var(--light-color);">
        <div class="container">
            <div class="text-center" data-aos="fade-up">
                <h2 class="section-title">Offres du moment</h2>
                <p class="section-subtitle">Profitez de nos meilleures offres pour votre prochain voyage</p>
            </div>
            
            <c:choose>
                <c:when test="${not empty offers}">
                    <div class="row">
                        <c:forEach var="offer" items="${offers}" varStatus="status">
                            <div class="col-lg-4 col-md-6" data-aos="fade-up" data-aos-delay="${status.index * 100}">
                                <div class="offer-card">
                                    <img src="${not empty offer.imageUrl ? offer.imageUrl : 'https://images.unsplash.com/photo-1488646953014-85cb44e25828?w=800'}" 
                                         alt="${offer.title}" class="offer-image">
                                    
                                    <div class="offer-content">
                                        <%-- Type d'offre --%>
                                        <c:choose>
                                            <c:when test="${not empty offer.flight}">
                                                <span class="offer-type vol">
                                                    <i class="fas fa-plane me-1"></i>Vol inclus
                                                </span>
                                            </c:when>
                                            <c:when test="${not empty offer.hotel}">
                                                <span class="offer-type hotel">
                                                    <i class="fas fa-hotel me-1"></i>Hôtel
                                                </span>
                                            </c:when>
                                            <c:when test="${not empty offer.circuit}">
                                                <span class="offer-type circuit">
                                                    <i class="fas fa-map-marked-alt me-1"></i>Circuit
                                                </span>
                                            </c:when>
                                        </c:choose>
                                        
                                        <h4>${offer.title}</h4>
                                        <p>${offer.description}</p>
                                        
                                        <div class="offer-details">
                                            <div class="offer-detail-item">
                                                <i class="fas fa-map-marker-alt"></i>
                                                <span>${offer.destination.city}, ${offer.destination.country}</span>
                                            </div>
                                            
                                            <c:if test="${not empty offer.duration}">
                                                <div class="offer-detail-item">
                                                    <i class="fas fa-clock"></i>
                                                    <span>${offer.duration} jours</span>
                                                </div>
                                            </c:if>
                                            
                                            <c:if test="${not empty offer.hotel}">
                                                <div class="offer-detail-item">
                                                    <i class="fas fa-star"></i>
                                                    <span>${offer.hotel.stars} étoiles</span>
                                                </div>
                                            </c:if>
                                            
                                            <c:if test="${offer.available}">
                                                <div class="offer-detail-item">
                                                    <i class="fas fa-check-circle" style="color: var(--accent-color);"></i>
                                                    <span style="color: var(--accent-color);">Disponible</span>
                                                </div>
                                            </c:if>
                                        </div>
                                        
                                        <div class="offer-price">
                                            <div>
                                                <div class="price">
                                                    <fmt:formatNumber value="${offer.price}" type="currency" currencySymbol="MAD" maxFractionDigits="0"/>
                                                </div>
                                                <div class="price-label">par personne</div>
                                            </div>
                                            <a href="offer-details?id=${offer.id}" class="btn btn-primary">
                                                Réserver
                                            </a>
                                        </div>
                                    </div>
                                </div>
                            </div>
                            
                            <%-- Limiter à 6 offres --%>
                            <c:if test="${status.index >= 5}">
                                <%-- Sortir après 6 éléments --%>
                            </c:if>
                        </c:forEach>
                    </div>
                    
                    <div class="text-center mt-5" data-aos="fade-up">
                        <a href="offers" class="btn btn-outline-primary btn-lg">
                            Voir toutes les offres <i class="fas fa-arrow-right ms-2"></i>
                        </a>
                    </div>
                </c:when>
                <c:otherwise>
                    <div class="empty-state">
                        <i class="fas fa-tag"></i>
                        <h4>Aucune offre disponible</h4>
                        <p>De nouvelles offres seront bientôt disponibles.</p>
                    </div>
                </c:otherwise>
            </c:choose>

 

    <!-- Newsletter -->
    <section class="section" style="background: var(--gradient-primary); color: white;">
        <div class="container">
            <div class="row justify-content-center text-center">
                <div class="col-lg-8" data-aos="fade-up">
                    <h2 style="font-family: 'Playfair Display', serif; font-size: 42px; margin-bottom: 20px;">
                        Ne manquez plus nos offres exclusives
                    </h2>
                    <p style="font-size: 18px; margin-bottom: 40px; opacity: 0.9;">
                        Inscrivez-vous à notre newsletter et recevez les meilleures offres directement dans votre boîte mail
                    </p>
                    
                    <form class="row justify-content-center">
                        <div class="col-md-6">
                            <div class="input-group">
                                <input type="email" class="form-control" placeholder="Votre adresse email" 
                                       style="border: none; padding: 15px 20px; border-radius: 50px 0 0 50px;">
                                <button class="btn btn-warning" type="submit" 
                                        style="border-radius: 0 50px 50px 0; padding: 15px 30px; font-weight: 600;">
                                    S'inscrire
                                </button>
                            </div>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </section>

    <!-- Footer Include -->
    <jsp:include page="fragments/footer.jsp" />

    <!-- Bootstrap JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
    
    <!-- AOS Animation -->
    <script src="https://unpkg.com/aos@2.3.1/dist/aos.js"></script>
    
    <!-- Splide Carousel -->
    <script src="https://cdn.jsdelivr.net/npm/@splidejs/splide@4.1.4/dist/js/splide.min.js"></script>
    
    <script>
        // Loader
        window.addEventListener('load', function() {
            setTimeout(function() {
                document.getElementById('loader').classList.add('hidden');
            }, 300);
        });

        // Initialize AOS
        AOS.init({
            duration: 300,
            once: true,
            offset: 100
        });

        // Navbar scroll effect
        window.addEventListener('scroll', function() {
            const navbar = document.querySelector('.navbar');
            if (window.scrollY > 50) {
                navbar.style.background = 'rgba(255, 255, 255, 0.98)';
                navbar.style.boxShadow = '0 2px 30px rgba(0, 0, 0, 0.15)';
            } else {
                navbar.style.background = 'rgba(255, 255, 255, 0.95)';
                navbar.style.boxShadow = '0 2px 20px rgba(0, 0, 0, 0.1)';
            }
        });

        // Search tabs
        const searchTabs = document.querySelectorAll('.search-tab');
        searchTabs.forEach(tab => {
            tab.addEventListener('click', function() {
                searchTabs.forEach(t => t.classList.remove('active'));
                this.classList.add('active');
            });
        });

        // Testimonial slider
        new Splide('#testimonial-slider', {
            type: 'loop',
            perPage: 1,
            perMove: 1,
            gap: '2rem',
            autoplay: true,
            interval: 5000,
            pauseOnHover: true,
            arrows: false,
            pagination: true,
            breakpoints: {
                768: {
                    perPage: 1,
                }
            }
        }).mount();

        // Smooth scrolling
        document.querySelectorAll('a[href^="#"]').forEach(anchor => {
            anchor.addEventListener('click', function (e) {
                e.preventDefault();
                const target = document.querySelector(this.getAttribute('href'));
                if (target) {
                    target.scrollIntoView({
                        behavior: 'smooth',
                        block: 'start'
                    });
                }
            });
        });


     // au chargement : récupérer le type qui vient de la servlet (si on veux re-sélectionner l’onglet)
        const urlParams = new URLSearchParams(window.location.search);
        const currentType = urlParams.get('type') || 'FLIGHT'; // valeur par défaut

        // marquer l’onglet correspondant
        document.querySelectorAll('.search-tab').forEach(btn => {
            if (btn.value === currentType) {
                btn.classList.add('active');
            } else {
                btn.classList.remove('active');
            }
        });

     
        
        // Search form
        document.getElementById('searchForm').addEventListener('submit', function(e) {
            e.preventDefault();
            // Animation de recherche
            const button = this.querySelector('button[type="submit"]');
            const originalText = button.innerHTML;
            button.innerHTML = '<i class="fas fa-spinner fa-spin me-2"></i>Recherche...';
            button.disabled = true;
            
            setTimeout(function() {
                window.location.href = 'search.jsp';
            }, 1500);
        });

        // Destination cards hover effect
        const destinationCards = document.querySelectorAll('.destination-card');
        destinationCards.forEach(card => {
            card.addEventListener('click', function() {
                window.location.href = 'destination-detail.jsp';
            });
        });
    </script>
</body>
</html>
