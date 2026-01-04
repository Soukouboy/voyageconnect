<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Résultats de recherche - VoyageConnect</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&family=Playfair+Display:wght@400;500;600;700&display=swap" rel="stylesheet">
    <style>
        :root { --primary-color: #2563eb; --dark-color: #1e293b; --light-color: #f8fafc; --gradient-primary: linear-gradient(135deg, #667eea 0%, #764ba2 100%); }
        body { font-family: 'Poppins', sans-serif; background: var(--light-color); }
        .navbar { background: white !important; box-shadow: 0 2px 20px rgba(0,0,0,0.1); }
        .navbar-brand { font-family: 'Playfair Display', serif; font-size: 28px; font-weight: 700; color: var(--primary-color) !important; }
        .hero { background: var(--gradient-primary); color: white; padding: 40px 0; text-align: center; }
        .page-title { font-family: 'Playfair Display', serif; font-size: 36px; font-weight: 700; }
        .section { padding: 40px 0; }
        .result-card { background: white; border-radius: 15px; padding: 20px; box-shadow: 0 5px 20px rgba(0,0,0,0.1); margin-bottom: 20px; transition: all 0.3s ease; }
        .result-card:hover { box-shadow: 0 10px 40px rgba(0,0,0,0.15); }
        .result-image { width: 150px; height: 150px; object-fit: cover; border-radius: 10px; }
        .result-title { font-size: 20px; font-weight: 700; color: var(--dark-color); margin-bottom: 5px; }
        .result-price { font-size: 22px; font-weight: 700; color: var(--primary-color); }
        .btn-book { background: var(--gradient-primary); color: white; border: none; padding: 10px 20px; border-radius: 8px; font-weight: 600; transition: all 0.3s ease; }
        .btn-book:hover { transform: translateY(-2px); color: white; }
        .footer { background: var(--dark-color); color: white; padding: 40px 0 20px; }
    </style>
</head>
<body>
    <nav class="navbar navbar-expand-lg">
        <div class="container">
            <a class="navbar-brand" href="index.jsp"><i class="fas fa-plane"></i> VoyageConnect</a>
            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav"><span class="navbar-toggler-icon"></span></button>
            <div class="collapse navbar-collapse" id="navbarNav">
                <ul class="navbar-nav ms-auto">
                    <li class="nav-item"><a class="nav-link" href="index.jsp">Accueil</a></li>
                </ul>
            </div>
        </div>
    </nav>

    <section class="hero">
        <div class="container">
            <h1 class="page-title">Résultats de recherche</h1>
            <p style="font-size: 16px; opacity: 0.9;">Nous avons trouvé 12 résultats correspondant à votre recherche</p>
        </div>
    </section>

    <section class="section">
        <div class="container">
            <div class="row">
                <div class="col-lg-3">
                    <div style="background: white; border-radius: 15px; padding: 20px; box-shadow: 0 5px 20px rgba(0,0,0,0.1); position: sticky; top: 20px;">
                        <h5 style="margin-bottom: 15px; color: var(--dark-color);">Filtres</h5>
                        <div style="margin-bottom: 15px;">
                            <label style="font-weight: 600; margin-bottom: 8px; display: block;">Type</label>
                            <div class="form-check">
                                <input type="checkbox" class="form-check-input" id="hotel" name="type" value="hotel">
                                <label class="form-check-label" for="hotel">Hôtel</label>
                            </div>
                            <div class="form-check">
                                <input type="checkbox" class="form-check-input" id="vol" name="type" value="vol">
                                <label class="form-check-label" for="vol">Vol</label>
                            </div>
                            <div class="form-check">
                                <input type="checkbox" class="form-check-input" id="circuit" name="type" value="circuit">
                                <label class="form-check-label" for="circuit">Circuit</label>
                            </div>
                        </div>
                        <div style="margin-bottom: 15px;">
                            <label style="font-weight: 600; margin-bottom: 8px; display: block;">Prix</label>
                            <input type="range" class="form-range" min="0" max="2000">
                        </div>
                        <button style="background: var(--primary-color); color: white; width: 100%; border: none; padding: 10px; border-radius: 8px; font-weight: 600;">Appliquer</button>
                    </div>
                </div>

                <div class="col-lg-9">
         <c:forEach items="${destinations}" var="d" varStatus="loop">
	    	<div class="result-card">
	        <div style="display: flex; gap: 20px;">
	            <img src="${d.imageUrl}" alt="${d.nom}" class="result-image">

            <div style="flex: 1;">
                <h4 class="result-title">${d.nom}</h4>
                <p style="color:#64748b;font-size:14px;margin-bottom:10px;">
                    <i class="fas fa-map-marker-alt"></i> ${d.ville}, ${d.pays}
                </p>

                <p style="color:#64748b;margin-bottom:10px;">${d.description}</p>

                <div style="display:flex;justify-content:space-between;align-items:center;">
                    <div class="result-price">À partir de ${d.minPrice}€</div>

                    <!-- Génération du lien dynamique -->
                    <c:url value="/booking" var="link">
                        <c:param name="id" value="${d.id}"/>
                    </c:url>

                    <a href="${link}" class="btn-book">
                        <i class="fas fa-calendar-check me-2"></i> Réserver
                    </a>
                </div>
            </div>
        </div>
    </div>
</c:forEach>

                </div>
            </div>
        </div>
    </section>

    <footer class="footer">
        <div class="container">
            <p>&copy; 2024 VoyageConnect. Tous droits réservés.</p>
        </div>
    </footer>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
