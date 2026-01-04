<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Vols - VoyageConnect</title>
    
    <!-- Bootstrap CSS -->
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
            padding: 60px 0;
            text-align: center;
        }

        .page-title {
            font-family: 'Playfair Display', serif;
            font-size: 48px;
            font-weight: 700;
        }

        .section {
            padding: 60px 0;
        }

        .flight-card {
            background: white;
            border-radius: 15px;
            padding: 25px;
            margin-bottom: 20px;
            box-shadow: 0 5px 20px rgba(0, 0, 0, 0.1);
            transition: all 0.3s ease;
        }

        .flight-card:hover {
            box-shadow: 0 10px 40px rgba(0, 0, 0, 0.15);
        }

        .flight-header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 15px;
        }

        .flight-route {
            font-size: 20px;
            font-weight: 700;
            color: var(--dark-color);
        }

        .flight-price {
            font-size: 24px;
            font-weight: 700;
            color: var(--primary-color);
        }

        .flight-time {
            color: #64748b;
            font-size: 14px;
        }

        .btn-book-flight {
            background: var(--gradient-primary);
            color: white;
            border: none;
            padding: 12px 25px;
            border-radius: 10px;
            font-weight: 600;
            transition: all 0.3s ease;
        }

        .btn-book-flight:hover {
            transform: translateY(-2px);
        }

        .footer {
            background: var(--dark-color);
            color: white;
            padding: 60px 0 30px;
        }
    </style>
</head>
<body>
    <!-- Header Include -->
    <jsp:include page="/WEB-INF/views/fragments/header.jsp" />


    <!-- Hero Section -->
    <section class="hero">
        <div class="container">
            <h1 class="page-title">Recherchez vos vols</h1>
            <p style="font-size: 18px; opacity: 0.9;">Trouvez les meilleures offres de vols</p>
        </div>
    </section>

    <!-- Flights Section -->
    <section class="section">
        <div class="container">
            <div class="row">
                <div class="col-md-8">
                    <h3 style="margin-bottom: 30px; color: var(--dark-color);">Vols disponibles</h3>
                    
                    <div class="flight-card">
                        <div class="flight-header">
                            <div>
                                <div class="flight-route">Paris → Tokyo</div>
                                <div class="flight-time"><i class="fas fa-clock"></i> 12h 30m</div>
                            </div>
                            <div class="text-end">
                                <div class="flight-price">599€</div>
                                <button class="btn-book-flight"><i class="fas fa-check"></i> Sélectionner</button>
                            </div>
                        </div>
                    </div>

                    <div class="flight-card">
                        <div class="flight-header">
                            <div>
                                <div class="flight-route">Paris → New York</div>
                                <div class="flight-time"><i class="fas fa-clock"></i> 8h 15m</div>
                            </div>
                            <div class="text-end">
                                <div class="flight-price">449€</div>
                                <button class="btn-book-flight"><i class="fas fa-check"></i> Sélectionner</button>
                            </div>
                        </div>
                    </div>

                    <div class="flight-card">
                        <div class="flight-header">
                            <div>
                                <div class="flight-route">Paris → Dubaï</div>
                                <div class="flight-time"><i class="fas fa-clock"></i> 6h 45m</div>
                            </div>
                            <div class="text-end">
                                <div class="flight-price">389€</div>
                                <button class="btn-book-flight"><i class="fas fa-check"></i> Sélectionner</button>
                            </div>
                        </div>
                    </div>
                </div>

                <div class="col-md-4">
                    <div style="background: white; border-radius: 15px; padding: 25px; box-shadow: 0 5px 20px rgba(0,0,0,0.1);">
                        <h5 style="margin-bottom: 20px; color: var(--dark-color);">Filtres</h5>
                        
                        <div style="margin-bottom: 20px;">
                            <label class="form-label">Classe</label>
                            <select class="form-control">
                                <option>Économique</option>
                                <option>Affaires</option>
                                <option>Première</option>
                            </select>
                        </div>

                        <div style="margin-bottom: 20px;">
                            <label class="form-label">Prix max</label>
                            <input type="range" class="form-range" min="0" max="1000" value="500">
                            <small style="color: #64748b;">Jusqu'à 500€</small>
                        </div>

                        <button style="background: var(--primary-color); color: white; width: 100%; border: none; padding: 12px; border-radius: 10px; font-weight: 600;">Appliquer</button>
                    </div>
                </div>
            </div>
        </div>
    </section>

       <!-- Header Include -->
    <jsp:include page="/WEB-INF/views/fragments/footer.jsp" />



    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
