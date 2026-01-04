<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Destinations - VoyageConnect</title>
    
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

        .hero {
            background: linear-gradient(135deg, rgba(16, 185, 129, 0.8), rgba(37, 99, 235, 0.8));
            color: white;
            padding: 60px 0;
            text-align: center;
        }

        .page-title {
            font-family: 'Playfair Display', serif;
            font-size: 48px;
            font-weight: 700;
            margin-bottom: 15px;
        }

        .page-subtitle {
            font-size: 18px;
            opacity: 0.9;
            margin-bottom: 30px;
        }

        .destination-card {
            background: white;
            border-radius: 15px;
            overflow: hidden;
            box-shadow: 0 5px 20px rgba(0, 0, 0, 0.1);
            margin-bottom: 30px;
            transition: all 0.3s ease;
        }

        .destination-card:hover {
            transform: translateY(-10px);
            box-shadow: 0 20px 50px rgba(0, 0, 0, 0.15);
        }

        .destination-image {
            width: 100%;
            height: 250px;
            object-fit: cover;
        }

        .destination-content {
            padding: 20px;
        }

        .destination-name {
            font-family: 'Playfair Display', serif;
            font-size: 24px;
            font-weight: 600;
            margin-bottom: 10px;
            color: var(--dark-color);
        }

        .destination-description {
            color: #64748b;
            margin-bottom: 15px;
        }

        .destination-price {
            font-size: 20px;
            font-weight: 700;
            color: var(--primary-color);
            margin-bottom: 15px;
        }

        .btn-book {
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

        .btn-book:hover {
            transform: translateY(-2px);
            box-shadow: 0 8px 25px rgba(37, 99, 235, 0.3);
            color: white;
        }

        .section {
            padding: 60px 0;
        }

        .footer {
            background: var(--dark-color);
            color: white;
            padding: 60px 0 30px;
        }

        @media (max-width: 768px) {
            .page-title {
                font-size: 36px;
            }
        }
    </style>
</head>
<body>
  <!-- Header Include -->
    <jsp:include page="fragments/header.jsp" />
 
 
    <!-- Hero Section -->
    <section class="hero">
        <div class="container">
            <h1 class="page-title">Découvrez nos destinations</h1>
            <p class="page-subtitle">Explorez les plus beaux endroits du monde</p>
        </div>
    </section>

    <!-- Destinations Section -->
    <section class="section">
        <div class="container">
            <div class="row">
                <div class="col-lg-4 col-md-6" data-aos="fade-up">
                    <div class="destination-card">
                        <img src="https://images.unsplash.com/photo-1502602898657-3e91760cbb34?ixlib=rb-4.0.3&auto=format&fit=crop&w=500&q=60" alt="Paris" class="destination-image">
                        <div class="destination-content">
                            <h3 class="destination-name">Paris</h3>
                            <p class="destination-description">La ville lumière, capitale de la France avec ses monuments historiques.</p>
                            <div class="destination-price">À partir de 299€</div>
                                                   <c:url value="/booking" var="link">
								  <c:param name="id" value="${u.id}"/>
								</c:url>
								
                            <a href="${link }" class="btn-book"><i class="fas fa-calendar-check me-2"></i>Réserver</a>
                        </div>
                    </div>
                </div>

                <div class="col-lg-4 col-md-6" data-aos="fade-up" data-aos-delay="100">
                    <div class="destination-card">
                        <img src="https://images.unsplash.com/photo-1539037116277-4db20889f2d4?ixlib=rb-4.0.3&auto=format&fit=crop&w=500&q=60" alt="Tokyo" class="destination-image">
                        <div class="destination-content">
                            <h3 class="destination-name">Tokyo</h3>
                            <p class="destination-description">Mélange de tradition et modernité au Japon. Une expérience inoubliable.</p>
                            <div class="destination-price">À partir de 799€</div>
                            <c:url value="/booking" var="link">
								  <c:param name="id" value="${u.id}"/>
								</c:url>
								
                            <a href="${link }" class="btn-book"><i class="fas fa-calendar-check me-2"></i>Réserver</a>
                        </div>
                    </div>
                </div>

                <div class="col-lg-4 col-md-6" data-aos="fade-up" data-aos-delay="200">
                    <div class="destination-card">
                        <img src="https://images.unsplash.com/photo-1512453979798-5ea266f8880c?ixlib=rb-4.0.3&auto=format&fit=crop&w=500&q=60" alt="Dubaï" class="destination-image">
                        <div class="destination-content">
                            <h3 class="destination-name">Dubaï</h3>
                            <p class="destination-description">Luxe et architecture moderne dans le désert des Émirats Arabes Unis.</p>
                            <div class="destination-price">À partir de 599€</div>
                            <c:url value="/booking" var="link">
								  <c:param name="id" value="${u.id}"/>
								</c:url>
								
                            <a href="${link }" class="btn-book"><i class="fas fa-calendar-check me-2"></i>Réserver</a>
                        </div>
                    </div>
                </div>

                <div class="col-lg-4 col-md-6" data-aos="fade-up" data-aos-delay="300">
                    <div class="destination-card">
                        <img src="https://images.unsplash.com/photo-1552832230-c0197dd311b5?ixlib=rb-4.0.3&auto=format&fit=crop&w=500&q=60" alt="Rome" class="destination-image">
                        <div class="destination-content">
                            <h3 class="destination-name">Rome</h3>
                            <p class="destination-description">L'Italie éternelle avec ses monuments antiques et sa gastronomie.</p>
                            <div class="destination-price">À partir de 349€</div>
                            <c:url value="/booking" var="link">
								  <c:param name="id" value="${u.id}"/>
								</c:url>
					
                            <a href="${link }" class="btn-book"><i class="fas fa-calendar-check me-2"></i>Réserver</a>
                        </div>
                    </div>
                </div>

                <div class="col-lg-4 col-md-6" data-aos="fade-up" data-aos-delay="400">
                    <div class="destination-card">
                        <img src="https://images.unsplash.com/photo-1506973035872-a4ec16b8e8d9?ixlib=rb-4.0.3&auto=format&fit=crop&w=500&q=60" alt="Sydney" class="destination-image">
                        <div class="destination-content">
                            <h3 class="destination-name">Sydney</h3>
                            <p class="destination-description">Australie magnifique avec son opéra et ses plages paradisiaques.</p>
                            <div class="destination-price">À partir de 899€</div>
                            <c:url value="/booking" var="link">
								  <c:param name="id" value="${u.id}"/>
								</c:url>
								
                            <a href="${link }" class="btn-book"><i class="fas fa-calendar-check me-2"></i>Réserver</a>
                        </div>
                    </div>
                </div>

                <div class="col-lg-4 col-md-6" data-aos="fade-up" data-aos-delay="500">
                    <div class="destination-card">
                        <img src="https://images.unsplash.com/photo-1492684223066-81342ee5ff30?ixlib=rb-4.0.3&auto=format&fit=crop&w=500&q=60" alt="New York" class="destination-image">
                        <div class="destination-content">
                            <h3 class="destination-name">New York</h3>
                            <p class="destination-description">La ville qui ne dort jamais avec ses gratte-ciels et Broadway.</p>
                            <div class="destination-price">À partir de 649€</div>
                             
                              <c:url value="/booking" var="link">
								  <c:param name="id" value="${u.id}"/>
								</c:url>
						
                            <a href="${link }" class="btn-book"><i class="fas fa-calendar-check me-2"></i>Réserver</a>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </section>
 <!-- Header Include -->
    <jsp:include page="fragments/footer.jsp" />

    <!-- Bootstrap JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
    
    <!-- AOS Animation -->
    <script src="https://unpkg.com/aos@2.3.1/dist/aos.js"></script>
    
    <script>
        AOS.init({
            duration: 800,
            once: true,
            offset: 100
        });
    </script>
</body>
</html>
