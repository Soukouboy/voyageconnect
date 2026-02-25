<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Gestion des Offres - VoyageConnect</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <style>
        :root {
            --primary-color: #2563eb;
            --success-color: #10b981;
            --warning-color: #f59e0b;
            --danger-color: #ef4444;
            --dark-color: #1f2937;
            --light-bg: #f9fafb;
        }

        body {
            background-color: var(--light-bg);
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        }

        .page-header {
            background: linear-gradient(135deg, var(--primary-color), #1e40af);
            color: white;
            padding: 2rem 0;
            margin-bottom: 2rem;
            box-shadow: 0 4px 6px rgba(0,0,0,0.1);
        }

        .btn-action {
            padding: 0.4rem 0.8rem;
            margin: 0 0.2rem;
            border: none;
            border-radius: 0.375rem;
            cursor: pointer;
            transition: all 0.3s;
        }

        .btn-edit {
            background-color: var(--primary-color);
            color: white;
        }

        .btn-edit:hover {
            background-color: #1e40af;
            transform: translateY(-2px);
        }

        .btn-delete {
            background-color: var(--danger-color);
            color: white;
        }

        .btn-delete:hover {
            background-color: #dc2626;
            transform: translateY(-2px);
        }

        .offer-card {
            background: white;
            border-radius: 0.75rem;
            box-shadow: 0 1px 3px rgba(0,0,0,0.1);
            margin-bottom: 1rem;
            transition: all 0.3s;
            overflow: hidden;
        }

        .offer-card:hover {
            box-shadow: 0 4px 12px rgba(0,0,0,0.15);
            transform: translateY(-2px);
        }

        .offer-type-badge {
            display: inline-block;
            padding: 0.375rem 0.75rem;
            border-radius: 9999px;
            font-size: 0.875rem;
            font-weight: 600;
        }

        .badge-flight {
            background-color: #dbeafe;
            color: #1e40af;
        }

        .badge-hotel {
            background-color: #fef3c7;
            color: #92400e;
        }

        .badge-circuit {
            background-color: #d1fae5;
            color: #065f46;
        }

        .status-badge {
            padding: 0.25rem 0.75rem;
            border-radius: 9999px;
            font-size: 0.875rem;
            font-weight: 500;
        }

        .status-active {
            background-color: #d1fae5;
            color: #065f46;
        }

        .status-inactive {
            background-color: #fee2e2;
            color: #991b1b;
        }

        .modal-header {
            background: linear-gradient(135deg, var(--primary-color), #1e40af);
            color: white;
        }

        .form-section {
            background: white;
            padding: 1.5rem;
            border-radius: 0.5rem;
            margin-bottom: 1rem;
            border-left: 4px solid var(--primary-color);
        }

        .form-section-title {
            font-size: 1.125rem;
            font-weight: 600;
            color: var(--dark-color);
            margin-bottom: 1rem;
            display: flex;
            align-items: center;
            gap: 0.5rem;
        }

        .dynamic-fields {
            display: none;
        }

        .dynamic-fields.active {
            display: block;
            animation: fadeIn 0.3s;
        }

        @keyframes fadeIn {
            from { opacity: 0; transform: translateY(-10px); }
            to { opacity: 1; transform: translateY(0); }
        }

        .filter-section {
            background: white;
            padding: 1.5rem;
            border-radius: 0.75rem;
            box-shadow: 0 1px 3px rgba(0,0,0,0.1);
            margin-bottom: 1.5rem;
        }

        .stats-card {
            background: white;
            padding: 1.5rem;
            border-radius: 0.75rem;
            box-shadow: 0 1px 3px rgba(0,0,0,0.1);
            text-align: center;
            transition: all 0.3s;
        }

        .stats-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 4px 12px rgba(0,0,0,0.15);
        }

        .stats-number {
            font-size: 2rem;
            font-weight: 700;
            color: var(--primary-color);
        }

        .offer-image {
            width: 80px;
            height: 80px;
            object-fit: cover;
            border-radius: 0.5rem;
        }

        .table-responsive {
            background: white;
            border-radius: 0.75rem;
            box-shadow: 0 1px 3px rgba(0,0,0,0.1);
            overflow: hidden;
        }

        .table thead {
            background-color: var(--dark-color);
            color: white;
        }

        .alert-custom {
            border-left: 4px solid;
            border-radius: 0.5rem;
            padding: 1rem;
            margin-bottom: 1rem;
        }

        .alert-success-custom {
            background-color: #d1fae5;
            border-color: var(--success-color);
            color: #065f46;
        }

        .alert-error-custom {
            background-color: #fee2e2;
            border-color: var(--danger-color);
            color: #991b1b;
        }
    </style>
</head>
<body>
    <!-- Header -->
    <div class="page-header">
        <div class="container">
            <div class="row align-items-center">
                <div class="col-md-6">
                    <h1 class="mb-0"><i class="fas fa-suitcase-rolling"></i> Gestion des Offres</h1>
                    <p class="mb-0 mt-2 opacity-75">Créer, modifier et gérer toutes vos offres de voyage</p>
                </div>
                <div class="col-md-6 text-end">
                    <button class="btn btn-light btn-lg" data-bs-toggle="modal" data-bs-target="#offerModal" onclick="resetForm()">
                        <i class="fas fa-plus-circle"></i> Nouvelle Offre
                    </button>
                </div>
            </div>
        </div>
    </div>

    <div class="container">
        <!-- Messages -->
        <c:if test="${not empty successMessage}">
            <div class="alert-custom alert-success-custom">
                <i class="fas fa-check-circle"></i> ${successMessage}
            </div>
        </c:if>
        <c:if test="${not empty errorMessage}">
            <div class="alert-custom alert-error-custom">
                <i class="fas fa-exclamation-circle"></i> ${errorMessage}
            </div>
        </c:if>

        <!-- Statistiques -->
        <div class="row mb-4">
            <div class="col-md-3">
                <div class="stats-card">
                    <div class="stats-number">${totalOffers}</div>
                    <div class="text-muted">Total Offres</div>
                </div>
            </div>
            <div class="col-md-3">
                <div class="stats-card">
                    <div class="stats-number text-primary">${flightCount}</div>
                    <div class="text-muted"><i class="fas fa-plane"></i> Vols</div>
                </div>
            </div>
            <div class="col-md-3">
                <div class="stats-card">
                    <div class="stats-number text-warning">${hotelCount}</div>
                    <div class="text-muted"><i class="fas fa-hotel"></i> Hôtels</div>
                </div>
            </div>
            <div class="col-md-3">
                <div class="stats-card">
                    <div class="stats-number text-success">${circuitCount}</div>
                    <div class="text-muted"><i class="fas fa-map-marked-alt"></i> Circuits</div>
                </div>
            </div>
        </div>

        <!-- Filtres -->
        <div class="filter-section">
            <form method="get" action="/gerer" class="row g-3 align-items-end">
                <div class="col-md-3">
                    <label class="form-label fw-bold">Type d'offre</label>
                    <select name="type" id="type" class="form-select">
                        <option value="">Tous les types</option>
                        <option value="FLIGHT" ${param.type == 'FLIGHT' ? 'selected' : ''}>Vol</option>
                        <option value="HOTEL" ${param.type == 'HOTEL' ? 'selected' : ''}>Hôtel</option>
                        <option value="CIRCUIT" ${param.type == 'CIRCUIT' ? 'selected' : ''}>Circuit</option>
                    </select>
                </div>
                <div class="col-md-3">
                    <label class="form-label fw-bold">Statut</label>
                    <select name="status" class="form-select">
                        <option value="">Tous les statuts</option>
                        <option value="active" ${param.status == 'active' ? 'selected' : ''}>Actif</option>
                        <option value="inactive" ${param.status == 'inactive' ? 'selected' : ''}>Inactif</option>
                    </select>
                </div>
                <div class="col-md-4">
                    <label class="form-label fw-bold">Rechercher</label>
                    <input type="text" name="search" class="form-control" placeholder="Titre, description..." value="${param.search}">
                </div>
                <div class="col-md-2">
                    <button type="submit" class="btn btn-primary w-100">
                        <i class="fas fa-search"></i> Filtrer
                    </button>
                </div>
            </form>
        </div>

        <!-- Liste des offres -->
        <div class="table-responsive">
            <table class="table table-hover align-middle">
                <thead>
                    <tr>
                        <th>Image</th>
                        <th>Titre</th>
                        <th>Type</th>
                        <th>Destination</th>
                        <th>Prix de base</th>
                        <th>Statut</th>
                        <th>Date création</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="offer" items="${offers}">
                        <tr>
                            <td>
                                <c:choose>
                                    <c:when test="${not empty offer.imageUrl}">
                                        <img src="${offer.imageUrl}" alt="${offer.title}" class="offer-image">
                                    </c:when>
                                    <c:otherwise>
                                        <div class="offer-image bg-secondary d-flex align-items-center justify-content-center">
                                            <i class="fas fa-image text-white"></i>
                                        </div>
                                    </c:otherwise>
                                </c:choose>
                            </td>
                            <td>
                                <strong>${offer.title}</strong>
                                <br>
                                <small class="text-muted">${offer.description != null && offer.description.length() > 50 ? offer.description.substring(0, 50).concat('...') : offer.description}</small>
                            </td>
                            <td>
                                <c:choose>
                                    <%-- PAR CETTE LIGNE --%>
									<c:when test="${offer.type == 'VOL'}">
                                        <span class="offer-type-badge badge-flight">
                                            <i class="fas fa-plane"></i> Vol
                                        </span>
                                    </c:when>
                                    <c:when test="${offer.type == 'HOTEL'}">
                                        <span class="offer-type-badge badge-hotel">
                                            <i class="fas fa-hotel"></i> Hôtel
                                        </span>
                                    </c:when>
                                    <c:otherwise>
                                        <span class="offer-type-badge badge-circuit">
                                            <i class="fas fa-map-marked-alt"></i> Circuit
                                        </span>
                                    </c:otherwise>
                                </c:choose>
                            </td>
                            <td>
                                <i class="fas fa-map-marker-alt text-danger"></i> 
                                ${offer.destination.city}, ${offer.destination.country}
                            </td>
                            <td class="fw-bold text-success">
                                <fmt:formatNumber value="${offer.basePrice}" type="currency" currencySymbol="€"/>
                            </td>
                            <td>
                                <span class="status-badge ${offer.active ? 'status-active' : 'status-inactive'}">
                                    ${offer.active ? 'Actif' : 'Inactif'}
                                </span>
                            </td>
                            <td>
                                <fmt:formatDate value="${offer.createdAt}" pattern="dd/MM/yyyy"/>
                            </td>
                            <td>
                                <button class="btn-action btn-edit" onclick="editOffer(${offer.id})" title="Modifier">
                                    <i class="fas fa-edit"></i>
                                </button>
                                <button class="btn-action btn-delete" onclick="deleteOffer(${offer.id}, '${offer.title}')" title="Supprimer">
                                    <i class="fas fa-trash"></i>
                                </button>
                            </td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty offers}">
                        <tr>
                            <td colspan="8" class="text-center py-5 text-muted">
                                <i class="fas fa-inbox fa-3x mb-3"></i>
                                <p>Aucune offre trouvée</p>
                            </td>
                        </tr>
                    </c:if>
                </tbody>
            </table>
        </div>
    </div>

    <!-- Modal Créer/Modifier Offre -->
    <div class="modal fade" id="offerModal" tabindex="-1">
        <div class="modal-dialog modal-xl">
            <div class="modal-content">
                <div class="modal-header">
                    <h5 class="modal-title" id="modalTitle">
                        <i class="fas fa-plus-circle"></i> Nouvelle Offre
                    </h5>
                    <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal"></button>
                </div>
             <form method="post" action="${pageContext.request.contextPath}/gerer">
                    <div class="modal-body">
                        <input type="hidden" name="action" id="formAction" value="create">
                        <input type="hidden" name="offerId" id="offerId">

                        <!-- Informations de base -->
                        <div class="form-section">
                            <div class="form-section-title">
                                <i class="fas fa-info-circle"></i> Informations de base
                            </div>
                            <div class="row g-3">
                                <div class="col-md-6">
                                    <label class="form-label fw-bold">Type d'offre <span class="text-danger">*</span></label>
                                    <select name="offerType" id="offerType" class="form-select" required onchange="toggleFields()">
                                        <option value="">Sélectionner un type</option>
                                        <option value="FLIGHT">Vol</option>
                                        <option value="HOTEL">Hôtel</option>
                                        <option value="CIRCUIT">Circuit</option>
                                    </select>
                                </div>
                                <div class="col-md-6">
                                    <label class="form-label fw-bold">Destination <span class="text-danger">*</span></label>
                                    <select name="destinationId" class="form-select" required>
                                        <option value="">Sélectionner une destination</option>
                                        <c:forEach var="dest" items="${destinations}">
                                            <option value="${dest.id}">${dest.city}, ${dest.country}</option>
                                        </c:forEach>
                                    </select>
                                </div>
                                <div class="col-md-12">
                                    <label class="form-label fw-bold">Titre <span class="text-danger">*</span></label>
                                    <input type="text" name="title" id="title" class="form-control" required maxlength="255">
                                </div>
                                <div class="col-md-12">
                                    <label class="form-label fw-bold">Description</label>
                                    <textarea name="description" id="description" class="form-control" rows="3"></textarea>
                                </div>
                                <div class="col-md-6">
                                    <label class="form-label fw-bold">Prix de base (€) <span class="text-danger">*</span></label>
                                    <input type="number" name="basePrice" id="basePrice" class="form-control" step="0.01" min="0" required>
                                </div>
                                <div class="col-md-6">
                                    <label class="form-label fw-bold">URL de l'image</label>
                                    <input type="url" name="imageUrl" id="imageUrl" class="form-control" maxlength="500">
                                </div>
                                <div class="col-md-12">
                                    <div class="form-check">
                                        <input type="checkbox" name="active" id="active" class="form-check-input" checked>
                                        <label class="form-check-label fw-bold" for="active">
                                            Offre active
                                        </label>
                                    </div>
                                </div>
                            </div>
                        </div>

                        <!-- Champs spécifiques VOL -->
                        <div id="flightFields" class="form-section dynamic-fields">
                            <div class="form-section-title">
                                <i class="fas fa-plane"></i> Informations Vol
                            </div>
                            <div class="row g-3">
                                <div class="col-md-6">
                                    <label class="form-label fw-bold">Compagnie aérienne</label>
                                    <input type="text" name="airline" id="airline" class="form-control" maxlength="100">
                                </div>
                                <div class="col-md-6">
                                    <label class="form-label fw-bold">Numéro de vol</label>
                                    <input type="text" name="flightNumber" id="flightNumber" class="form-control" maxlength="20">
                                </div>
                                <div class="col-md-6">
                                    <label class="form-label fw-bold">Aéroport de départ</label>
                                    <input type="text" name="departureAirport" id="departureAirport" class="form-control" maxlength="100">
                                </div>
                                <div class="col-md-6">
                                    <label class="form-label fw-bold">Heure de départ</label>
                                    <input type="datetime-local" name="departureTime" id="departureTime" class="form-control">
                                </div>
                                <div class="col-md-6">
                                    <label class="form-label fw-bold">Aéroport d'arrivée</label>
                                    <input type="text" name="arrivalAirport" id="arrivalAirport" class="form-control" maxlength="100">
                                </div>
                                <div class="col-md-6">
                                    <label class="form-label fw-bold">Heure d'arrivée</label>
                                    <input type="datetime-local" name="arrivalTime" id="arrivalTime" class="form-control">
                                </div>
                                <div class="col-md-12">
                                    <label class="form-label fw-bold">Classe</label>
                                    <select name="flightClass" id="flightClass" class="form-select">
                                        <option value="">Sélectionner</option>
                                        <option value="ECONOMY">Économique</option>
                                        <option value="BUSINESS">Affaires</option>
                                        <option value="FIRST">Première classe</option>
                                    </select>
                                </div>
                            </div>
                        </div>

                        <!-- Champs spécifiques HOTEL -->
                        <div id="hotelFields" class="form-section dynamic-fields">
                            <div class="form-section-title">
                                <i class="fas fa-hotel"></i> Informations Hôtel
                            </div>
                            <div class="row g-3">
                                <div class="col-md-6">
                                    <label class="form-label fw-bold">Nom de l'hôtel</label>
                                    <input type="text" name="hotelName" id="hotelName" class="form-control" maxlength="255">
                                </div>
                                <div class="col-md-6">
                                    <label class="form-label fw-bold">Étoiles</label>
                                    <select name="stars" id="stars" class="form-select">
                                        <option value="">Sélectionner</option>
                                        <option value="1">1 étoile</option>
                                        <option value="2">2 étoiles</option>
                                        <option value="3">3 étoiles</option>
                                        <option value="4">4 étoiles</option>
                                        <option value="5">5 étoiles</option>
                                    </select>
                                </div>
                                <div class="col-md-12">
                                    <label class="form-label fw-bold">Adresse</label>
                                    <input type="text" name="address" id="address" class="form-control" maxlength="500">
                                </div>
                                <div class="col-md-12">
                                    <label class="form-label fw-bold">Équipements</label>
                                    <textarea name="amenities" id="amenities" class="form-control" rows="3" 
                                              placeholder="Ex: WiFi, Piscine, Restaurant, Spa..."></textarea>
                                </div>
                            </div>
                        </div>

                        <!-- Champs spécifiques CIRCUIT -->
                        <div id="circuitFields" class="form-section dynamic-fields">
                            <div class="form-section-title">
                                <i class="fas fa-map-marked-alt"></i> Informations Circuit
                            </div>
                            <div class="row g-3">
                                <div class="col-md-6">
                                    <label class="form-label fw-bold">Durée (jours)</label>
                                    <input type="number" name="durationDays" id="durationDays" class="form-control" min="1">
                                </div>
                                <div class="col-md-6">
                                    <label class="form-label fw-bold">Difficulté</label>
                                    <select name="difficulty" id="difficulty" class="form-select">
                                        <option value="">Sélectionner</option>
                                        <option value="EASY">Facile</option>
                                        <option value="MODERATE">Modéré</option>
                                        <option value="DIFFICULT">Difficile</option>
                                        <option value="EXPERT">Expert</option>
                                    </select>
                                </div>
                            </div>
                        </div>
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">
                            <i class="fas fa-times"></i> Annuler
                        </button>
                        <button type="submit" class="btn btn-primary">
                            <i class="fas fa-save"></i> Enregistrer
                        </button>
                    </div>
                </form>
            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    <script>
        // Afficher/masquer les champs selon le type d'offre
        function toggleFields() {
            const offerType = document.getElementById('type').value;
            document.querySelectorAll('.dynamic-fields').forEach(el => el.classList.remove('active'));
            
            if (offerType === 'FLIGHT') {
                document.getElementById('flightFields').classList.add('active');
            } else if (offerType === 'HOTEL') {
                document.getElementById('hotelFields').classList.add('active');
            } else if (offerType === 'CIRCUIT') {
                document.getElementById('circuitFields').classList.add('active');
            }
        }


        document.getElementById('offerForm').addEventListener('submit', function(e) {
            const type = document.getElementById('type').value;
            
            // ✅ VÉRIFICATION CLIENT
            if (!type) {
                e.preventDefault(); // Bloque l'envoi
                alert('⚠️ VOUS DEVEZ SÉLECTIONNER UN TYPE D\'OFFRE !');
                document.getElementById('type').focus();
                return false;
            }
            
            // Debug : affiche ce qui va être envoyé
            console.log('=== FORMULAIRE À ENVOYER ===');
            console.log('type:', type);
            console.log('title:', document.querySelector('[name="title"]').value);
            console.log('destination:', document.querySelector('[name="destinationId"]').value);
            
            return true; // Permet l'envoi
        });

        

        // Réinitialiser le formulaire
        function resetForm() {
            document.getElementById('offerForm').reset();
            document.getElementById('formAction').value = 'create';
            document.getElementById('offerId').value = '';
            document.getElementById('modalTitle').innerHTML = '<i class="fas fa-plus-circle"></i> Nouvelle Offre';
            document.querySelectorAll('.dynamic-fields').forEach(el => el.classList.remove('active'));
        }

        // Modifier une offre
        function editOffer(offerId) {
            fetch('gerer?action=getOffer&id=' + offerId)
                .then(response => response.json())
                .then(offer => {
                    document.getElementById('formAction').value = 'update';
                    document.getElementById('offerId').value = offer.id;
                    document.getElementById('modalTitle').innerHTML = '<i class="fas fa-edit"></i> Modifier l\'offre';
                    
                    // Remplir les champs de base
                    document.getElementById('type').value = offer.offerType;
                    document.querySelector('[name="destinationId"]').value = offer.destination.id;
                    document.getElementById('title').value = offer.title;
                    document.getElementById('description').value = offer.description || '';
                    document.getElementById('basePrice').value = offer.basePrice;
                    document.getElementById('imageUrl').value = offer.imageUrl || '';
                    document.getElementById('active').checked = offer.active;
                    
                    // Afficher les champs spécifiques
                    toggleFields();
                    
                    // Remplir les champs spécifiques selon le type
                    if (offer.type === 'FLIGHT') {
                        document.getElementById('airline').value = offer.airline || '';
                        document.getElementById('flightNumber').value = offer.flightNumber || '';
                        document.getElementById('departureAirport').value = offer.departureAirport || '';
                        document.getElementById('arrivalAirport').value = offer.arrivalAirport || '';
                        document.getElementById('flightClass').value = offer.flightClass || '';
                        if (offer.departureTime) {
                            document.getElementById('departureTime').value = formatDateTimeForInput(offer.departureTime);
                        }
                        if (offer.arrivalTime) {
                            document.getElementById('arrivalTime').value = formatDateTimeForInput(offer.arrivalTime);
                        }
                    } else if (offer.type === 'HOTEL') {
                        document.getElementById('hotelName').value = offer.hotelName || '';
                        document.getElementById('stars').value = offer.stars || '';
                        document.getElementById('address').value = offer.address || '';
                        document.getElementById('amenities').value = offer.amenities || '';
                    } else if (offer.type === 'CIRCUIT') {
                        document.getElementById('durationDays').value = offer.durationDays || '';
                        document.getElementById('difficulty').value = offer.difficulty || '';
                    }
                    
                    // Ouvrir le modal
                    new bootstrap.Modal(document.getElementById('offerModal')).show();
                })
                .catch(error => {
                    console.error('Erreur:', error);
                    alert('Erreur lors du chargement de l\'offre');
                });
        }

        // Supprimer une offre
        function deleteOffer(offerId, title) {
            if (confirm('Êtes-vous sûr de vouloir supprimer l\'offre "' + title + '" ?')) {
                window.location.href = 'gerer?action=delete&id=' + offerId;
            }
        }

        // Formater la date pour l'input datetime-local
        function formatDateTimeForInput(dateString) {
            const date = new Date(dateString);
            const year = date.getFullYear();
            const month = String(date.getMonth() + 1).padStart(2, '0');
            const day = String(date.getDate()).padStart(2, '0');
            const hours = String(date.getHours()).padStart(2, '0');
            const minutes = String(date.getMinutes()).padStart(2, '0');
            return `${year}-${month}-${day}T${hours}:${minutes}`;
        }
    </script>
</body>
</html>