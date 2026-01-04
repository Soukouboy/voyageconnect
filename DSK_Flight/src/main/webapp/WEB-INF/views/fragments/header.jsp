<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<!-- Navigation -->
<nav class="navbar navbar-expand-lg fixed-top">
    <div class="container">
        <a class="navbar-brand" href="${pageContext.request.contextPath}/home">
            <i class="fas fa-plane"></i> VoyageConnect
        </a>
        
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
            <span class="navbar-toggler-icon"></span>
        </button>
        
        <div class="collapse navbar-collapse" id="navbarNav">
            <ul class="navbar-nav ms-auto">
                <li class="nav-item">
                    <a class="nav-link ${param.activePage == 'home' ? 'active' : ''}" href="${pageContext.request.contextPath}/home">Accueil</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link ${param.activePage == 'destinations' ? 'active' : ''}" href="${pageContext.request.contextPath}/destinations">Destinations</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link ${param.activePage == 'flights' ? 'active' : ''}" href="${pageContext.request.contextPath}/flights">Vols</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link ${param.activePage == 'hotels' ? 'active' : ''}" href="${pageContext.request.contextPath}/hotels">Hôtels</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link ${param.activePage == 'circuits' ? 'active' : ''}" href="${pageContext.request.contextPath}/circuits">Circuits</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link ${param.activePage == 'contact' ? 'active' : ''}" href="${pageContext.request.contextPath}/contact">Contact</a>
                </li>
            </ul>
            
            <div class="d-flex ms-3">
                <c:choose>
                    <c:when test="${not empty sessionScope.user}">
                        <!-- User is logged in -->
                        <div class="dropdown">
                            <a class="btn btn-outline-primary dropdown-toggle" href="#" role="button" id="userDropdown" data-bs-toggle="dropdown">
                                <i class="fas fa-user me-2"></i>${sessionScope.user.firstName}
                            </a>
                            <ul class="dropdown-menu dropdown-menu-end">
                                <li><a class="dropdown-item" href="${pageContext.request.contextPath}/dashboard">
                                    <i class="fas fa-tachometer-alt me-2"></i>Tableau de bord
                                </a></li>
                                <li><a class="dropdown-item" href="${pageContext.request.contextPath}/reservations">
                                    <i class="fas fa-ticket-alt me-2"></i>Mes réservations
                                </a></li>
                                <li><a class="dropdown-item" href="${pageContext.request.contextPath}/profile">
                                    <i class="fas fa-user-cog me-2"></i>Mon profil
                                </a></li>
                                
                               
                                    <li><hr class="dropdown-divider"></li>
                                    <li><a class="dropdown-item" href="${pageContext.request.contextPath}/admin">
                                        <i class="fas fa-crown me-2"></i>Administration
                                    </a></li>
                                 
                                
                                <li><hr class="dropdown-divider"></li>
                                <li><a class="dropdown-item" href="${pageContext.request.contextPath}/logout">
                                    <i class="fas fa-sign-out-alt me-2"></i>Déconnexion
                                </a></li>
                            </ul>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <!-- User is not logged in -->
                        <a href="${pageContext.request.contextPath}/login" class="btn btn-outline-primary me-2">Connexion</a>
                        <a href="${pageContext.request.contextPath}/register" class="btn btn-primary">Inscription</a>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </div>
</nav>

<style>
    .navbar {
        background: rgba(255, 255, 255, 0.95) !important;
        backdrop-filter: blur(10px);
        box-shadow: 0 2px 20px rgba(0, 0, 0, 0.1);
        padding: 15px 0;
        transition: all 0.3s ease;
    }

    .navbar-brand {
        font-family: 'Playfair Display', serif;
        font-size: 28px;
        font-weight: 700;
        color: #2563eb !important;
    }

    .navbar-nav .nav-link {
        font-weight: 500;
        margin: 0 10px;
        color: #334155 !important;
        transition: all 0.3s ease;
        position: relative;
    }

    .navbar-nav .nav-link:hover,
    .navbar-nav .nav-link.active {
        color: #2563eb !important;
    }

    .navbar-nav .nav-link::after {
        content: '';
        position: absolute;
        width: 0;
        height: 2px;
        bottom: -5px;
        left: 50%;
        background: #2563eb;
        transition: all 0.3s ease;
        transform: translateX(-50%);
    }

    .navbar-nav .nav-link:hover::after,
    .navbar-nav .nav-link.active::after {
        width: 100%;
    }

    .btn-primary {
        background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
        border: none;
        padding: 12px 30px;
        border-radius: 50px;
        font-weight: 600;
        transition: all 0.3s ease;
        box-shadow: 0 4px 15px rgba(37, 99, 235, 0.3);
    }

    .btn-primary:hover {
        transform: translateY(-2px);
        box-shadow: 0 8px 25px rgba(37, 99, 235, 0.4);
    }

    .btn-outline-primary {
        border: 2px solid #2563eb;
        color: #2563eb;
        padding: 10px 25px;
        border-radius: 50px;
        font-weight: 600;
        transition: all 0.3s ease;
    }

    .btn-outline-primary:hover {
        background: #2563eb;
        color: white;
        transform: translateY(-2px);
    }

    .dropdown-menu {
        border-radius: 15px;
        box-shadow: 0 10px 40px rgba(0, 0, 0, 0.15);
        border: none;
        padding: 10px;
        margin-top: 10px;
    }

    .dropdown-item {
        border-radius: 10px;
        padding: 10px 15px;
        transition: all 0.3s ease;
    }

    .dropdown-item:hover {
        background: #f1f5f9;
        color: #2563eb;
    }
</style>