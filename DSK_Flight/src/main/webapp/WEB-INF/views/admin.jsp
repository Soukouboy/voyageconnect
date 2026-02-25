<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.*, com.voyageconnect.model.*, com.voyageconnect.enums.*" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

 

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Panneau d'administration - VoyageConnect</title>
    
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css" rel="stylesheet">
    
    <!-- Google Fonts -->
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&family=Playfair+Display:wght@400;500;600;700&display=swap" rel="stylesheet">
    
    <style>
        :root {
            --primary-color: #2563eb;
            --secondary-color: #f59e0b;
            --accent-color: #10b981;
            --dark-color: #1e293b;
            --light-color: #f8fafc;
            --text-color: #334155;
            --danger-color: #ef4444;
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

        /* Admin Navbar */
        .admin-navbar {
            background: var(--dark-color) !important;
            padding: 15px 0;
            box-shadow: 0 4px 20px rgba(0, 0, 0, 0.2);
        }

        .admin-navbar .navbar-brand {
            font-family: 'Playfair Display', serif;
            font-size: 28px;
            font-weight: 700;
            color: white !important;
        }

        .admin-navbar .nav-link {
            color: rgba(255, 255, 255, 0.7) !important;
            transition: all 0.3s ease;
        }

        .admin-navbar .nav-link:hover {
            color: white !important;
        }

        .admin-badge {
            background: var(--danger-color);
            color: white;
            padding: 2px 8px;
            border-radius: 10px;
            font-size: 11px;
            font-weight: 600;
            margin-left: 10px;
        }

        /* Sidebar */
        .admin-sidebar {
            background: var(--dark-color);
            min-height: calc(100vh - 80px);
            padding: 30px 0;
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
            color: rgba(255, 255, 255, 0.7);
            text-decoration: none;
            transition: all 0.3s ease;
            border-left: 3px solid transparent;
        }

        .sidebar-menu a:hover,
        .sidebar-menu a.active {
            background: rgba(255, 255, 255, 0.1);
            color: white;
            border-left-color: var(--primary-color);
        }

        .sidebar-menu i {
            width: 20px;
            margin-right: 15px;
            font-size: 18px;
        }

        /* Main Content */
        .admin-main {
            padding: 40px;
            background: var(--light-color);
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
        .admin-stats-card {
            background: white;
            border-radius: 12px;
            padding: 25px;
            box-shadow: 0 4px 15px rgba(0, 0, 0, 0.08);
            margin-bottom: 30px;
            border-left: 4px solid;
        }

        .stats-card-primary {
            border-left-color: var(--primary-color);
        }

        .stats-card-success {
            border-left-color: var(--accent-color);
        }

        .stats-card-warning {
            border-left-color: var(--secondary-color);
        }

        .stats-card-danger {
            border-left-color: var(--danger-color);
        }

        .stats-number {
            font-size: 32px;
            font-weight: 700;
            margin-bottom: 5px;
        }

        .stats-text {
            color: #64748b;
            font-size: 14px;
        }

        /* Tables */
        .admin-table-card {
            background: white;
            border-radius: 12px;
            padding: 30px;
            box-shadow: 0 4px 15px rgba(0, 0, 0, 0.08);
            margin-bottom: 30px;
        }

        .table-title {
            font-size: 22px;
            font-weight: 600;
            margin-bottom: 20px;
            color: var(--dark-color);
        }

        .table-filters {
            margin-bottom: 20px;
            display: flex;
            gap: 15px;
            flex-wrap: wrap;
        }

        .filter-btn {
            padding: 8px 16px;
            border-radius: 8px;
            border: 1px solid #e2e8f0;
            background: white;
            color: #64748b;
            text-decoration: none;
            cursor: pointer;
            transition: all 0.3s ease;
            font-size: 14px;
            font-weight: 500;
        }

        .filter-btn.active {
            background: var(--primary-color);
            color: white;
            border-color: var(--primary-color);
        }

        .filter-btn:hover {
            background: rgba(37, 99, 235, 0.1);
            border-color: var(--primary-color);
            color: var(--primary-color);
        }

        /* Admin Table */
        .admin-table {
            width: 100%;
            border-collapse: collapse;
        }

        .admin-table thead {
            background: var(--light-color);
            border-bottom: 2px solid #e2e8f0;
        }

        .admin-table th {
            padding: 15px;
            text-align: left;
            font-weight: 600;
            color: var(--dark-color);
            font-size: 14px;
        }

        .admin-table td {
            padding: 15px;
            border-bottom: 1px solid #e2e8f0;
            font-size: 14px;
        }

        .admin-table tbody tr:hover {
            background: rgba(37, 99, 235, 0.02);
        }

        .table-status {
            display: inline-block;
            padding: 4px 12px;
            border-radius: 20px;
            font-size: 12px;
            font-weight: 600;
            text-transform: uppercase;
        }

        .status-active {
            background: #dcfce7;
            color: #16a34a;
        }

        .status-inactive {
            background: #fee2e2;
            color: #dc2626;
        }

        .status-pending {
            background: #fef3c7;
            color: #d97706;
        }

        .status-completed {
            background: #dbeafe;
            color: #0284c7;
        }

        .status-cancelled {
            background: #fee2e2;
            color: #dc2626;
        }

        .status-paid {
            background: #d1fae5;
            color: #059669;
        }

        /* Action Buttons */
        .action-buttons {
            display: flex;
            gap: 8px;
        }

        .btn-action {
            padding: 6px 12px;
            border-radius: 6px;
            border: none;
            font-size: 12px;
            font-weight: 600;
            cursor: pointer;
            transition: all 0.3s ease;
            text-decoration: none;
        }

        .btn-edit {
            background: rgba(37, 99, 235, 0.1);
            color: var(--primary-color);
        }

        .btn-edit:hover {
            background: var(--primary-color);
            color: white;
        }

        .btn-delete {
            background: rgba(239, 68, 68, 0.1);
            color: var(--danger-color);
        }

        .btn-delete:hover {
            background: var(--danger-color);
            color: white;
        }

        .btn-view {
            background: rgba(16, 185, 129, 0.1);
            color: var(--accent-color);
        }

        .btn-view:hover {
            background: var(--accent-color);
            color: white;
        }

        .btn-create {
            background: var(--primary-color);
            color: white;
            padding: 10px 20px;
            border-radius: 8px;
            border: none;
            font-weight: 600;
            margin-bottom: 20px;
        }

        .btn-create:hover {
            background: #1d4ed8;
        }

        /* Modal Forms */
        .modal-content {
            border-radius: 15px;
            border: none;
        }

        .modal-header {
            background: var(--light-color);
            border-radius: 15px 15px 0 0;
            border-bottom: 2px solid #e2e8f0;
        }

        .modal-title {
            font-family: 'Playfair Display', serif;
            font-weight: 600;
        }

        .form-label {
            font-weight: 600;
            color: var(--dark-color);
        }

        .form-control, .form-select {
            border-radius: 8px;
            border: 1px solid #d1d5db;
            padding: 12px;
        }

        .form-control:focus, .form-select:focus {
            border-color: var(--primary-color);
            box-shadow: 0 0 0 3px rgba(37, 99, 235, 0.1);
        }

        .btn-submit {
            background: var(--primary-color);
            color: white;
            padding: 12px 30px;
            border-radius: 8px;
            border: none;
            font-weight: 600;
        }

        .btn-submit:hover {
            background: #1d4ed8;
        }

        .specific-fields {
            background: #f8fafc;
            border-radius: 8px;
            padding: 20px;
            margin-top: 15px;
        }

        .specific-fields h6 {
            color: var(--primary-color);
            margin-bottom: 15px;
            font-weight: 600;
        }

        /* Footer */
        .admin-footer {
            background: var(--dark-color);
            color: white;
            padding: 30px 0;
            text-align: center;
        }

        /* Responsive */
        @media (max-width: 768px) {
            .admin-sidebar {
                min-height: auto;
            }

            .admin-main {
                padding: 20px;
            }

            .page-title {
                font-size: 28px;
            }

            .table-filters {
                flex-direction: column;
            }

            .filter-btn {
                width: 100%;
                text-align: center;
            }

            .admin-table {
                font-size: 12px;
            }

            .admin-table th,
            .admin-table td {
                padding: 10px;
            }
        }
    </style>
</head>
<body>
 <jsp:include page="fragments/header.jsp" />
    <div class="container-fluid">
        <div class="row">
            <!-- Sidebar -->
            <div class="col-lg-2 col-md-3 admin-sidebar">
                <ul class="sidebar-menu">
                    <li>
                        <a href="#dashboard" class="active">
                            <i class="fas fa-chart-line"></i>
                            <span>Tableau de bord</span>
                        </a>
                    </li>
                    <li>
                        <a href="#users">
                            <i class="fas fa-users"></i>
                            <span>Utilisateurs</span>
                        </a>
                    </li>
                    <li>
                        <a href="#bookings">
                            <i class="fas fa-calendar-check"></i>
                            <span>Réservations</span>
                        </a>
                    </li>
                    <li>
                        <a href="${pageContext.request.contextPath}/gerer">
                            <i class="fas fa-tags"></i>
                            <span>Offres</span>
                        </a>
                    </li>
                    <li>
                        <a href="#destinations">
                            <i class="fas fa-map-marker-alt"></i>
                            <span>Destinations</span>
                        </a>
                    </li>
                    <li>
                        <a href="#reports">
                            <i class="fas fa-file-alt"></i>
                            <span>Rapports</span>
                        </a>
                    </li>
                </ul>
            </div>
            
            <!-- Main Content -->
            <div class="col-lg-10 col-md-9">
                <div class="admin-main">
                    <h1 class="page-title">Tableau de bord administrateur</h1>
                    <p class="page-subtitle">Gérez la plateforme VoyageConnect</p>
                    
                    <!-- Stats -->
                    <div class="row">
                        <div class="col-lg-3 col-md-6">
                            <div class="admin-stats-card stats-card-primary">
                                <div class="stats-number">${sessionScope.stats.totalUsers}</div>
                                <div class="stats-text">Utilisateurs actifs</div>
                            </div>
                        </div>
                        <div class="col-lg-3 col-md-6">
                            <div class="admin-stats-card stats-card-success">
                                <div class="stats-number">${sessionScope.stats.totalBookings}</div>
                                <div class="stats-text">Réservations cette semaine</div>
                            </div>
                        </div>
                        <div class="col-lg-3 col-md-6">
                            <div class="admin-stats-card stats-card-warning">
                                <div class="stats-number">${sessionScope.stats.totalDestinations}</div>
                                <div class="stats-text">Destinations gérées</div>
                            </div>
                        </div>
                        <div class="col-lg-3 col-md-6">
                            <div class="admin-stats-card stats-card-danger">
                                <div class="stats-number">${sessionScope.stats.pendingReviews}</div>
                                <div class="stats-text">Avis en attente</div>
                            </div>
                        </div>
                    </div>

                    <!-- Users Table -->
                    <div class="admin-table-card">
                        <div class="d-flex justify-content-between align-items-center mb-3">
                            <h2 class="table-title">Gestion des utilisateurs</h2>
                        </div>
                        
                        <div class="table-filters">
                            <a href="#" class="filter-btn active" data-filter="all">Tous</a>
                            <a href="#" class="filter-btn" data-filter="active">Actifs</a>
                            <a href="#" class="filter-btn" data-filter="inactive">Inactifs</a>
                            <a href="#" class="filter-btn" data-filter="new">Nouveaux</a>
                        </div>

                        <table class="admin-table">
                            <thead>
                                <tr>
                                    <th>ID</th>
                                    <th>Nom</th>
                                    <th>Email</th>
                                    <th>Rôle</th>
                                    <th>Statut</th>
                                    <th>Inscription</th>
                                    <th>Actions</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="user" items="${sessionScope.users}">
                                    <tr>
                                        <td>${user.id}</td>
                                        <td>${user.firstName} ${user.lastName}</td>
                                        <td>${user.email}</td>
                                        <td>
                                            <span class="badge bg-secondary"> ${user.roles.isEmpty() ? "Aucun rôle" : user.roles.iterator().next().name}</span>
                                        </td>
                                        <td>
								 <span class="table-status ${user.enabled ? 'status-active' : 'status-inactive'}">
								    ${user.enabled ? 'Actif' : 'Inactif'}
								</span>
                                        </td>
                                        <td>
                                            <fmt:formatDate value="${user.createdAt}" pattern="dd/MM/yyyy"/>
                                        </td>
                                        <td>
                                            <div class="action-buttons">
                                                <a href="user-detail?id=${user.id}" class="btn-action btn-view" title="Voir">
                                                    <i class="fas fa-eye"></i>
                                                </a>
                                                <a href="user-edit?id=${user.id}" class="btn-action btn-edit" title="Modifier">
                                                    <i class="fas fa-edit"></i>
                                                </a>
                                                <c:if test="${user.enabled}">
                                                    <a href="user-deactivate?id=${user.id}" class="btn-action btn-delete" title="Désactiver" 
                                                       onclick="return confirm('Désactiver cet utilisateur ?')">
                                                        <i class="fas fa-user-slash"></i>
                                                    </a>
                                                </c:if>
                                            </div>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </div>

                    <!-- Bookings Table -->
                    <div class="admin-table-card">
                        <div class="d-flex justify-content-between align-items-center mb-3">
                            <h2 class="table-title">Réservations récentes</h2>
                        </div>
                        
                        <div class="table-filters">
                            <a href="#" class="filter-btn active" data-filter="all">Tous</a>
                            <a href="#" class="filter-btn" data-filter="confirmed">Confirmées</a>
                            <a href="#" class="filter-btn" data-filter="pending">En attente</a>
                            <a href="#" class="filter-btn" data-filter="cancelled">Annulées</a>
                        </div>

                        <table class="admin-table">
                            <thead>
                                <tr>
                                    <th>N° Confirmation</th>
                                    <th>Client</th>
                                    <th>Destination</th>
                                    <th>Montant</th>
                                    <th>Statut</th>
                                    <th>Date début</th>
                                    <th>Actions</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="reservation" items="${sessionScope.reservations}">
                                    <tr>
                                        <td>
                                            <strong>${reservation.confirmationNumber}</strong>
                                        </td>
                                        <td>${reservation.user.firstName} ${reservation.user.lastName}</td>
                                        <td>${reservation.offer.title}</td>
                                        <td>
                                            <fmt:formatNumber value="${reservation.totalAmount}" type="currency" currencySymbol="€"/>
                                        </td>
                                        <td>
                                            <span class="table-status status-${fn:toLowerCase(reservation.status)}">
                                                ${reservation.status}
                                            </span>
                                        </td>
                                        <td>
                                            <fmt:formatDate value="${reservation.startDate}" pattern="dd/MM/yyyy"/>
                                        </td>
                                        <td>
                                            <div class="action-buttons">
                                                <a href="reservation-detail?id=${reservation.id}" class="btn-action btn-view" title="Voir">
                                                    <i class="fas fa-eye"></i>
                                                </a>
                                                <c:if test="${reservation.status == 'PENDING'}">
                                                    <a href="reservation-confirm?id=${reservation.id}" class="btn-action btn-edit" title="Confirmer">
                                                        <i class="fas fa-check"></i>
                                                    </a>
                                                </c:if>
                                            </div>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </div>

                    <!-- Offers Section with Creation Forms -->
                    <div class="admin-table-card">
                        <div class="d-flex justify-content-between align-items-center mb-3">
                            <h2 class="table-title">Gestion des offres</h2>
                            <div>
                                <button type="button" class="btn-create" data-bs-toggle="modal" data-bs-target="#createVolModal">
                                    <i class="fas fa-plane me-2"></i>Nouveau Vol
                                </button>
                                <button type="button" class="btn-create" data-bs-toggle="modal" data-bs-target="#createCircuitModal">
                                    <i class="fas fa-route me-2"></i>Nouveau Circuit
                                </button>
                                <button type="button" class="btn-create" data-bs-toggle="modal" data-bs-target="#createHotelModal">
                                    <i class="fas fa-hotel me-2"></i>Nouveau Hôtel
                                </button>
                            </div>
                        </div>

                        <table class="admin-table">
                            <thead>
                                <tr>
                                    <th>ID</th>
                                    <th>Type</th>
                                    <th>Offre</th>
                                    <th>Destination</th>
                                    <th>Prix</th>
                                    <th>Disponibilité</th>
                                    <th>Statut</th>
                                    <th>Actions</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="offer" items="${sessionScope.offers}">
                                    <tr>
                                        <td>${offer.id}</td>
                                        <td>
                                            <span class="badge bg-info">${offer.type}</span>
                                        </td>
                                        <td>${offer.title}</td>
                                     <td>${offer.destination.city}, ${offer.destination.country}</td>
                                        <td>
                                            <fmt:formatNumber value="${offer.basePrice}" type="currency" currencySymbol="€"/>
                                        </td>
                                        <td>
                                            ${ '✅' }
                                        </td>
                                        <td>
                                            <span class="table-status ${offer.active ? 'status-active' : 'status-inactive'}">
                                                ${offer.active ? 'Active' : 'Inactive'}
                                            </span>
                                        </td>
                                        <td>
                                            <div class="action-buttons">
                                                <a href="offer-detail?id=${offer.id}" class="btn-action btn-view" title="Voir">
                                                    <i class="fas fa-eye"></i>
                                                </a>
                                                <c:choose>
                                                    <c:when test="${offer.type == 'VOL'}">
                                                        <a href="edit-vol?id=${offer.id}" class="btn-action btn-edit" title="Modifier">
                                                            <i class="fas fa-edit"></i>
                                                        </a>
                                                    </c:when>
                                                    <c:when test="${offer.type == 'CIRCUIT'}">
                                                        <a href="edit-circuit?id=${offer.id}" class="btn-action btn-edit" title="Modifier">
                                                            <i class="fas fa-edit"></i>
                                                        </a>
                                                    </c:when>
                                                    <c:when test="${offer.type == 'HOTEL'}">
                                                        <a href="edit-hotel?id=${offer.id}" class="btn-action btn-edit" title="Modifier">
                                                            <i class="fas fa-edit"></i>
                                                        </a>
                                                    </c:when>
                                                </c:choose>
                                                <a href="offer-toggle?id=${offer.id}" class="btn-action btn-delete" title="${offer.active ? 'Désactiver' : 'Activer'}" 
                                                   onclick="return confirm('${offer.active ? 'Désactiver' : 'Activer'} cette offre ?')">
                                                    <i class="fas ${offer.active ? 'fa-toggle-on' : 'fa-toggle-off'}"></i>
                                                </a>
                                            </div>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </div>

                    <!-- Destinations Table -->
                    <div class="admin-table-card">
                        <div class="d-flex justify-content-between align-items-center mb-3">
                            <h2 class="table-title">Gestion des destinations</h2>
                            <a href="destination-create" class="btn-create">
                                <i class="fas fa-map-marker-plus me-2"></i>Nouvelle Destination
                            </a>
                        </div>
                        
                        <table class="admin-table">
                            <thead>
                                <tr>
                                    <th>ID</th>
                                    <th>Destination</th>
                                    <th>Région</th>
                                    <th>Pays</th>
                                    
                                    <th>Statut</th>
                                    <th>Actions</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="destination" items="${sessionScope.destinations}">
                                    <tr>
                                        <td>${destination.id}</td>
                                        <td>${destination.region}</td>
                                        <td>${destination.country}</td>
                                        
                                        <td>
                                            <span class="table-status ${destination.active ? 'status-active' : 'status-inactive'}">
                                                ${destination.active ? 'Active' : 'Inactive'}
                                            </span>
                                        </td>
                                        <td>
                                            <div class="action-buttons">
                                                <a href="destination-detail?id=${destination.id}" class="btn-action btn-view" title="Voir">
                                                    <i class="fas fa-eye"></i>
                                                </a>
                                                <a href="destination-edit?id=${destination.id}" class="btn-action btn-edit" title="Modifier">
                                                    <i class="fas fa-edit"></i>
                                                </a>
                                            </div>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </div>

                    <!-- Alert Message -->
                    <c:if test="${not empty sessionScope.message}">
                        <div class="alert alert-${sessionScope.messageType} alert-dismissible fade show" role="alert">
                            <i class="fas ${sessionScope.messageType == 'success' ? 'fa-check-circle' : 'fa-exclamation-circle'} me-2"></i>
                            ${sessionScope.message}
                            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                        </div>
                        <c:remove var="message" scope="session"/>
                        <c:remove var="messageType" scope="session"/>
                    </c:if>
                </div>
            </div>
        </div>
    </div>

    <!-- Create Vol Modal -->
    <div class="modal fade" id="createVolModal" tabindex="-1">
        <div class="modal-dialog modal-lg">
            <div class="modal-content">
                <form action="create-offer" method="post">
                    <input type="hidden" name="type" value="VOL"/>
                    <input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}"/>
                    <div class="modal-header">
                        <h5 class="modal-title">Créer une offre de Vol</h5>
                        <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                    </div>
                    <div class="modal-body">
                        <div class="row">
                            <div class="col-md-6">
                                <label class="form-label">Titre de l'offre</label>
                                <input type="text" class="form-control" name="title" required>
                            </div>
                            <div class="col-md-6">
                                <label class="form-label">Destination</label>
                                <select class="form-select" name="destinationId" required>
                                    <option value="">Sélectionner...</option>
                                    <c:forEach var="destination" items="${sessionScope.destinations}">
                                        <option value="${destination.id}">${destination.name}, ${destination.country}</option>
                                    </c:forEach>
                                </select>
                            </div>
                        </div>
                        <div class="row mt-3">
                            <div class="col-md-6">
                                <label class="form-label">Prix (€)</label>
                                <input type="number" class="form-control" name="price" step="0.01" required>
                            </div>
                            <div class="col-md-6">
                                <label class="form-label">Capacité</label>
                                <input type="number" class="form-control" name="capacity" required>
                            </div>
                        </div>
                        <div class="row mt-3">
                            <div class="col-md-12">
                                <label class="form-label">Description</label>
                                <textarea class="form-control" name="description" rows="3" required></textarea>
                            </div>
                        </div>

                        <!-- Champs spécifiques VOL -->
                        <div class="specific-fields">
                            <h6><i class="fas fa-plane me-2"></i>Informations vol</h6>
                            <div class="row">
                                <div class="col-md-6">
                                    <label class="form-label">Compagnie aérienne</label>
                                    <input type="text" class="form-control" name="airline" required>
                                </div>
                                <div class="col-md-6">
                                    <label class="form-label">Numéro de vol</label>
                                    <input type="text" class="form-control" name="flightNumber" required>
                                </div>
                            </div>
                            <div class="row mt-3">
                                <div class="col-md-6">
                                    <label class="form-label">Aéroport départ</label>
                                    <input type="text" class="form-control" name="departureAirport" required>
                                </div>
                                <div class="col-md-6">
                                    <label class="form-label">Aéroport arrivée</label>
                                    <input type="text" class="form-control" name="arrivalAirport" required>
                                </div>
                            </div>
                            <div class="row mt-3">
                                <div class="col-md-6">
                                    <label class="form-label">Heure départ</label>
                                    <input type="time" class="form-control" name="departureTime" required>
                                </div>
                                <div class="col-md-6">
                                    <label class="form-label">Heure arrivée</label>
                                    <input type="time" class="form-control" name="arrivalTime" required>
                                </div>
                            </div>
                            <div class="row mt-3">
                                <div class="col-md-6">
                                    <label class="form-label">Classe</label>
                                    <select class="form-select" name="seatClass" required>
                                        <option value="ECONOMY">Économique</option>
                                        <option value="PREMIUM">Premium</option>
                                        <option value="BUSINESS">Business</option>
                                        <option value="FIRST">Première</option>
                                    </select>
                                </div>
                                <div class="col-md-6">
                                    <label class="form-label">Bagages inclus (kg)</label>
                                    <input type="number" class="form-control" name="baggageAllowance" required>
                                </div>
                            </div>
                        </div>
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Annuler</button>
                        <button type="submit" class="btn btn-submit">Créer l'offre</button>
                    </div>
                </form>
            </div>
        </div>
    </div>

    <!-- Create Circuit Modal -->
    <div class="modal fade" id="createCircuitModal" tabindex="-1">
        <div class="modal-dialog modal-lg">
            <div class="modal-content">
                <form action="create-offer" method="post">
                    <input type="hidden" name="type" value="CIRCUIT"/>
                    <input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}"/>
                    <div class="modal-header">
                        <h5 class="modal-title">Créer une offre de Circuit</h5>
                        <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                    </div>
                    <div class="modal-body">
                        <div class="row">
                            <div class="col-md-6">
                                <label class="form-label">Titre du circuit</label>
                                <input type="text" class="form-control" name="title" required>
                            </div>
                            <div class="col-md-6">
                                <label class="form-label">Destination principale</label>
                                <select class="form-select" name="destinationId" required>
                                    <option value="">Sélectionner...</option>
                                    <c:forEach var="destination" items="${sessionScope.destinations}">
                                        <option value="${destination.id}">${destination.city}, ${destination.country}</option>
                                    </c:forEach>
                                </select>
                            </div>
                        </div>
                        <div class="row mt-3">
                            <div class="col-md-6">
                                <label class="form-label">Prix total (€)</label>
                                <input type="number" class="form-control" name="price" step="0.01" required>
                            </div>
                            <div class="col-md-6">
                                <label class="form-label">Nombre de jours</label>
                                <input type="number" class="form-control" name="duration" required>
                            </div>
                        </div>
                        <div class="row mt-3">
                            <div class="col-md-12">
                                <label class="form-label">Description complète</label>
                                <textarea class="form-control" name="description" rows="3" required></textarea>
                            </div>
                        </div>

                        <!-- Champs spécifiques CIRCUIT -->
                        <div class="specific-fields">
                            <h6><i class="fas fa-route me-2"></i>Itinéraire et services</h6>
                            <div class="row">
                                <div class="col-md-12">
                                    <label class="form-label">Itinéraire (villes séparées par des virgules)</label>
                                    <input type="text" class="form-control" name="itinerary" placeholder="Paris, Lyon, Marseille" required>
                                </div>
                            </div>
                            <div class="row mt-3">
                                <div class="col-md-6">
                                    <label class="form-label">Guide inclus</label>
                                    <select class="form-select" name="guided" required>
                                        <option value="true">Oui</option>
                                        <option value="false">Non</option>
                                    </select>
                                </div>
                                <div class="col-md-6">
                                    <label class="form-label">Transport inclus</label>
                                    <select class="form-select" name="transportIncluded" required>
                                        <option value="true">Oui</option>
                                        <option value="false">Non</option>
                                    </select>
                                </div>
                            </div>
                            <div class="row mt-3">
                                <div class="col-md-6">
                                    <label class="form-label">Activités incluses</label>
                                    <input type="text" class="form-control" name="includedActivities" placeholder="Visites, repas, etc.">
                                </div>
                                <div class="col-md-6">
                                    <label class="form-label">Groupe max</label>
                                    <input type="number" class="form-control" name="maxGroupSize" required>
                                </div>
                            </div>
                            <div class="row mt-3">
                                <div class="col-md-12">
                                    <label class="form-label">Niveau de difficulté</label>
                                    <select class="form-select" name="difficulty" required>
                                        <option value="EASY">Facile</option>
                                        <option value="MEDIUM">Moyen</option>
                                        <option value="HARD">Difficile</option>
                                    </select>
                                </div>
                            </div>
                        </div>
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Annuler</button>
                        <button type="submit" class="btn btn-submit">Créer le circuit</button>
                    </div>
                </form>
            </div>
        </div>
    </div>

    <!-- Create Hotel Modal -->
    <div class="modal fade" id="createHotelModal" tabindex="-1">
        <div class="modal-dialog modal-lg">
            <div class="modal-content">
                <form action="create-offer" method="post">
                    <input type="hidden" name="type" value="HOTEL"/>
                    <input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}"/>
                    <div class="modal-header">
                        <h5 class="modal-title">Créer une offre d'Hôtel</h5>
                        <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                    </div>
                    <div class="modal-body">
                        <div class="row">
                            <div class="col-md-6">
                                <label class="form-label">Nom de l'hôtel</label>
                                <input type="text" class="form-control" name="title" required>
                            </div>
                            <div class="col-md-6">
                                <label class="form-label">Destination</label>
                                <select class="form-select" name="destinationId" required>
                                    <option value="">Sélectionner...</option>
                                    <c:forEach var="destination" items="${sessionScope.destinations}">
                                        <option value="${destination.id}">${destination.city}, ${destination.country}</option>
                                    </c:forEach>
                                </select>
                            </div>
                        </div>
                        <div class="row mt-3">
                            <div class="col-md-6">
                                <label class="form-label">Prix par nuit (€)</label>
                                <input type="number" class="form-control" name="price" step="0.01" required>
                            </div>
                            <div class="col-md-6">
                                <label class="form-label">Nombre de chambres disponibles</label>
                                <input type="number" class="form-control" name="roomCount" required>
                            </div>
                        </div>
                        <div class="row mt-3">
                            <div class="col-md-12">
                                <label class="form-label">Description</label>
                                <textarea class="form-control" name="description" rows="3" required></textarea>
                            </div>
                        </div>

                        <!-- Champs spécifiques HOTEL -->
                        <div class="specific-fields">
                            <h6><i class="fas fa-hotel me-2"></i>Services et caractéristiques</h6>
                            <div class="row">
                                <div class="col-md-6">
                                    <label class="form-label">Catégorie (étoiles)</label>
                                    <select class="form-select" name="stars" required>
                                        <option value="1">1 étoile</option>
                                        <option value="2">2 étoiles</option>
                                        <option value="3">3 étoiles</option>
                                        <option value="4" selected>4 étoiles</option>
                                        <option value="5">5 étoiles</option>
                                    </select>
                                </div>
                                <div class="col-md-6">
                                    <label class="form-label">Type de chambre</label>
                                    <select class="form-select" name="roomType" required>
                                        <option value="SINGLE">Single</option>
                                        <option value="DOUBLE">Double</option>
                                        <option value="TWIN">Twin</option>
                                        <option value="SUITE">Suite</option>
                                    </select>
                                </div>
                            </div>
                            <div class="row mt-3">
                                <div class="col-md-6">
                                    <label class="form-label">Check-in</label>
                                    <input type="time" class="form-control" name="checkInTime" value="14:00" required>
                                </div>
                                <div class="col-md-6">
                                    <label class="form-label">Check-out</label>
                                    <input type="time" class="form-control" name="checkOutTime" value="11:00" required>
                                </div>
                            </div>
                            <div class="row mt-3">
                                <div class="col-md-12">
                                    <label class="form-label">Services inclus</label>
                                    <div class="form-check form-check-inline">
                                        <input class="form-check-input" type="checkbox" name="services" value="wifi">
                                        <label class="form-check-label">Wi-Fi</label>
                                    </div>
                                    <div class="form-check form-check-inline">
                                        <input class="form-check-input" type="checkbox" name="services" value="breakfast">
                                        <label class="form-check-label">Petit-déjeuner</label>
                                    </div>
                                    <div class="form-check form-check-inline">
                                        <input class="form-check-input" type="checkbox" name="services" value="parking">
                                        <label class="form-check-label">Parking</label>
                                    </div>
                                    <div class="form-check form-check-inline">
                                        <input class="form-check-input" type="checkbox" name="services" value="pool">
                                        <label class="form-check-label">Piscine</label>
                                    </div>
                                    <div class="form-check form-check-inline">
                                        <input class="form-check-input" type="checkbox" name="services" value="spa">
                                        <label class="form-check-label">Spa</label>
                                    </div>
                                </div>
                            </div>
                            <div class="row mt-3">
                                <div class="col-md-12">
                                    <label class="form-label">Adresse</label>
                                    <textarea class="form-control" name="address" rows="2" required></textarea>
                                </div>
                            </div>
                        </div>
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Annuler</button>
                        <button type="submit" class="btn btn-submit">Créer l'hôtel</button>
                    </div>
                </form>
            </div>
        </div>
    </div>

    <!-- Admin Footer -->
   <jsp:include page="fragments/footer.jsp" />

    <!-- Bootstrap JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
    
    <script>
        // Filter button functionality
        document.querySelectorAll('.filter-btn').forEach(btn => {
            btn.addEventListener('click', function(e) {
                e.preventDefault();
                this.parentElement.querySelectorAll('.filter-btn').forEach(b => b.classList.remove('active'));
                this.classList.add('active');
                // Ajouter ici la logique de filtrage AJAX si nécessaire
            });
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