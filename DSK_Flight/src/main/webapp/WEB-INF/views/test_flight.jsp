<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Liste des Vols - VoyageConnect</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <h1>🛫 Liste des Vols</h1>
        
        <!-- Messages Flash -->
        <c:if test="${not empty sessionScope.successMessage}">
            <div class="alert alert-success">
                ${sessionScope.successMessage}
                <c:remove var="successMessage" scope="session"/>
            </div>
        </c:if>
        
        <c:if test="${not empty sessionScope.errorMessage}">
            <div class="alert alert-danger">
                ${sessionScope.errorMessage}
                <c:remove var="errorMessage" scope="session"/>
            </div>
        </c:if>
        
        <!-- Bouton Créer -->
        <div class="actions">
            <a href="${pageContext.request.contextPath}/flights/create" class="btn btn-primary">
                ➕ Ajouter un vol
            </a>
        </div>
        
        <!-- Table des vols -->
        <c:choose>
            <c:when test="${empty flights}">
                <div class="empty-state">
                    <p>Aucun vol disponible pour le moment.</p>
                </div>
            </c:when>
            <c:otherwise>
                <table class="table">
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Titre</th>
                            <th>Compagnie</th>
                            <th>Vol</th>
                            <th>Itinéraire</th>
                            <th>Classe</th>
                            <th>Destination</th>
                            <th>Prix</th>
                            <th>Statut</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="flight" items="${flights}">
                            <tr>
                                <td>${flight.id}</td>
                                <td>
                                    <a href="${pageContext.request.contextPath}/flights?id=${flight.id}">
                                        ${flight.title}
                                    </a>
                                </td>
                                <td>${flight.airline}</td>
                                <td>${flight.flightNumber}</td>
                                <td>
                                    ${flight.departureAirport} → ${flight.arrivalAirport}
                                </td>
                                <td>
                                    <span class="badge badge-${flight.flightClass.name().toLowerCase()}">
                                        ${flight.flightClass}
                                    </span>
                                </td>
                                <td>${flight.destination.city}, ${flight.destination.country}</td>
                                <td>
                                    <fmt:formatNumber value="${flight.basePrice}" type="currency" currencySymbol="DH"/>
                                </td>
                                <td>
                                    <c:choose>
                                        <c:when test="${flight.active}">
                                            <span class="badge badge-success">Actif</span>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="badge badge-secondary">Inactif</span>
                                        </c:otherwise>
                                    </c:choose>
                                </td>
                                <td class="actions-cell">
                                    <!-- Voir -->
                                    <a href="${pageContext.request.contextPath}/flights?id=${flight.id}" 
                                       class="btn btn-sm btn-info" title="Voir">
                                        👁️
                                    </a>
                                    
                                    <!-- Éditer -->
                                    <a href="${pageContext.request.contextPath}/flights?id=${flight.id}&action=edit" 
                                       class="btn btn-sm btn-warning" title="Éditer">
                                        ✏️
                                    </a>
                                    
                                    <!-- Activer/Désactiver -->
                                    <a href="${pageContext.request.contextPath}/flights?id=${flight.id}&action=toggle" 
                                       class="btn btn-sm ${flight.active ? 'btn-secondary' : 'btn-success'}" 
                                       title="${flight.active ? 'Désactiver' : 'Activer'}"
                                       onclick="return confirm('Voulez-vous vraiment ${flight.active ? "désactiver" : "activer"} ce vol ?')">
                                        ${flight.active ? '⏸️' : '▶️'}
                                    </a>
                                    
                                    <!-- Supprimer -->
                                    <a href="${pageContext.request.contextPath}/flights?id=${flight.id}&action=delete" 
                                       class="btn btn-sm btn-danger" title="Supprimer"
                                       onclick="return confirm('Voulez-vous vraiment supprimer ce vol ?')">
                                        🗑️
                                    </a>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
                
                <!-- Pagination (optionnel) -->
                <div class="pagination">
                    <p>Total : ${flights.size()} vol(s)</p>
                </div>
            </c:otherwise>
        </c:choose>
    </div>
    
    <style>
        .container {
            max-width: 1200px;
            margin: 0 auto;
            padding: 20px;
        }
        
        h1 {
            color: #333;
            margin-bottom: 30px;
        }
        
        .alert {
            padding: 15px;
            margin-bottom: 20px;
            border-radius: 4px;
        }
        
        .alert-success {
            background-color: #d4edda;
            color: #155724;
            border: 1px solid #c3e6cb;
        }
        
        .alert-danger {
            background-color: #f8d7da;
            color: #721c24;
            border: 1px solid #f5c6cb;
        }
        
        .actions {
            margin-bottom: 20px;
        }
        
        .btn {
            padding: 8px 16px;
            text-decoration: none;
            border-radius: 4px;
            display: inline-block;
            cursor: pointer;
            border: none;
        }
        
        .btn-primary {
            background-color: #007bff;
            color: white;
        }
        
        .btn-info {
            background-color: #17a2b8;
            color: white;
        }
        
        .btn-warning {
            background-color: #ffc107;
            color: black;
        }
        
        .btn-success {
            background-color: #28a745;
            color: white;
        }
        
        .btn-secondary {
            background-color: #6c757d;
            color: white;
        }
        
        .btn-danger {
            background-color: #dc3545;
            color: white;
        }
        
        .btn-sm {
            padding: 4px 8px;
            font-size: 14px;
        }
        
        .table {
            width: 100%;
            border-collapse: collapse;
            background: white;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
        }
        
        .table thead {
            background-color: #f8f9fa;
        }
        
        .table th,
        .table td {
            padding: 12px;
            text-align: left;
            border-bottom: 1px solid #dee2e6;
        }
        
        .table tbody tr:hover {
            background-color: #f8f9fa;
        }
        
        .badge {
            padding: 4px 8px;
            border-radius: 3px;
            font-size: 12px;
            font-weight: bold;
        }
        
        .badge-success {
            background-color: #28a745;
            color: white;
        }
        
        .badge-secondary {
            background-color: #6c757d;
            color: white;
        }
        
        .badge-economy {
            background-color: #17a2b8;
            color: white;
        }
        
        .badge-business {
            background-color: #ffc107;
            color: black;
        }
        
        .badge-first {
            background-color: #dc3545;
            color: white;
        }
        
        .actions-cell {
            white-space: nowrap;
        }
        
        .actions-cell .btn {
            margin-right: 5px;
        }
        
        .empty-state {
            text-align: center;
            padding: 40px;
            background-color: #f8f9fa;
            border-radius: 4px;
        }
        
        .pagination {
            margin-top: 20px;
            text-align: right;
            color: #666;
        }
    </style>
</body>
</html>