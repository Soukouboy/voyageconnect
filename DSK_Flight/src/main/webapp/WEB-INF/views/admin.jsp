<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.*" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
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
    <!-- Admin Navbar -->
    <nav class="navbar navbar-expand-lg admin-navbar">
        <div class="container-fluid">
            <a class="navbar-brand" href="index.jsp">
                <i class="fas fa-plane"></i> VoyageConnect <span class="admin-badge">Admin</span>
            </a>
            
            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#adminNavbar">
                <span class="navbar-toggler-icon"></span>
            </button>
            
            <div class="collapse navbar-collapse" id="adminNavbar">
                <ul class="navbar-nav ms-auto">
                    <li class="nav-item">
                        <a class="nav-link" href="index.jsp">Retour au site</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="index.jsp">Déconnexion</a>
                    </li>
                </ul>
            </div>
        </div>
    </nav>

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
                                <div class="stats-number">1,250</div>
                                <div class="stats-text">Utilisateurs actifs</div>
                            </div>
                        </div>
                        <div class="col-lg-3 col-md-6">
                            <div class="admin-stats-card stats-card-success">
                                <div class="stats-number">385</div>
                                <div class="stats-text">Réservations cette semaine</div>
                            </div>
                        </div>
                        <div class="col-lg-3 col-md-6">
                            <div class="admin-stats-card stats-card-warning">
                                <div class="stats-number">52</div>
                                <div class="stats-text">Destinations gérées</div>
                            </div>
                        </div>
                        <div class="col-lg-3 col-md-6">
                            <div class="admin-stats-card stats-card-danger">
                                <div class="stats-number">12</div>
                                <div class="stats-text">Tickets d'support</div>
                            </div>
                        </div>
                    </div>

                    <!-- Users Table -->
                    <div class="admin-table-card">
                        <h2 class="table-title">Gestion des utilisateurs</h2>
                        
                        <div class="table-filters">
                            <button class="filter-btn active">Tous</button>
                            <button class="filter-btn">Actifs</button>
                            <button class="filter-btn">Inactifs</button>
                            <button class="filter-btn">Nouveaux</button>
                        </div>

                        <table class="admin-table">
                            <thead>
                                <tr>
                                    <th>ID</th>
                                    <th>Nom</th>
                                    <th>Email</th>
                                    <th>Type</th>
                                    <th>Statut</th>
                                    <th>Inscription</th>
                                    <th>Actions</th>
                                </tr>
                            </thead>
                            <tbody>
                                <% 
                                    String[][] users = {
                                        {"1001", "Alice Martin", "alice.martin@email.com", "Client", "active", "2024-01-15"},
                                        {"1002", "Bruno Leclerc", "bruno.leclerc@email.com", "Client", "active", "2024-01-18"},
                                        {"1003", "Catherine Dupont", "catherine.dupont@email.com", "Partner", "active", "2024-01-20"},
                                        {"1004", "David Renault", "david.renault@email.com", "Client", "inactive", "2023-12-10"},
                                        {"1005", "Emma Wilson", "emma.wilson@email.com", "Client", "active", "2024-01-22"}
                                    };
                                    
                                    for(String[] user : users) {
                                %>
                                <tr>
                                    <td><%= user[0] %></td>
                                    <td><%= user[1] %></td>
                                    <td><%= user[2] %></td>
                                    <td><%= user[3] %></td>
                                    <td>
                                        <span class="table-status <%= user[4].equals("active") ? "status-active" : "status-inactive" %>">
                                            <%= user[4].equals("active") ? "Actif" : "Inactif" %>
                                        </span>
                                    </td>
                                    <td><%= user[5] %></td>
                                    <td>
                                        <div class="action-buttons">
                                            <button class="btn-action btn-view">
                                                <i class="fas fa-eye"></i>
                                            </button>
                                            <button class="btn-action btn-edit">
                                                <i class="fas fa-edit"></i>
                                            </button>
                                            <button class="btn-action btn-delete">
                                                <i class="fas fa-trash"></i>
                                            </button>
                                        </div>
                                    </td>
                                </tr>
                                <% } %>
                            </tbody>
                        </table>
                    </div>

                    <!-- Bookings Table -->
                    <div class="admin-table-card">
                        <h2 class="table-title">Réservations récentes</h2>
                        
                        <div class="table-filters">
                            <button class="filter-btn active">Tous</button>
                            <button class="filter-btn">Confirmées</button>
                            <button class="filter-btn">En attente</button>
                            <button class="filter-btn">Annulées</button>
                        </div>

                        <table class="admin-table">
                            <thead>
                                <tr>
                                    <th>ID Réservation</th>
                                    <th>Client</th>
                                    <th>Destination</th>
                                    <th>Montant</th>
                                    <th>Statut</th>
                                    <th>Date</th>
                                    <th>Actions</th>
                                </tr>
                            </thead>
                            <tbody>
                                <% 
                                    String[][] bookings = {
                                        {"BK-001", "Alice Martin", "Paris", "1,890€", "completed", "2024-01-15"},
                                        {"BK-002", "Bruno Leclerc", "Tokyo", "2,540€", "completed", "2024-01-16"},
                                        {"BK-003", "Catherine Dupont", "Rome", "1,240€", "pending", "2024-01-18"},
                                        {"BK-004", "David Renault", "Dubaï", "1,890€", "completed", "2024-01-19"},
                                        {"BK-005", "Emma Wilson", "Sydney", "3,120€", "completed", "2024-01-20"}
                                    };
                                    
                                    for(String[] booking : bookings) {
                                %>
                                <tr>
                                    <td><%= booking[0] %></td>
                                    <td><%= booking[1] %></td>
                                    <td><%= booking[2] %></td>
                                    <td><%= booking[3] %></td>
                                    <td>
                                        <span class="table-status <%= booking[4].equals("completed") ? "status-completed" : "status-pending" %>">
                                            <%= booking[4].equals("completed") ? "Confirmée" : "En attente" %>
                                        </span>
                                    </td>
                                    <td><%= booking[5] %></td>
                                    <td>
                                        <div class="action-buttons">
                                            <button class="btn-action btn-view">
                                                <i class="fas fa-eye"></i>
                                            </button>
                                            <button class="btn-action btn-edit">
                                                <i class="fas fa-edit"></i>
                                            </button>
                                        </div>
                                    </td>
                                </tr>
                                <% } %>
                            </tbody>
                        </table>
                    </div>

                    <!-- Destinations Table -->
                    <div class="admin-table-card">
                        <h2 class="table-title">Gestion des destinations</h2>
                        
                        <div class="table-filters">
                            <button class="filter-btn active">Tous</button>
                            <button class="filter-btn">Publiées</button>
                            <button class="filter-btn">Brouillons</button>
                        </div>

                        <table class="admin-table">
                            <thead>
                                <tr>
                                    <th>ID</th>
                                    <th>Destination</th>
                                    <th>Région</th>
                                    <th>Prix/nuit</th>
                                    <th>Statut</th>
                                    <th>Vues</th>
                                    <th>Actions</th>
                                </tr>
                            </thead>
                            <tbody>
                                <% 
                                    String[][] destinations = {
                                        {"D-001", "Paris", "France", "299€", "active", "1,250"},
                                        {"D-002", "Tokyo", "Japon", "799€", "active", "2,180"},
                                        {"D-003", "Rome", "Italie", "349€", "active", "1,890"},
                                        {"D-004", "Dubaï", "Émirats", "599€", "active", "3,420"},
                                        {"D-005", "Sydney", "Australie", "899€", "active", "1,560"}
                                    };
                                    
                                    for(String[] dest : destinations) {
                                %>
                                <tr>
                                    <td><%= dest[0] %></td>
                                    <td><strong><%= dest[1] %></strong></td>
                                    <td><%= dest[2] %></td>
                                    <td><%= dest[3] %></td>
                                    <td>
                                        <span class="table-status status-active">
                                            <%= dest[4] %>
                                        </span>
                                    </td>
                                    <td><%= dest[5] %></td>
                                    <td>
                                        <div class="action-buttons">
                                            <button class="btn-action btn-view">
                                                <i class="fas fa-eye"></i>
                                            </button>
                                            <button class="btn-action btn-edit">
                                                <i class="fas fa-edit"></i>
                                            </button>
                                            <button class="btn-action btn-delete">
                                                <i class="fas fa-trash"></i>
                                            </button>
                                        </div>
                                    </td>
                                </tr>
                                <% } %>
                            </tbody>
                        </table>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <!-- Admin Footer -->
    <footer class="admin-footer">
        <div class="container-fluid">
            <p>&copy; 2024 VoyageConnect Administration. Tous droits réservés.</p>
        </div>
    </footer>

    <!-- Bootstrap JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
    
    <script>
        // Filter button functionality
        document.querySelectorAll('.filter-btn').forEach(btn => {
            btn.addEventListener('click', function() {
                this.parentElement.querySelectorAll('.filter-btn').forEach(b => b.classList.remove('active'));
                this.classList.add('active');
            });
        });
    </script>
</body>
</html>
