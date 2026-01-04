<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!-- Footer -->
<footer class="footer">
    <div class="container">
        <div class="row">
            <div class="col-lg-4 col-md-6 mb-5">
                <div class="footer-brand">
                    <i class="fas fa-plane"></i> VoyageConnect
                </div>
                <p>Votre partenaire de confiance pour tous vos voyages. Réservez en toute sécurité et profitez des meilleures offres du marché.</p>
                
                <div class="social-links">
                    <a href="#"><i class="fab fa-facebook-f"></i></a>
                    <a href="#"><i class="fab fa-twitter"></i></a>
                    <a href="#"><i class="fab fa-instagram"></i></a>
                    <a href="#"><i class="fab fa-linkedin-in"></i></a>
                </div>
            </div>
            
            <div class="col-lg-2 col-md-6 mb-4">
                <h5>Destinations</h5>
                <ul class="footer-links">
                    <li><a href="${pageContext.request.contextPath}/destinations?continent=europe">Europe</a></li>
                    <li><a href="${pageContext.request.contextPath}/destinations?continent=asie">Asie</a></li>
                    <li><a href="${pageContext.request.contextPath}/destinations?continent=amerique">Amérique</a></li>
                    <li><a href="${pageContext.request.contextPath}/destinations?continent=afrique">Afrique</a></li>
                    <li><a href="${pageContext.request.contextPath}/destinations?continent=oceanie">Océanie</a></li>
                </ul>
            </div>
            
            <div class="col-lg-2 col-md-6 mb-4">
                <h5>Services</h5>
                <ul class="footer-links">
                    <li><a href="${pageContext.request.contextPath}/flights">Vols</a></li>
                    <li><a href="${pageContext.request.contextPath}/hotels">Hôtels</a></li>
                    <li><a href="${pageContext.request.contextPath}/circuits">Circuits</a></li>
                    <li><a href="${pageContext.request.contextPath}/car-rental">Location voiture</a></li>
                    <li><a href="${pageContext.request.contextPath}/insurance">Assurance voyage</a></li>
                </ul>
            </div>
            
            <div class="col-lg-2 col-md-6 mb-4">
                <h5>Support</h5>
                <ul class="footer-links">
                    <li><a href="${pageContext.request.contextPath}/help">Aide</a></li>
                    <li><a href="${pageContext.request.contextPath}/contact">Contact</a></li>
                    <li><a href="${pageContext.request.contextPath}/faq">FAQ</a></li>
                    <li><a href="${pageContext.request.contextPath}/terms">Conditions générales</a></li>
                    <li><a href="${pageContext.request.contextPath}/privacy">Politique de confidentialité</a></li>
                </ul>
            </div>
            
            <div class="col-lg-2 col-md-6 mb-4">
                <h5>Contact</h5>
                <ul class="footer-links">
                    <li><i class="fas fa-phone me-2"></i> +212 5 22 12 34 56</li>
                    <li><i class="fas fa-envelope me-2"></i> contact@voyageconnect.ma</li>
                    <li><i class="fas fa-map-marker-alt me-2"></i> Casablanca, Maroc</li>
                </ul>
            </div>
        </div>
        
        <div class="footer-bottom">
            <p>&copy; <%= java.time.Year.now().getValue() %> VoyageConnect. Tous droits réservés.</p>
        </div>
    </div>
</footer>

<style>
    .footer {
        background: #1e293b;
        color: white;
        padding: 80px 0 30px;
    }

    .footer-brand {
        font-family: 'Playfair Display', serif;
        font-size: 32px;
        font-weight: 700;
        margin-bottom: 20px;
    }

    .footer p {
        opacity: 0.8;
        line-height: 1.8;
    }

    .footer h5 {
        font-weight: 600;
        margin-bottom: 20px;
        color: white;
    }

    .footer-links {
        list-style: none;
        padding: 0;
    }

    .footer-links li {
        margin-bottom: 12px;
    }

    .footer-links a {
        color: rgba(255, 255, 255, 0.8);
        text-decoration: none;
        transition: all 0.3s ease;
    }

    .footer-links a:hover {
        color: white;
        padding-left: 5px;
    }

    .social-links {
        display: flex;
        gap: 15px;
        margin-top: 20px;
    }

    .social-links a {
        width: 45px;
        height: 45px;
        background: rgba(255, 255, 255, 0.1);
        border-radius: 50%;
        display: flex;
        align-items: center;
        justify-content: center;
        color: white;
        transition: all 0.3s ease;
    }

    .social-links a:hover {
        background: #2563eb;
        transform: translateY(-3px);
    }

    .footer-bottom {
        border-top: 1px solid rgba(255, 255, 255, 0.1);
        padding-top: 30px;
        margin-top: 50px;
        text-align: center;
        opacity: 0.7;
    }
</style>