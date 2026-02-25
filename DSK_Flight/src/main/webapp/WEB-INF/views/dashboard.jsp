<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.*, com.voyageconnect.model.Reservation, com.voyageconnect.enums.ReservationStatus" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Tableau de bord - VoyageConnect</title>
    
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css" rel="stylesheet">
    
    <!-- Google Fonts -->
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&family=Playfair+Display:wght@400;500;600;700&display=swap" rel="stylesheet">
    
    <!-- AOS Animation -->
    <link href="https://unpkg.com/aos@2.3.1/dist/aos.css" rel="stylesheet">
    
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

        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: 'Poppins', sans-serif;
            line-height: 1.6;
            color: var(--text-color);
            background: var(--light-color);
        }

        .navbar {
            background: white !important;
            box-shadow: 0 2px 20px rgba(0, 0, 0, 0.1);
            padding: 15px 0;
        }

        .navbar-brand {
            font-family: 'Playfair Display', serif;
            font-size: 28px;
            font-weight: 700;
            color: var(--primary-color) !important;
        }

        /* Sidebar */
        .sidebar {
            background: white;
            min-height: calc(100vh - 80px);
            padding: 30px 0;
            box-shadow: 2px 0 10px rgba(0, 0, 0, 0.05);
        }

        .sidebar-menu {
            list-style: none;
            padding: 0;
        }

        .sidebar-menu li {
            margin-bottom: 5px;
        }

        .sidebar-menu a {
            display: flex;
            align-items: center;
            padding: 15px 25px;
            color: var(--text-color);
            text-decoration: none;
            transition: all 0.3s ease;
            border-left: 3px solid transparent;
        }

        .sidebar-menu a:hover,
        .sidebar-menu a.active {
            background: rgba(37, 99, 235, 0.05);
            color: var(--primary-color);
            border-left-color: var(--primary-color);
        }

        .sidebar-menu i {
            width: 20px;
            margin-right: 15px;
            font-size: 18px;
        }

        /* Main Content */
        .main-content {
            padding: 40px;
        }

        .page-title {
            font-family: 'Playfair Display', serif;
            font-size: 36px;
            font-weight: 600;
            margin-bottom: 10px;
            color: var(--dark-color);
        }

        .page-subtitle {
            color: #64748b;
            margin-bottom: 40px;
        }

        /* Stats Cards */
        .stats-card {
            background: white;
            border-radius: 15px;
            padding: 30px;
            box-shadow: 0 5px 20px rgba(0, 0, 0, 0.08);
            margin-bottom: 30px;
            transition: all 0.3s ease;
        }

        .stats-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 10px 40px rgba(0, 0, 0, 0.15);
        }

        .stats-icon {
            width: 60px;
            height: 60px;
            border-radius: 15px;
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 24px;
            margin-bottom: 20px;
        }

        .stats-icon.primary {
            background: rgba(37, 99, 235, 0.1);
            color: var(--primary-color);
        }

        .stats-icon.success {
            background: rgba(16, 185, 129, 0.1);
            color: var(--accent-color);
        }

        .stats-icon.warning {
            background: rgba(245, 158, 11, 0.1);
            color: var(--secondary-color);
        }

        .stats-icon.info {
            background: rgba(59, 130, 246, 0.1);
            color: #3b82f6;
        }

        .stats-value {
            font-size: 32px;
            font-weight: 700;
            margin-bottom: 5px;
            color: var(--dark-color);
        }

        .stats-label {
            color: #64748b;
            font-size: 14px;
        }

        /* Bookings Table */
        .bookings-card {
            background: white;
            border-radius: 15px;
            padding: 30px;
            box-shadow: 0 5px 20px rgba(0, 0, 0, 0.08);
            margin-bottom: 30px;
        }

        .card-title {
            font-size: 24px;
            font-weight: 600;
            margin-bottom: 25px;
            color: var(--dark-color);
        }

        .booking-item {
            display: flex;
            align-items: center;
            padding: 20px 0;
            border-bottom: 1px solid #e2e8f0;
        }

        .booking-item:last-child {
            border-bottom: none;
        }

        .booking-image {
            width: 80px;
            height: 80px;
            border-radius: 10px;
            object-fit: cover;
            margin-right: 20px;
        }

        .booking-info {
            flex: 1;
        }

        .booking-title {
            font-weight: 600;
            font-size: 18px;
            margin-bottom: 5px;
            color: var(--dark-color);
        }

        .booking-details {
            color: #64748b;
            font-size: 14px;
            margin-bottom: 8px;
        }

        .booking-status {
            padding: 4px 12px;
            border-radius: 20px;
            font-size: 12px;
            font-weight: 600;
            text-transform: uppercase;
        }

        .status-confirmed {
            background: #dcfce7;
            color: #16a34a;
        }

        .status-pending {
            background: #fef3c7;
            color: #d97706;
        }

        .status-completed {
            background: #e0e7ff;
            color: #4f46e5;
        }

        .status-cancelled {
            background: #fee2e2;
            color: #dc2626;
        }

        .status-paid {
            background: #d1fae5;
            color: #059669;
        }

        .booking-actions {
            display: flex;
            gap: 10px;
        }

        .btn-action {
            padding: 8px 16px;
            border-radius: 8px;
            font-size: 14px;
            font-weight: 600;
            text-decoration: none;
            transition: all 0.3s ease;
        }

        .btn-primary-action {
            background: var(--primary-color);
            color: white;
        }

        .btn-primary-action:hover {
            background: #1d4ed8;
            color: white;
        }

        .btn-outline-action {
            border: 1px solid #e2e8f0;
            color: #64748b;
        }

        .btn-outline-action:hover {
            border-color: var(--primary-color);
            color: var(--primary-color);
        }

        /* Footer */
        .footer {
            background: var(--dark-color);
            color: white;
            padding: 60px 0 30px;
        }

        /* Confirmation Number */
        .confirmation-number {
            font-size: 12px;
            color: #64748b;
            margin-top: 4px;
        }

        /* Responsive */
        @media (max-width: 768px) {
            .sidebar {
                min-height: auto;
                margin-bottom: 30px;
            }
            
            .main-content {
                padding: 20px;
            }
            
            .page-title {
                font-size: 28px;
            }
            
            .booking-item {
                flex-direction: column;
                align-items: flex-start;
                text-align: center;
            }
            
            .booking-image {
                margin-right: 0;
                margin-bottom: 15px;
            }
            
            .booking-actions {
                margin-top: 15px;
                justify-content: center;
            }
        }
    </style>
</head>
<body>
  <jsp:include page="fragments/header.jsp" />

    <div class="container-fluid">
        <div class="row">
            <!-- Sidebar -->
            <div class="col-lg-2 col-md-3">
                <div class="sidebar">
                    <ul class="sidebar-menu">
                        <li>
                            <a href="#overview" class="active">
                                <i class="fas fa-chart-line"></i>
                                <span>Vue d'ensemble</span>
                            </a>
                        </li>
                        <li>
                            <a href="#bookings">
                                <i class="fas fa-calendar-check"></i>
                                <span>Mes réservations</span>
                            </a>
                        </li>
                        <li>
                            <a href="#profile">
                                <i class="fas fa-user"></i>
                                <span>Profil</span>
                            </a>
                        </li>
                        <li>
                            <a href="#favorites">
                                <i class="fas fa-heart"></i>
                                <span>Favoris</span>
                            </a>
                        </li>
                        <li>
                            <a href="#settings">
                                <i class="fas fa-cog"></i>
                                <span>Paramètres</span>
                            </a>
                        </li>
                    </ul>
                </div>
            </div>
            
            <!-- Main Content -->
            <div class="col-lg-10 col-md-9">
                <div class="main-content">
                    <h1 class="page-title">Bonjour, ${sessionScope.user.firstName} !</h1>
                    <p class="page-subtitle">Voici un aperçu de votre activité récente</p>
                    
                    <!-- Stats -->
                    <div class="row">
                        <div class="col-lg-3 col-md-6" data-aos="fade-up">
                            <div class="stats-card">
                                <div class="stats-icon primary">
                                    <i class="fas fa-calendar-check"></i>
                                </div>
                                <div class="stats-value">${sessionScope.reservationsCount}</div>
                                <div class="stats-label">Réservations</div>
                            </div>
                        </div>
                        
                        <div class="col-lg-3 col-md-6" data-aos="fade-up" data-aos-delay="100">
                            <div class="stats-card">
                                <div class="stats-icon success">
                                    <i class="fas fa-heart"></i>
                                </div>
                                <div class="stats-value">2</div>
                                <div class="stats-label">Favoris</div>
                            </div>
                        </div>
                        
                        <div class="col-lg-3 col-md-6" data-aos="fade-up" data-aos-delay="200">
                            <div class="stats-card">
                                <div class="stats-icon warning">
                                    <i class="fas fa-star"></i>
                                </div>
                                <div class="stats-value">0</div>
                                <div class="stats-label">Avis déposés</div>
                            </div>
                        </div>
                        
                        <div class="col-lg-3 col-md-6" data-aos="fade-up" data-aos-delay="300">
                            <div class="stats-card">
                                <div class="stats-icon info">
                                    <i class="fas fa-euro-sign"></i>
                                </div>
                                <div class="stats-value">
                                    <fmt:formatNumber value="4000" type="currency" currencySymbol="€" minFractionDigits="0"/>
                                </div>
                                <div class="stats-label">Total dépensé</div>
                            </div>
                        </div>
                    </div>
                    
                    <!-- Recent Reservations -->
                    <div class="bookings-card" data-aos="fade-up">
                        <h2 class="card-title">Réservations récentes</h2>
                        
                        <!-- Check if there are reservations -->
                        <c:choose>
                            <c:when test="${not empty sessionScope.allReservations}">
                                <c:forEach var="reservation" items="${sessionScope.allReservations}" varStatus="status">
                                    <div class="booking-item">
                                        <img src="${reservation.offer.imageUrl}" alt="${reservation.offer.title}" class="booking-image">
                                        <div class="booking-info">
                                            <h4 class="booking-title">${reservation.offer.title}</h4>
                                            <p class="booking-details">
                                                <fmt:formatDate value="${reservation.startDate}" pattern="dd MMMM yyyy"/> - 
                                                <fmt:formatDate value="${reservation.endDate}" pattern="dd MMMM yyyy"/> • 
                                                ${reservation.numberOfPersons} personne${reservation.numberOfPersons > 1 ? 's' : ''}
                                            </p>
                                            <span class="booking-status status-${reservation.status.toString().toLowerCase()}">${reservation.status.toString().toLowerCase()}</span>
                                            <div class="confirmation-number">
                                                <i class="fas fa-ticket-alt me-1"></i>${reservation.confirmationNumber}
                                            </div>
                                        </div>
                                        <div class="booking-actions">
                                            <a href="reservation-detail?id=${reservation.id}" class="btn-action btn-primary-action">Voir</a>
                                            <c:choose>
                                                <c:when test="${reservation.status == 'PENDING'}">
                                                    <a href="pay-reservation?id=${reservation.id}" class="btn-action btn-primary-action">Payer</a>
                                                    <a href="cancel-reservation?id=${reservation.id}" class="btn-action btn-outline-action">Annuler</a>
                                                </c:when>
                                                <c:when test="${reservation.status == 'CONFIRMED'}">
                                                    <a href="modify-reservation?id=${reservation.id}" class="btn-action btn-outline-action">Modifier</a>
                                                </c:when>
                                                <c:when test="${reservation.status == 'COMPLETED'}">
                                                    <a href="review?reservationId=${reservation.id}" class="btn-action btn-primary-action">Avis</a>
                                                    <a href="#" class="btn-action btn-outline-action">Partager</a>
                                                </c:when>
                                                <c:when test="${reservation.status == 'PAID'}">
                                                    <a href="reservation-detail?id=${reservation.id}" class="btn-action btn-outline-action">Facture</a>
                                                </c:when>
                                                <c:otherwise>
                                                    <span class="text-muted">Action non disponible</span>
                                                </c:otherwise>
                                            </c:choose>
                                        </div>
                                    </div>
                                </c:forEach>
                            </c:when>
                            <c:otherwise>
                                <div class="alert alert-info">
                                    <i class="fas fa-info-circle me-2"></i>Vous n'avez pas encore de réservations.
                                    <a href="offers.jsp" class="ms-2">Découvrez nos offres</a>
                                </div>
                            </c:otherwise>
                        </c:choose>
                    </div>

                    <!-- Additional Reservation Info -->
                    <div class="row">
                        <div class="col-md-6" data-aos="fade-up">
                            <div class="bookings-card">
                                <h3 class="card-title">Réservations à venir</h3>
                                <c:choose>
                                    <c:when test="${not empty sessionScope.upcomingReservations}">
                                        <c:forEach var="reservation" items="${sessionScope.upcomingReservations}" begin="0" end="2">
                                            <div class="booking-item">
                                                <div class="booking-info">
                                                    <h5 class="booking-title">${reservation.offer.title}</h5>
                                                    <p class="booking-details">
                                                        <fmt:formatDate value="${reservation.startDate}" pattern="dd/MM/yyyy"/>
                                                        - ${reservation.getDaysUntilDeparture()} jours
                                                    </p>
                                                </div>
                                            </div>
                                        </c:forEach>
                                    </c:when>
                                    <c:otherwise>
                                        <p class="text-muted">Aucune réservation à venir</p>
                                    </c:otherwise>
                                </c:choose>
                            </div>
                        </div>
                        
                        <div class="col-md-6" data-aos="fade-up">
                            <div class="bookings-card">
                                <h3 class="card-title">Dernières réservations</h3>
                                <c:choose>
                                    <c:when test="${not empty sessionScope.completedReservations}">
                                        <c:forEach var="reservation" items="${sessionScope.completedReservations}" begin="0" end="2">
                                            <div class="booking-item">
                                                <div class="booking-info">
                                                    <h5 class="booking-title">${reservation.offer.title}</h5>
                                                    <p class="booking-details">
                                                        <fmt:formatDate value="${reservation.endDate}" pattern="dd/MM/yyyy"/>
                                                        - ${reservation.getDurationInDays()} jours
                                                    </p>
                                                </div>
                                            </div>
                                        </c:forEach>
                                    </c:when>
                                    <c:otherwise>
                                        <p class="text-muted">Aucune réservation terminée</p>
                                    </c:otherwise>
                                </c:choose>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <jsp:include page="fragments/footer.jsp" />

    <!-- Bootstrap JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
    
    <!-- AOS Animation -->
    <script src="https://unpkg.com/aos@2.3.1/dist/aos.js"></script>
    
    <script>
        AOS.init({
            duration: 600,
            once: true
        });
        
        // Active sidebar menu
        document.querySelectorAll('.sidebar-menu a').forEach(link => {
            link.addEventListener('click', function(e) {
                document.querySelector('.sidebar-menu a.active').classList.remove('active');
                this.classList.add('active');
            });
        });
    </script>
</body>
</html>