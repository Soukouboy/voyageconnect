<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Réserver - ${offer.title} | VoyageConnect</title>
    
    <!-- CSS Externes -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&family=Playfair+Display:wght@400;500;600;700&display=swap" rel="stylesheet">
    
    <style>
        :root {
            --primary-color: #2563eb;
            --dark-color: #1e293b;
            --light-color: #f8fafc;
            --gradient-primary: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            --shadow: 0 8px 32px rgba(0, 0, 0, 0.1);
        }

        body {
            font-family: 'Poppins', sans-serif;
            background: var(--light-color);
        }

        .navbar {
            background: white !important;
            box-shadow: 0 2px 20px rgba(0, 0, 0, 0.1);
        }

        .navbar-brand {
            font-family: 'Playfair Display', serif;
            font-size: 28px;
            font-weight: 700;
            color: var(--primary-color) !important;
        }

        .hero {
            background: var(--gradient-primary);
            color: white;
            padding: 40px 0;
            text-align: center;
        }

        .section {
            padding: 40px 0;
        }

        .form-card {
            background: white;
            border-radius: 15px;
            padding: 30px;
            box-shadow: var(--shadow);
            margin-bottom: 25px;
        }

        .form-label {
            font-weight: 600;
            color: var(--dark-color);
        }

        .form-control:focus {
            border-color: var(--primary-color);
            box-shadow: 0 0 0 0.2rem rgba(37, 99, 235, 0.25);
        }

        /* Résumé de l'offre */
        .offer-summary {
            background: linear-gradient(135deg, #f8fafc 0%, #e2e8f0 100%);
            border-radius: 15px;
            padding: 25px;
            margin-bottom: 25px;
        }

        .price-summary {
            background: white;
            border-radius: 10px;
            padding: 20px;
            box-shadow: var(--shadow);
        }

        .price-item {
            display: flex;
            justify-content: space-between;
            margin-bottom: 10px;
            padding-bottom: 5px;
            border-bottom: 1px dashed #e2e8f0;
        }

        .total-price {
            border-top: 2px solid var(--primary-color);
            padding-top: 15px;
            margin-top: 15px;
            font-weight: 700;
            color: var(--primary-color);
            font-size: 1.2rem;
        }

        .btn-confirm {
            background: var(--gradient-primary);
            color: white;
            border: none;
            padding: 15px 30px;
            border-radius: 10px;
            font-weight: 600;
            width: 100%;
            transition: all 0.3s ease;
        }

        .btn-confirm:hover {
            transform: translateY(-2px);
            color: white;
        }

        .btn-confirm:disabled {
            opacity: 0.6;
            cursor: not-allowed;
            transform: none;
        }
    </style>
</head>
<body>
    <%-- Chargement de l'offre depuis le servlet --%>
    <c:if test="${empty offer}">
        <div class="alert alert-danger m-4">
            Aucune offre trouvée. <a href="${pageContext.request.contextPath}/" class="alert-link">Retour à l'accueil</a>
        </div>
    </c:if>

    <c:if test="${not empty offer}">
        <!-- Header -->
        <jsp:include page="fragments/header.jsp" />

        <!-- Hero -->
        <section class="hero">
            <div class="container">
                <h1 class="page-title">Finaliser votre réservation</h1>
                <p class="lead mt-2">${offer.title} - ${offer.destination.city}, ${offer.destination.country}</p>
            </div>
        </section>

        <!-- Contenu -->
        <section class="section">
            <div class="container">
                <div class="row">
                    <%-- Colonne gauche : Formulaire --%>
                    <div class="col-lg-8">
                        <!-- Résumé de l'offre -->
                        <div class="offer-summary">
                            <div class="row align-items-center">
                                <div class="col-md-3">
                                    <img src="${not empty offer.imageUrl ? offer.imageUrl : 'https://images.unsplash.com/photo-1488646953014-85cb44e25828?w=1935'}" 
                                         alt="${offer.title}" class="img-fluid rounded">
                                </div>
                                <div class="col-md-9">
                                    <h4 class="mb-2">${offer.title}</h4>
                                    <p class="text-muted mb-2">${offer.description}</p>
                                    <div class="d-flex gap-3 text-muted small">
                                        <span><i class="fas fa-map-marker-alt me-1"></i>${offer.destination.city}, ${offer.destination.country}</span>
                                        <span><i class="fas fa-tag me-1"></i>${offer.type}</span>
                                    </div>
                                </div>
                            </div>
                        </div>

                        <!-- Formulaire du voyageur -->
                        <div class="form-card">
                            <h4 class="mb-3"><i class="fas fa-user-circle me-2"></i>Informations du voyageur</h4>
                            
                            <%-- On utilise l'utilisateur connecté pour pré-remplir --%>
                            <c:set var="user" value="${sessionScope.user}"/>
                            
                            <form id="bookingForm" action="${pageContext.request.contextPath}/payment" method="post">
                                <%-- CHAMPS CACHÉS --%>
                                <input type="hidden" name="offerId" value="${offer.id}">
                                <input type="hidden" name="userId" value="${user.id}">
                                <input type="hidden" name="totalPrice" id="hiddenTotalPrice" value="${offer.basePrice}">

                                <div class="row">
                                    <div class="col-md-6 mb-3">
                                        <label class="form-label">Prénom <span class="text-danger">*</span></label>
                                        <input type="text" class="form-control" name="firstName" 
                                               value="${user.firstName}" placeholder="Votre prénom" required>
                                    </div>
                                    <div class="col-md-6 mb-3">
                                        <label class="form-label">Nom <span class="text-danger">*</span></label>
                                        <input type="text" class="form-control" name="lastName" 
                                               value="${user.lastName}" placeholder="Votre nom" required>
                                    </div>
                                </div>

                                <div class="mb-3">
                                    <label class="form-label">Email <span class="text-danger">*</span></label>
                                    <input type="email" class="form-control" name="email" 
                                           value="${user.email}" placeholder="votre@email.com" required>
                                </div>

                                <div class="mb-3">
                                    <label class="form-label">Téléphone <span class="text-danger">*</span></label>
                                    <input type="tel" class="form-control" name="phone" 
                                           value="${user.number}" placeholder="+33 6 12 34 56 78" required>
                                </div>

                                <div class="mb-3">
                                    <label class="form-label">Nombre de personnes <span class="text-danger">*</span></label>
                                    <select class="form-select" name="persons" id="personsSelect" required>
                                        <option value="1" selected>1 personne</option>
                                        <option value="2">2 personnes</option>
                                        <option value="3">3 personnes</option>
                                        <option value="4">4 personnes</option>
                                        <option value="5">5 personnes</option>
                                    </select>
                                </div>

                                <div class="mb-3">
                                    <label class="form-label">Date de début <span class="text-danger">*</span></label>
                                    <input type="date" class="form-control" name="startDate" 
                                           min="${searchStartDate}" required onchange="updateEndDate()">
                                </div>

                                <div class="mb-3">
                                    <label class="form-label">Date de fin <span class="text-danger">*</span></label>
                                    <input type="date" class="form-control" name="endDate" id="endDate" >
                                </div>

                                <hr class="my-4">

                                <!-- Paiement -->
                                <h4 class="mb-3"><i class="fas fa-credit-card me-2"></i>Informations de paiement</h4>
                                
                                <div class="mb-3">
                                    <label class="form-label">Numéro de carte <span class="text-danger">*</span></label>
                                    <input type="text" class="form-control" name="cardNumber" 
                                           placeholder="1234 5678 9012 3456" maxlength="19" required>
                                </div>

                                <div class="row">
                                    <div class="col-md-6 mb-3">
                                        <label class="form-label">Date d'expiration <span class="text-danger">*</span></label>
                                        <input type="month" class="form-control" name="cardExpiry" required>
                                    </div>
                                    <div class="col-md-6 mb-3">
                                        <label class="form-label">CVV <span class="text-danger">*</span></label>
                                        <input type="text" class="form-control" name="cvv" 
                                               placeholder="123" maxlength="3" required>
                                    </div>
                                </div>

                                <div class="form-check mb-4">
                                    <input type="checkbox" class="form-check-input" id="terms" name="terms" required>
                                    <label class="form-check-label" for="terms">
                                        J'accepte les <a href="#" class="text-decoration-none">conditions générales</a> 
                                        et la <a href="#" class="text-decoration-none">politique de confidentialité</a>
                                    </label>
                                </div>

                                <button type="submit" class="btn-confirm" id="submitBtn">
                                    <i class="fas fa-lock me-2"></i>Confirmer et payer
                                </button>

                                <p class="text-center text-muted small mt-3">
                                    <i class="fas fa-shield-alt me-1"></i>Paiement sécurisé SSL 256-bit
                                </p>
                            </form>
                        </div>
                    </div>

                    <%-- Colonne droite : Résumé + Prix --%>
                    <div class="col-lg-4">
                        <%-- Détails de l'offre --%>
                        <div class="form-card">
                            <h5 class="mb-3"><i class="fas fa-info-circle me-2"></i>Détails de l'offre</h5>
                            <div class="text-center mb-3">
                                <img src="${not empty offer.imageUrl ? offer.imageUrl : 'https://images.unsplash.com/photo-1488646953014-85cb44e25828?w=1935'}" 
                                     alt="${offer.title}" class="img-fluid rounded">
                            </div>
                            <h6 class="fw-bold">${offer.title}</h6>
                            <p class="text-muted small">${offer.description}</p>
                            <hr>
                            <div class="text-muted mb-2">
                                <i class="fas fa-map-marker-alt me-2"></i>
                                <strong>${offer.destination.city}, ${offer.destination.country}</strong>
                            </div>
                            <c:if test="${offer.type eq 'Hotel' and not empty offer.stars}">
                                <div class="text-muted mb-2">
                                    <i class="fas fa-star me-2"></i>
                                    <strong>${offer.stars} étoiles</strong>
                                </div>
                            </c:if>
                            <c:if test="${offer.type eq 'Circuit' and not empty offer.durationDays}">
                                <div class="text-muted mb-2">
                                    <i class="fas fa-clock me-2"></i>
                                    <strong>${offer.durationDays} jours</strong>
                                </div>
                            </c:if>
                        </div>

                        <%-- Récapitulatif des prix --%>
                        <div class="form-card">
                            <h5 class="mb-3"><i class="fas fa-receipt me-2"></i>Récapitulatif</h5>
                            <div class="price-summary">
                                <div class="price-item">
                                    <span>Prix unitaire</span>
                                    <span id="unitPrice">
                                        <fmt:formatNumber value="${offer.basePrice}" type="currency" currencySymbol="MAD"/>
                                    </span>
                                </div>
                                <div class="price-item">
                                    <span>Nombre de personnes</span>
                                    <span id="personsCount">1</span>
                                </div>
                                <c:if test="${offer.type eq 'Hotel'}">
                                    <div class="price-item">
                                        <span>Nombre de nuits</span>
                                        <span id="nightsCount">-</span>
                                    </div>
                                </c:if>
                                <div class="price-item total-price">
                                    <span>Total</span>
                                    <span id="totalPriceDisplay">
                                        <fmt:formatNumber value="${offer.basePrice}" type="currency" currencySymbol="MAD"/>
                                    </span>
                                </div>
                            </div>

                            <%-- Bouton réserver --%>
                            <button type="button" class="btn-confirm" onclick="submitBooking()">
                                <i class="fas fa-lock me-2"></i>Confirmer et payer
                            </button>
                        </div>

                        <%-- Aide --%>
                        <div class="form-card">
                            <h6 class="mb-3"><i class="fas fa-question-circle me-2"></i>Besoin d'aide ?</h6>
                            <div class="text-muted small">
                                <p class="mb-2"><i class="fas fa-phone me-2"></i>+212 5 22 99 99 99</p>
                                <p class="mb-0"><i class="fas fa-envelope me-2"></i>support@voyageconnect.com</p>
                            </div>
                        </div>
                    </div>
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
        // Initialisation
        AOS.init({ duration: 300, once: true });
        
        // Variables globales
        const basePrice = parseFloat("${offer.basePrice}");
        const offerType = "${offer.type}";
        let persons = 1;
        
        // Calcul des nuits pour les hôtels
        function calculateNights() {
            const start = document.querySelector('input[name="startDate"]').value;
            const end = document.querySelector('input[name="endDate"]').value;
            
            if (start && end) {
                const startDate = new Date(start);
                const endDate = new Date(end);
                const diffTime = Math.abs(endDate - startDate);
                const diffDays = Math.ceil(diffTime / (1000 * 60 * 60 * 24));
                return diffDays > 0 ? diffDays : 1;
            }
            return 1;
        }
        
        // Mise à jour du prix total
        function updateTotalPrice() {
            const personsSelect = document.getElementById('personsSelect');
            persons = parseInt(personsSelect.value);
            
            let total = basePrice * persons;
            
            if (offerType === 'Hotel') {
                const nights = calculateNights();
                total = basePrice * nights * persons;
                document.getElementById('nightsCount').textContent = nights;
            }
            
            // Mise à jour de l'affichage
            document.getElementById('personsCount').textContent = persons;
            document.getElementById('totalPriceDisplay').textContent = 
                new Intl.NumberFormat('fr-FR', { style: 'currency', currency: 'MAD' }).format(total);
            
            // Mise à jour du champ caché
            document.getElementById('hiddenTotalPrice').value = total;
        }
        
        // Auto-update à chaque changement
        document.getElementById('personsSelect').addEventListener('change', updateTotalPrice);
        document.querySelector('input[name="startDate"]').addEventListener('change', updateTotalPrice);
        document.querySelector('input[name="endDate"]').addEventListener('change', updateTotalPrice);
        
        // Validation des dates
        function updateEndDate() {
            const startDate = document.querySelector('input[name="startDate"]').value;
            const endDateInput = document.getElementById('endDate');
            endDateInput.min = startDate;
            
            if (endDateInput.value && endDateInput.value < startDate) {
                endDateInput.value = '';
            }
        }
        
        // Soumission sécurisée du formulaire
        function submitBooking() {
            const form = document.getElementById('bookingForm');
            
            // Vérification simple
            if (!form.checkValidity()) {
                form.reportValidity();
                return;
            }
            
            // Désactiver le bouton pour éviter double-clic
            const submitBtn = document.getElementById('submitBtn');
            submitBtn.disabled = true;
            submitBtn.innerHTML = '<i class="fas fa-spinner fa-spin me-2"></i>Traitement...';
            
            // Soumettre le formulaire
            form.submit();
        }
        
        // Initialisation au chargement
        document.addEventListener('DOMContentLoaded', function() {
            // Définit la date minimum à aujourd'hui
            const today = new Date().toISOString().split('T')[0];
            document.querySelector('input[name="startDate"]').min = today;
            
            // Pré-calcule le prix initial
            updateTotalPrice();
        });
    </script>
</body>
</html>
</c:if>