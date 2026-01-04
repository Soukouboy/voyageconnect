<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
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
    
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
    <!-- Include Header -->
    <jsp:include page="/WEB-INF/views/fragments/header.jsp">
        <jsp:param name="activePage" value="home" />
    </jsp:include>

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
                        <p>Réservez vos voyages, vols et hôtels en toute simplicité. 
                           <c:if test="${not empty totalOffers}">
                               Plus de <strong>${totalOffers}</strong> destinations vous attendent.
                           </c:if>
                        </p>
                        
                        <!-- Search Form -->
                        <div class="search-container">
                            <div class="search-tabs">
                                <button class="search-tab active" data-tab="vols">
                                    <i class="fas fa-plane me-2"></i>Vols
                                </button>
                                <button class="search-tab" data-tab="hotels">
                                    <i class="fas fa-hotel me-2"></i>Hôtels
                                </button>
                                <button class="search-tab" data-tab="circuits">
                                    <i class="fas fa-map-marked-alt me-2"></i>Circuits
                                </button>
                            </div>
                            
                            <form action="${pageContext.request.contextPath}/search" method="GET" class="row g-3" id="searchForm">
                                <input type="hidden" name="type" id="searchType" value="vols">
                                
                                <div class="col-md-4">
                                    <label class="form-label">Destination</label>
                                    <input type="text" name="destination" class="form-control" placeholder="Où voulez-vous aller ?" required>
                                </div>
                                <div class="col-md-3">
                                    <label class="form-label">Date de départ</label>
                                    <input type="date" name="startDate" class="form-control" required>
                                </div>
                                <div class="col-md-3">
                                    <label class="form-label">Date de retour</label>
                                    <input type="date" name="endDate" class="form-control">
                                </div>
                                <div class="col-md-2">
                                    <label class="form-label">Voyageurs</label>
                                    <select name="persons" class="form-select">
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
            
            <div class="row">
                <c:choose>
                    <c:when test="${not empty popularDestinations}">
                        <c:forEach items="${popularDestinations}" var="destination" varStatus="status">
                            <div class="col-lg-4 col-md-6" data-aos="fade-up" data-aos-delay="${status.index * 100}">
                                <div class="destination-card" onclick="window.location.href='${pageContext.request.contextPath}/destination?id=${destination.id}'">
                                    <img src="${not empty destination.imageUrl ? destination.imageUrl : 'https://via.placeholder.com/400x400?text=' += destination.city}" 
                                         alt="${destination.city}">
                                    <div class="destination-overlay">
                                        <h3>${destination.city}</h3>
                                        <p>${destination.country}</p>
                                        <c:if test="${not empty destination.minPrice}">
                                            <span class="price-tag">À partir de <fmt:formatNumber value="${destination.minPrice}" type="currency" currencySymbol="€"/></span>
                                        </c:if>
                                    </div>
                                </div>
                            </div>
                        </c:forEach>
                    </c:when>
                    <c:otherwise>
                        <div class="col-12 text-center">
                            <p>Aucune destination disponible pour le moment.</p>
                        </div>
                    </c:otherwise>
                </c:choose>
            </div>
            
            <div class="text-center mt-5" data-aos="fade-up">
                <a href="${pageContext.request.contextPath}/destinations" class="btn btn-primary btn-lg">Voir toutes les destinations</a>
            </div>
        </div>
    </section>

    <!-- Recent Offers -->
    <c:if test="${not empty recentOffers}">
        <section class="section" style="background: #f8fafc;">
            <div class="container">
                <div class="text-center" data-aos="fade-up">
                    <h2 class="section-title">Offres récentes</h2>
                    <p class="section-subtitle">Découvrez nos dernières offres ajoutées</p>
                </div>
                
                <div class="row">
                    <c:forEach items="${recentOffers}" var="offer" varStatus="status">
                        <div class="col-lg-4 col-md-6" data-aos="fade-up" data-aos-delay="${status.index * 100}">
                            <div class="offer-card">
                                <div class="offer-image">
                                    <img src="${not empty offer.imageUrl ? offer.imageUrl : 'https://via.placeholder.com/400x300?text=Offer'}" 
                                         alt="${offer.title}">
                                    <c:if test="${offer.active}">
                                        <span class="offer-badge">Disponible</span>
                                    </c:if>
                                </div>
                                <div class="offer-content">
                                    <h4>${offer.title}</h4>
                                    <p class="offer-description">${offer.description}</p>
                                    <div class="offer-footer">
                                        <div class="offer-price">
                                            <span class="price-from">À partir de</span>
                                            <span class="price-value"><fmt:formatNumber value="${offer.basePrice}" type="currency" currencySymbol="€"/></span>
                                        </div>
                                        <a href="${pageContext.request.contextPath}/offer?id=${offer.id}" class="btn btn-sm btn-primary">
                                            Voir détails
                                        </a>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </c:forEach>
                </div>
            </div>
        </section>
    </c:if>

    <!-- Features -->
    <section class="section features">
        <div class="container">
            <div class="text-center" data-aos="fade-up">
                <h2 class="section-title">Pourquoi nous choisir ?</h2>
                <p class="section-subtitle">Des milliers de voyageurs nous font confiance pour leurs réservations</p>
            </div>
            
            <div class="row">
                <div class="col-lg-3 col-md-6" data-aos="fade-up" data-aos-delay="100">
                    <div class="feature text-center">
                        <div class="feature-icon">
                            <i class="fas fa-shield-alt"></i>
                        </div>
                        <h3>Réservation sécurisée</h3>
                        <p>Vos paiements sont protégés par les plus hauts standards de sécurité du marché.</p>
                    </div>
                </div>
                
                <div class="col-lg-3 col-md-6" data-aos="fade-up" data-aos-delay="200">
                    <div class="feature text-center">
                        <div class="feature-icon">
                            <i class="fas fa-headset"></i>
                        </div>
                        <h3>Support 24/7</h3>
                        <p>Notre équipe d'experts est disponible 24h/24 pour vous accompagner.</p>
                    </div>
                </div>
                
                <div class="col-lg-3 col-md-6" data-aos="fade-up" data-aos-delay="300">
                    <div class="feature text-center">
                        <div class="feature-icon">
                            <i class="fas fa-tag"></i>
                        </div>
                        <h3>Meilleurs prix</h3>
                        <p>Nous garantissons les meilleurs prix du marché sur tous nos vols et hôtels.</p>
                    </div>
                </div>
                
                <div class="col-lg-3 col-md-6" data-aos="fade-up" data-aos-delay="400">
                    <div class="feature text-center">
                        <div class="feature-icon">
                            <i class="fas fa-mobile-alt"></i>
                        </div>
                        <h3>Application mobile</h3>
                        <p>Gérez vos réservations où que vous soyez avec notre application intuitive.</p>
                    </div>
                </div>
            </div>
        </div>
    </section>

    <!-- Newsletter -->
    <section class="section newsletter-section">
        <div class="container">
            <div class="row justify-content-center text-center">
                <div class="col-lg-8" data-aos="fade-up">
                    <h2>Ne manquez plus nos offres exclusives</h2>
                    <p>Inscrivez-vous à notre newsletter et recevez les meilleures offres directement dans votre boîte mail</p>
                    
                    <form action="${pageContext.request.contextPath}/newsletter" method="POST" class="row justify-content-center">
                        <div class="col-md-6">
                            <div class="input-group">
                                <input type="email" name="email" class="form-control" placeholder="Votre adresse email" required>
                                <button class="btn btn-warning" type="submit">
                                    S'inscrire
                                </button>
                            </div>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </section>

    <!-- Include Footer -->
    <jsp:include page="/WEB-INF/views/fragments/footer.jsp" />

    <!-- Bootstrap JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
    
    <!-- AOS Animation -->
    <script src="https://unpkg.com/aos@2.3.1/dist/aos.js"></script>
    
    <script>
        // Initialize AOS
        AOS.init({
            duration: 800,
            once: true,
            offset: 100
        });

        // Search tabs
        const searchTabs = document.querySelectorAll('.search-tab');
        const searchTypeInput = document.getElementById('searchType');
        
        searchTabs.forEach(tab => {
            tab.addEventListener('click', function() {
                searchTabs.forEach(t => t.classList.remove('active'));
                this.classList.add('active');
                searchTypeInput.value = this.dataset.tab;
            });
        });
    </script>
</body>
</html>