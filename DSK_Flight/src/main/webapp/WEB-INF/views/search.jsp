<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Résultats de recherche - VoyageConnect</title>
    
    <!-- CSS Externes -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&family=Playfair+Display:wght@400;500;600;700&display=swap" rel="stylesheet">
    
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
            color: var(--text-color);
            background-color: var(--light-color);
        }

        /* En-tête des résultats */
        .search-results-header {
            background: var(--gradient-primary);
            color: white;
            padding: 60px 0 40px;
            margin-bottom: 40px;
        }

        /* Cards */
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

        .badge-offer {
            font-size: 0.75rem;
            font-weight: 500;
            letter-spacing: 0.5px;
        }

        /* Bouton Réserver */
        .btn-reserve {
            background: var(--gradient-primary);
            color: white;
            border: none;
            padding: 12px 25px;
            border-radius: 10px;
            font-weight: 600;
            text-decoration: none;
            display: inline-block;
            transition: all 0.3s ease;
        }

        .btn-reserve:hover {
            transform: translateY(-2px);
            box-shadow: 0 8px 25px rgba(37, 99, 235, 0.4);
            color: white;
        }

        /* Sidebar filtres */
        .filter-section {
            background: white;
            border-radius: 15px;
            padding: 20px;
            margin-bottom: 30px;
            box-shadow: var(--shadow);
        }
    </style>
</head>
<body>
    <!-- Header -->
    <jsp:include page="fragments/header.jsp" />

    <!-- En-tête -->
    <section class="search-results-header">
        <div class="container">
            <div class="text-center">
                <h1 class="display-5 fw-bold mb-2">
                    <i class="fas fa-search me-3"></i>Résultats de recherche
                </h1>
                <c:if test="${not empty param.destination}">
                    <p class="lead mb-0">
                        Destination : <strong class="text-warning">${param.destination}</strong>
                        <c:if test="${not empty param.type}">
                            | Type : <strong class="text-warning">
                                ${param.type eq 'FLIGHT' ? 'Vols' : 
                                  param.type eq 'HOTEL' ? 'Hôtels' : 
                                  param.type eq 'CIRCUIT' ? 'Circuits' : 'Tous'}
                            </strong>
                        </c:if>
                    </p>
                </c:if>
            </div>
        </div>
    </section>

    <!-- Résultats -->
    <section class="py-5">
        <div class="container">
            <div class="row">
                <!-- Sidebar filtres -->
                <div class="col-lg-3 mb-4">
                    <div class="filter-section">
                        <h5 class="mb-3"><i class="fas fa-filter me-2"></i>Filtrer</h5>
                        
                        <%-- Correction : utilisation correcte de l'URL de recherche --%>
                        <c:url value="/search" var="searchUrl"/>
                        <form method="get" action="${searchUrl}">
                            <%-- Préserve les paramètres de recherche --%>
                            <c:if test="${not empty param.destination}">
                                <input type="hidden" name="destination" value="${param.destination}">
                            </c:if>
                            <c:if test="${not empty param.departure}">
                                <input type="hidden" name="departure" value="${param.departure}">
                            </c:if>
                            
                            <div class="mb-3">
                                <label class="form-label fw-bold">Type d'offre</label>
                                <div class="form-check">
                                    <input class="form-check-input" type="radio" name="type" value="" id="all" ${empty param.type ? 'checked' : ''}>
                                    <label class="form-check-label" for="all">Tous</label>
                                </div>
                                <div class="form-check">
                                    <input class="form-check-input" type="radio" name="type" value="FLIGHT" id="flight" ${param.type eq 'FLIGHT' ? 'checked' : ''}>
                                    <label class="form-check-label" for="flight">Vols</label>
                                </div>
                                <div class="form-check">
                                    <input class="form-check-input" type="radio" name="type" value="HOTEL" id="hotel" ${param.type eq 'HOTEL' ? 'checked' : ''}>
                                    <label class="form-check-label" for="hotel">Hôtels</label>
                                </div>
                                <div class="form-check">
                                    <input class="form-check-input" type="radio" name="type" value="CIRCUIT" id="circuit" ${param.type eq 'CIRCUIT' ? 'checked' : ''}>
                                    <label class="form-check-label" for="circuit">Circuits</label>
                                </div>
                            </div>
                            
                            <button type="submit" class="btn btn-sm btn-primary w-100">
                                <i class="fas fa-sync me-2"></i>Appliquer
                            </button>
                        </form>
                    </div>
                </div>

                <!-- Grille des résultats -->
                <div class="col-lg-9">
                    <div class="d-flex justify-content-between align-items-center mb-4">
                        <c:if test="${not empty offers}">
                            <p class="mb-0 text-muted">
                                <strong>${offers.size()}</strong> offre(s) trouvée(s)
                            </p>
                        </c:if>
                        
                        <a href="${pageContext.request.contextPath}/" class="btn btn-outline-primary btn-sm">
                            <i class="fas fa-arrow-left me-2"></i>Retour à l'accueil
                        </a>
                    </div>

                    <c:choose>
                        <c:when test="${not empty offers}">
                            <div class="row g-4">
                                <c:forEach var="offer" items="${offers}" varStatus="status">
                                    <div class="col-lg-4 col-md-6" data-aos="fade-up" data-aos-delay="${status.index * 100}">
                                        <div class="card offer-card h-100">
                                            <img src="${not empty offer.imageUrl ? offer.imageUrl : 'https://images.unsplash.com/photo-1488646953014-85cb44e25828?w=800'}"
                                                 class="card-img-top offer-img" alt="${offer.title}">
                                            <div class="card-body offer-body d-flex flex-column">
                                                
                                                <!-- Badge type avec icône -->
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
                                                        <i class="fas fa-map-marker-alt me-1"></i>
                                                        ${offer.destination.city}, ${offer.destination.country}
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

                                                <!-- Prix + Bouton Réserver -->
                                                <div class="d-flex align-items-center justify-content-between mt-auto">
                                                    <div>
                                                        <div class="fs-5 fw-bold text-dark">
                                                            <fmt:formatNumber value="${offer.basePrice}" type="currency" currencySymbol="MAD" maxFractionDigits="0"/>
                                                        </div>
                                                        <small class="text-muted">par personne</small>
                                                    </div>
                                                    
                                                    <%-- Bouton Réserver vers /booking --%>
                                                    <a href="${pageContext.request.contextPath}/booking?offerId=${offer.id}" 
                                                       class="btn btn-reserve">
                                                        <i class="fas fa-calendar-check me-2"></i>Réserver
                                                    </a>
                                                </div>
                                            </div>
                                        </div>
                                    </div>
                                </c:forEach>
                            </div>
                        </c:when>
                        <c:otherwise>
                            <div class="text-center py-5">
                                <i class="fas fa-search fa-3x text-muted mb-3"></i>
                                <h5 class="text-muted">Aucune offre ne correspond à votre recherche</h5>
                                <p class="text-muted">Essayez avec d'autres critères ou moins de filtres</p>
                                <a href="${pageContext.request.contextPath}/" class="btn btn-primary mt-3">
                                    <i class="fas fa-home me-2"></i>Retour à l'accueil
                                </a>
                            </div>
                        </c:otherwise>
                    </c:choose>
                </div>
            </div>
        </div>
    </section>

    <!-- Footer -->
    <jsp:include page="fragments/footer.jsp" />

    <!-- Scripts -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
    <script src="https://unpkg.com/aos@2.3.1/dist/aos.js"></script>
    
    <script>
        AOS.init({ duration: 300, once: true });
    </script>
</body>
</html>