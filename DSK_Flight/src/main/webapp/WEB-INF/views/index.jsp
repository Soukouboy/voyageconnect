<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>VoyageConnect - Votre agence de voyage en ligne</title>
    
    <!-- CSS Externes -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&family=Playfair+Display:wght@400;500;600;700&display=swap" rel="stylesheet">
    <link href="https://unpkg.com/aos@2.3.1/dist/aos.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/@splidejs/splide@4.1.4/dist/css/splide.min.css">
    
    <!-- CSS Interne -->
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
            --glass: rgba(255, 255, 255, 0.75);
            --shadow: 0 8px 32px rgba(0, 0, 0, 0.1);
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

        /* Hero */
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
        }

        .search-container {
            background: var(--glass);
            border-radius: 20px;
            padding: 30px;
            box-shadow: var(--shadow);
            backdrop-filter: blur(10px);
            margin-top: 40px;
        }

        .form-label {
            color: var(--primary-color);
            font-weight: 500;
        }

        .form-control, .form-select {
            border: 2px solid #e2e8f0;
            border-radius: 12px;
            padding: 15px 20px;
            font-size: 16px;
        }

        .form-control:focus, .form-select:focus {
            border-color: var(--primary-color);
            box-shadow: 0 0 0 0.2rem rgba(37, 99, 235, 0.25);
        }

        /* Offres */
        .offer-card {
            background: var(--glass);
            border-radius: 1rem;
            overflow: hidden;
            box-shadow: var(--shadow);
            backdrop-filter: blur(10px);
            transition: 0.3s ease;
            height: 100%;
        }

        .offer-card:hover {
            transform: translateY(-8px);
            box-shadow: 0 12px 40px rgba(0, 0, 0, 0.15);
        }

        .offer-img {
            height: 200px;
            object-fit: cover;
            width: 100%;
        }

        .offer-body {
            padding: 1.5rem;
        }

        .offer-title {
            font-weight: 600;
            font-size: 1.1rem;
        }

        .badge-offer {
            font-size: 0.75rem;
            font-weight: 500;
            letter-spacing: 0.5px;
        }

        .btn-reserve {
            background: var(--gradient-primary);
            color: white;
            border: none;
            padding: 0.55rem 1.25rem;
            border-radius: 0.75rem;
            font-weight: 500;
            text-decoration: none;
            display: inline-block;
            transition: opacity 0.3s;
        }

        .btn-reserve:hover {
            opacity: 0.85;
            color: white;
        }

        /* Radio buttons type offre */
        .btn-outline-primary {
            border-width: 2px;
            font-weight: 500;
            transition: all 0.3s ease;
        }

        .btn-check:checked + .btn-outline-primary {
            background: var(--gradient-primary);
            color: white;
            border-color: transparent;
            box-shadow: 0 4px 15px rgba(102, 126, 234, 0.4);
        }

        .btn-check:not(:checked) + .btn-outline-primary:hover {
            transform: translateY(-2px);
            box-shadow: 0 6px 20px rgba(0, 0, 0, 0.1);
        }
        
        
        /* ===== DESTINATION SECTION - LISIBLE & MODERNE ===== */

.destination-card {
    background: white;
    border-radius: 20px;
    overflow: hidden;
    border: 2px solid rgba(37, 99, 235, 0.15);
    box-shadow: var(--shadow);
    transition: transform 0.3s ease, box-shadow 0.3s ease;
    padding-bottom: 15px;
}

.destination-card:hover {
    transform: translateY(-6px);
    box-shadow: 0 12px 40px rgba(37, 99, 235, 0.20);
}

.destination-card img {
    width: 100%;
    height: 230px;
    object-fit: cover;
}

/* Corps de la carte bien structuré */
.destination-overlay {
    position: relative;
    background: white;
    padding: 20px 24px;
    color: var(--text-color);
    text-align: left;
}

/* Ville en grand */
.destination-overlay h3 {
    font-family: 'Playfair Display', serif;
    font-size: 28px;
    font-weight: 700;
    color: var(--dark-color);
    margin-bottom: 4px;
}

/* Pays lisible */
.destination-overlay p {
    font-size: 17px;
    font-weight: 500;
    color: var(--text-color);
    margin-bottom: 6px;
}

/* Description bien visible */
.destination-overlay p:last-of-type {
    font-size: 15px;
    font-weight: 400;
    color: var(--text-color);
    opacity: 0.85;
    margin-top: 10px;
}

/* Bouton Explorer bien visible */
.price-tag {
    display: inline-block;
    background: var(--gradient-primary);
    color: white;
    padding: 10px 22px;
    border-radius: 12px;
    font-weight: 500;
    font-size: 16px;
    margin-top: 15px;
    transition: opacity 0.3s;
}

.price-tag:hover {
    opacity: 0.85;
    color: white;
}

/* Espacement entre les cartes */
.col-lg-4, .col-md-6 {
    margin-bottom: 30px;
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

    <!-- Header -->
    <jsp:include page="fragments/header.jsp" />

    <!-- Hero Section -->
    <section class="hero" id="home">
        <div class="hero-bg">
            <img src="https://images.unsplash.com/photo-1488646953014-85cb44e25828?w=1935" 
                 alt="Voyage" class="w-100 h-100 object-fit-cover">
        </div>
        
        <div class="container">
            <div class="row justify-content-center">
                <div class="col-lg-10 text-center">
                    <div class="hero-content" data-aos="fade-up">
                        <h1>Découvrez le monde avec nous</h1>
                        <p>Réservez vos voyages, vols et hôtels en toute simplicité</p>
                        
                        <!-- Formulaire de recherche -->
                        <div class="search-container">
                            <c:url value="/search" var="searchUrl"/>
                            <form class="row g-3" method="get" action="${searchUrl}">
                                
                                <!-- Boutons radio type d'offre -->
                                <div class="col-12 mb-3">
                                    <div class="btn-group" role="group">
                                        <input type="radio" class="btn-check" name="type" value="" id="type-all" checked>
                                        <label class="btn btn-outline-primary rounded-start-pill px-4" for="type-all">
                                            <i class="fas fa-globe me-2"></i>Tous
                                        </label>
                                        
                                        <input type="radio" class="btn-check" name="type" value="FLIGHT" id="type-flight">
                                        <label class="btn btn-outline-primary px-4" for="type-flight">
                                            <i class="fas fa-plane me-2"></i>Vols
                                        </label>
                                        
                                        <input type="radio" class="btn-check" name="type" value="HOTEL" id="type-hotel">
                                        <label class="btn btn-outline-primary px-4" for="type-hotel">
                                            <i class="fas fa-hotel me-2"></i>Hôtels
                                        </label>
                                        
                                        <input type="radio" class="btn-check" name="type" value="CIRCUIT" id="type-circuit">
                                        <label class="btn btn-outline-primary rounded-end-pill px-4" for="type-circuit">
                                            <i class="fas fa-map-marked-alt me-2"></i>Circuits
                                        </label>
                                    </div>
                                </div>
                                
                                <!-- Champs de recherche -->
                                <div class="col-md-4">
                                    <label class="form-label">Destination</label>
                                    <input type="text" class="form-control" name="destination" placeholder="Où voulez-vous aller ?" required>
                                </div>
                                <div class="col-md-3">
                                    <label class="form-label">Date de départ</label>
                                    <input type="date" class="form-control" name="departure" required>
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
                                
                                <!-- Bouton submit -->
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
    <section class="py-5">
        <div class="container">
            <div class="text-center mb-5" data-aos="fade-up">
                <h2 class="section-title">Destinations populaires</h2>
                <p class="text-muted">Découvrez les endroits les plus prisés par nos voyageurs</p>
            </div>
            
            <c:choose>
                <c:when test="${not empty destinations}">
                    <div class="row">
                        <c:forEach var="destination" items="${destinations}" varStatus="status">
                            <div class="col-lg-4 col-md-6" data-aos="fade-up" data-aos-delay="${status.index * 100}">
                                <div class="destination-card" onclick="window.location.href='booking?destination=${destination.id}'">
                                    <img src="${not empty destination.imageUrl ? destination.imageUrl : 'https://images.unsplash.com/photo-1488646953014-85cb44e25828?w=1935'}" 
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

    <!-- Offres du moment -->
    <section class="py-5 bg-light">
        <div class="container">
            <div class="text-center mb-5" data-aos="fade-up">
                <h2 class="section-title">Offres du moment</h2>
                <p class="text-muted">Profitez de nos meilleures offres pour votre prochain voyage</p>
            </div>

            <c:choose>
                <c:when test="${not empty recentOffers}">
                    <div class="row g-4">
                        <c:forEach var="offer" items="${recentOffers}" varStatus="status" end="5">
                            <div class="col-lg-4 col-md-6" data-aos="fade-up" data-aos-delay="${status.index * 100}">
                                <div class="card offer-card h-100">
                                    <img src="${not empty offer.imageUrl ? offer.imageUrl : 'https://images.unsplash.com/photo-1488646953014-85cb44e25828?w=1935'}"
                                         class="card-img-top offer-img" alt="${offer.title}">
                                    <div class="card-body offer-body d-flex flex-column">
                                        
                                        <!-- Badge type -->
                                        <div class="mb-2">
                                            <c:choose>
                                                <c:when test="${offer.type eq 'Flight'}">
                                                    <span class="badge bg-primary badge-offer">
                                                        <i class="fas fa-plane me-1"></i>Vol
                                                    </span>
                                                </c:when>
                                                <c:when test="${offer.type eq 'Hotel'}">
                                                    <span class="badge bg-danger badge-offer">
                                                        <i class="fas fa-hotel me-1"></i>Hôtel
                                                    </span>
                                                </c:when>
                                                <c:when test="${offer.type eq 'Circuit'}">
                                                    <span class="badge bg-info badge-offer">
                                                        <i class="fas fa-map-marked-alt me-1"></i>Circuit
                                                    </span>
                                                </c:when>
                                            </c:choose>
                                        </div>

                                        <h5 class="offer-title">${offer.title}</h5>
                                        <p class="offer-text flex-grow-1">${offer.description}</p>

                                        <!-- Détails -->
                                        <div class="small text-muted mb-3">
                                            <div class="mb-1">
                                                <i class="fas fa-map-marker-alt me-1"></i>${offer.destination.city}, ${offer.destination.country}
                                            </div>
                                            <c:if test="${offer.type eq 'Circuit' and not empty offer.durationDays}">
                                                <div class="mb-1">
                                                    <i class="fas fa-clock me-1"></i>${offer.durationDays} jours
                                                </div>
                                            </c:if>
                                            <c:if test="${offer.type eq 'Hotel' and not empty offer.stars}">
                                                <div class="mb-1">
                                                    <i class="fas fa-star me-1"></i>${offer.stars} étoiles
                                                </div>
                                            </c:if>
                                            <c:if test="${offer.active}">
                                                <div class="text-success fw-500">
                                                    <i class="fas fa-check-circle me-1"></i>Disponible
                                                </div>
                                            </c:if>
                                        </div>

                                        <!-- Prix + bouton Réserver -->
                                        <div class="d-flex align-items-center justify-content-between mt-auto">
                                            <div>
                                                <div class="fs-5 fw-bold text-dark">
                                                    <fmt:formatNumber value="${offer.basePrice}" type="currency" currencySymbol="MAD" maxFractionDigits="0"/>
                                                </div>
                                                <small class="text-muted">par personne</small>
                                            </div>
                                            <a href="${pageContext.request.contextPath}/booking?offerId=${offer.id}" 
                                               class="btn btn-reserve">
                                                Réserver
                                            </a>
                                        </div>
                                    </div>
                                </div>
                            </div>
                        </c:forEach>
                    </div>

                    <div class="text-center mt-5" data-aos="fade-up">
                        <a href="offers" class="btn btn-outline-primary btn-lg px-4 rounded-pill">
                            Voir toutes les offres <i class="fas fa-arrow-right ms-2"></i>
                        </a>
                    </div>
                </c:when>
                <c:otherwise>
                    <div class="text-center py-5">
                        <i class="fas fa-tag fa-3x text-muted mb-3"></i>
                        <h5 class="text-muted">Aucune offre disponible</h5>
                    </div>
                </c:otherwise>
            </c:choose>
        </div>
    </section>

    <!-- Newsletter -->
    <section class="py-5" style="background: var(--gradient-primary);">
        <div class="container">
            <div class="row justify-content-center text-center text-white">
                <div class="col-lg-8" data-aos="fade-up">
                    <h2 class="mb-3">Ne manquez plus nos offres exclusives</h2>
                    <p class="mb-4">Inscrivez-vous à notre newsletter</p>
                    
                    <form class="row justify-content-center">
                        <div class="col-md-6">
                            <div class="input-group">
                                <input type="email" class="form-control" placeholder="Votre adresse email" 
                                       style="border-radius: 50px 0 0 50px; padding: 15px 20px;">
                                <button class="btn btn-warning" type="submit" 
                                        style="border-radius: 0 50px 50px 0; padding: 15px 30px;">
                                    S'inscrire
                                </button>
                            </div>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </section>

    <!-- Footer -->
    <jsp:include page="fragments/footer.jsp" />

    <!-- Scripts -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
    <script src="https://unpkg.com/aos@2.3.1/dist/aos.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/@splidejs/splide@4.1.4/dist/js/splide.min.js"></script>

    <script>
        // Masquer le loader
        window.addEventListener('load', () => {
            setTimeout(() => document.getElementById('loader').classList.add('hidden'), 300);
        });

        // Initialiser AOS
        AOS.init({ duration: 300, once: true });

        // Navbar scroll
        window.addEventListener('scroll', () => {
            const navbar = document.querySelector('.navbar');
            navbar.style.background = window.scrollY > 50 ? 'rgba(255, 255, 255, 0.98)' : 'rgba(255, 255, 255, 0.95)';
        });
    </script>
</body>
</html>