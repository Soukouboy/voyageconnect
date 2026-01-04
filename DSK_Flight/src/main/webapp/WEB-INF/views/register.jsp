<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.*" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Inscription - VoyageConnect</title>
    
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
            min-height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
            padding: 20px;
        }

        .register-container {
            width: 100%;
            max-width: 800px;
            background: white;
            border-radius: 20px;
            overflow: hidden;
            box-shadow: 0 20px 60px rgba(0, 0, 0, 0.1);
        }

        .register-header {
            background: var(--gradient-primary);
            color: white;
            padding: 40px;
            text-align: center;
        }

        .register-header h1 {
            font-family: 'Playfair Display', serif;
            font-size: 36px;
            font-weight: 700;
            margin-bottom: 10px;
        }

        .register-header p {
            opacity: 0.9;
            font-size: 16px;
        }

        .register-form {
            padding: 50px;
        }

        .form-steps {
            display: flex;
            justify-content: center;
            margin-bottom: 40px;
        }

        .step {
            display: flex;
            align-items: center;
            margin: 0 20px;
            color: #64748b;
        }

        .step.active {
            color: var(--primary-color);
        }

        .step.completed {
            color: var(--accent-color);
        }

        .step-number {
            width: 30px;
            height: 30px;
            border-radius: 50%;
            background: #e2e8f0;
            display: flex;
            align-items: center;
            justify-content: center;
            margin-right: 10px;
            font-weight: 600;
            font-size: 14px;
        }

        .step.active .step-number {
            background: var(--primary-color);
            color: white;
        }

        .step.completed .step-number {
            background: var(--accent-color);
            color: white;
        }

        .step-title {
            font-weight: 600;
            font-size: 14px;
        }

        .form-section {
            display: none;
        }

        .form-section.active {
            display: block;
        }

        .form-group {
            margin-bottom: 25px;
        }

        .form-label {
            font-weight: 600;
            margin-bottom: 8px;
            color: var(--dark-color);
        }

        .form-control {
            border: 2px solid #e2e8f0;
            border-radius: 12px;
            padding: 15px 20px;
            font-size: 16px;
            transition: all 0.3s ease;
        }

        .form-control:focus {
            border-color: var(--primary-color);
            box-shadow: 0 0 0 0.2rem rgba(37, 99, 235, 0.25);
        }

        .input-group {
            display: flex;
            gap: 15px;
        }

        .input-group .form-control {
            flex: 1;
        }

        .password-input {
            position: relative;
        }

        .password-toggle {
            position: absolute;
            right: 20px;
            top: 50%;
            transform: translateY(-50%);
            color: #64748b;
            cursor: pointer;
            transition: color 0.3s ease;
        }

        .password-toggle:hover {
            color: var(--primary-color);
        }

        .password-strength {
            margin-top: 10px;
            height: 4px;
            background: #e2e8f0;
            border-radius: 2px;
            overflow: hidden;
        }

        .password-strength-bar {
            height: 100%;
            width: 0%;
            transition: all 0.3s ease;
        }

        .password-strength-bar.weak {
            width: 33%;
            background: #dc2626;
        }

        .password-strength-bar.medium {
            width: 66%;
            background: #f59e0b;
        }

        .password-strength-bar.strong {
            width: 100%;
            background: #10b981;
        }

        .btn-register {
            background: var(--gradient-primary);
            color: white;
            border: none;
            padding: 15px 30px;
            border-radius: 12px;
            font-weight: 600;
            font-size: 16px;
            width: 100%;
            transition: all 0.3s ease;
            box-shadow: 0 5px 20px rgba(37, 99, 235, 0.3);
        }

        .btn-register:hover {
            transform: translateY(-2px);
            box-shadow: 0 8px 30px rgba(37, 99, 235, 0.4);
        }

        .btn-register:disabled {
            opacity: 0.6;
            cursor: not-allowed;
            transform: none;
        }

        .btn-secondary {
            background: #64748b;
            color: white;
            border: none;
            padding: 15px 30px;
            border-radius: 12px;
            font-weight: 600;
            font-size: 16px;
            transition: all 0.3s ease;
        }

        .btn-secondary:hover {
            background: #475569;
        }

        .form-navigation {
            display: flex;
            justify-content: space-between;
            margin-top: 40px;
        }

        .terms-checkbox {
            margin: 30px 0;
        }

        .register-footer {
            margin-top: 30px;
            text-align: center;
            color: #64748b;
        }

        .register-footer a {
            color: var(--primary-color);
            text-decoration: none;
            font-weight: 600;
        }

        .register-footer a:hover {
            text-decoration: underline;
        }

        /* Responsive */
        @media (max-width: 768px) {
            .register-header {
                padding: 30px 20px;
            }
            
            .register-form {
                padding: 30px 20px;
            }
            
            .form-steps {
                flex-direction: column;
                gap: 15px;
            }
            
            .step {
                margin: 0;
            }
            
            .input-group {
                flex-direction: column;
            }
            
            .form-navigation {
                flex-direction: column;
                gap: 15px;
            }
        }

        /* Loading Animation */
        .loading {
            display: none;
            text-align: center;
            margin-top: 20px;
        }

        .loading-spinner {
            width: 30px;
            height: 30px;
            border: 3px solid #f3f3f3;
            border-top: 3px solid var(--primary-color);
            border-radius: 50%;
            animation: spin 1s linear infinite;
            margin: 0 auto 10px;
        }

        @keyframes spin {
            0% { transform: rotate(0deg); }
            100% { transform: rotate(360deg); }
        }
    </style>
</head>
<body>
    <div class="register-container">
        <!-- Header -->
        <div class="register-header">
            <h1>Rejoignez VoyageConnect</h1>
            <p>Créez votre compte et commencez votre aventure</p>
        </div>
        
        <!-- Form -->
        <div class="register-form">
            <!-- Steps -->
            <div class="form-steps">
                <div class="step active" id="step1">
                    <div class="step-number">1</div>
                    <div class="step-title">Informations</div>
                </div>
                <div class="step" id="step2">
                    <div class="step-number">2</div>
                    <div class="step-title">Sécurité</div>
                </div>
                <div class="step" id="step3">
                    <div class="step-number">3</div>
                    <div class="step-title">Confirmation</div>
                </div>
            </div>

			<c:url value="/register" var="register"/>
            <form id="registerForm" action="${register}" method="post">
                <!-- Step 1: Personal Information -->
                <div class="form-section active" id="section1">
                    <div class="input-group">
                        <div class="form-group">
                            <label class="form-label">Prénom</label>
                            <input type="text" class="form-control" placeholder="Votre prénom" name="prenom" required>
                        </div>
                        <div class="form-group">
                            <label class="form-label">Nom</label>
                            <input type="text" class="form-control" placeholder="Votre nom" name="nom">
                        </div>
                    </div>
                    
                    <div class="form-group">
                        <label class="form-label">Email</label>
                        <input type="email" class="form-control" placeholder="votre@email.com" name="email" required>
                    </div>
                    
                    <div class="form-group">
                        <label class="form-label">Téléphone</label>
                        <input type="tel" class="form-control" placeholder="+212 6 12 34 56 78" name="telephone">
                    </div>
                    
                    <div class="form-group">
                        <label class="form-label">Date de naissance</label>
                        <input type="date" class="form-control" name= "date" required>
                    </div>
                </div>
                
                <!-- Step 2: Security -->
                <div class="form-section" id="section2">
                    <div class="form-group">
                        <label class="form-label">Mot de passe</label>
                        <div class="password-input">
                            <input type="password" class="form-control" placeholder="Créez un mot de passe" name="password" required id="passwordInput" oninput="checkPasswordStrength()">
                            <i class="fas fa-eye password-toggle" onclick="togglePassword()"></i>
                        </div>
                        <div class="password-strength">
                            <div class="password-strength-bar" id="strengthBar"></div>
                        </div>
                        <small style="color: #64748b; margin-top: 5px;">Le mot de passe doit contenir au moins 8 caractères, une majuscule et un chiffre</small>
                    </div>
                    
                    <div class="form-group">
                        <label class="form-label">Confirmer le mot de passe</label>
                        <div class="password-input">
                            <input type="password" class="form-control" name="confirmPassword" placeholder="Confirmez votre mot de passe" required id="confirmPasswordInput">
                            <i class="fas fa-eye password-toggle" onclick="toggleConfirmPassword()"></i>
                        </div>
                    </div>
                    
                    
                   
                </div>
                
                <!-- Step 3: Confirmation -->
                <div class="form-section" id="section3">
                    <div class="terms-checkbox">
                        <div class="form-check">
                            <input class="form-check-input" type="checkbox" id="terms" required>
                            <label class="form-check-label" for="terms">
                                J'accepte les <a href="#" style="color: var(--primary-color);">conditions générales d'utilisation</a> et la <a href="#" style="color: var(--primary-color);">politique de confidentialité</a>
                            </label>
                        </div>
                        
                        <div class="form-check">
                            <input class="form-check-input" type="checkbox" id="newsletter">
                            <label class="form-check-label" for="newsletter">
                                Je souhaite recevoir les offres promotionnelles par email
                            </label>
                        </div>
                    </div>
                    
                    <div style="background: #f8fafc; padding: 20px; border-radius: 10px; margin-bottom: 20px;">
                        <h5 style="margin-bottom: 15px;">Récapitulatif</h5>
                        <p style="margin-bottom: 10px;"><strong>Nom :</strong> <span id="summaryName">-</span></p>
                        <p style="margin-bottom: 10px;"><strong>Email :</strong> <span id="summaryEmail">-</span></p>
                        <p style="margin-bottom: 0;"><strong>Newsletter :</strong> <span id="summaryNewsletter">Non</span></p>
                    </div>
                </div>
                
                <!-- Navigation -->
                <div class="form-navigation">
                    <button type="button" class="btn-secondary" id="prevBtn" onclick="changeStep(-1)" style="display: none;">
                        <i class="fas fa-arrow-left me-2"></i>Précédent
                    </button>
                    <button type="button" class="btn-register" id="nextBtn" onclick="changeStep(1)">
                        Suivant<i class="fas fa-arrow-right ms-2"></i>
                    </button>
                    <button type="submit" class="btn-register" id="submitBtn" style="display: none;" onclick="register(event)">
                        <i class="fas fa-check me-2"></i>Créer mon compte
                    </button>
                </div>
                
                <div class="loading" id="loading">
                    <div class="loading-spinner"></div>
                    <p>Création du compte...</p>
                </div>
            </form>
            
            <div class="register-footer">
                <p>Déjà un compte ?   <c:url value="/login" var="link">
								  <c:param name="id" value="${u.id}"/>
								</c:url>
								
                            <a href="${link }" class="btn-book"><i class="fas fa-password-check me-2"></i></a></p>
            </div>
        </div>
    </div>

    <script>
        let currentStep = 1;
        const totalSteps = 3;

        // Step navigation
        function changeStep(direction) {
            if (direction === 1) {
                if (!validateCurrentStep()) return;
                if (currentStep < totalSteps) {
                    currentStep++;
                    showStep(currentStep);
                    updateSummary();
                }
            } else if (direction === -1) {
                if (currentStep > 1) {
                    currentStep--;
                    showStep(currentStep);
                }
            }
        }

        function showStep(step) {
            // Hide all sections
            document.querySelectorAll('.form-section').forEach(section => {
                section.classList.remove('active');
            });
            
            // Show current section
            document.getElementById('section' + step).classList.add('active');
            
            // Update steps
            document.querySelectorAll('.step').forEach((stepEl, index) => {
                stepEl.classList.remove('active', 'completed');
                if (index + 1 === step) {
                    stepEl.classList.add('active');
                } else if (index + 1 < step) {
                    stepEl.classList.add('completed');
                }
            });
            
            // Update buttons
            const prevBtn = document.getElementById('prevBtn');
            const nextBtn = document.getElementById('nextBtn');
            const submitBtn = document.getElementById('submitBtn');
            
            prevBtn.style.display = step === 1 ? 'none' : 'inline-block';
            nextBtn.style.display = step === totalSteps ? 'none' : 'inline-block';
            submitBtn.style.display = step === totalSteps ? 'inline-block' : 'none';
        }

        function validateCurrentStep() {
            const currentSection = document.getElementById('section' + currentStep);
            const requiredFields = currentSection.querySelectorAll('[required]');
            
            for (let field of requiredFields) {
                if (!field.value.trim()) {
                    field.focus();
                    field.style.borderColor = '#dc2626';
                    setTimeout(() => {
                        field.style.borderColor = '';
                    }, 3000);
                    return false;
                }
            }
            
            // Special validation for step 2 (password confirmation)
            if (currentStep === 2) {
                const password = document.getElementById('passwordInput').value;
                const confirmPassword = document.getElementById('confirmPasswordInput').value;
                
                if (password !== confirmPassword) {
                    alert('Les mots de passe ne correspondent pas');
                    document.getElementById('confirmPasswordInput').focus();
                    return false;
                }
                
                if (password.length < 8) {
                    alert('Le mot de passe doit contenir au moins 8 caractères');
                    document.getElementById('passwordInput').focus();
                    return false;
                }
            }
            
            return true;
        }

        function updateSummary() {
            if (currentStep === 3) {
                const firstName = document.querySelector('input[placeholder="Votre prénom"]').value;
                const lastName = document.querySelector('input[placeholder="Votre nom"]').value;
                const email = document.querySelector('input[placeholder="votre@email.com"]').value;
                const newsletter = document.getElementById('newsletter').checked;
                
                document.getElementById('summaryName').textContent = firstName + ' ' + lastName;
                document.getElementById('summaryEmail').textContent = email;
                document.getElementById('summaryNewsletter').textContent = newsletter ? 'Oui' : 'Non';
            }
        }

        // Password strength checker
        function checkPasswordStrength() {
            const password = document.getElementById('passwordInput').value;
            const strengthBar = document.getElementById('strengthBar');
            
            let strength = 0;
            
            if (password.length >= 8) strength++;
            if (/[A-Z]/.test(password)) strength++;
            if (/[0-9]/.test(password)) strength++;
            if (/[^A-Za-z0-9]/.test(password)) strength++;
            
            strengthBar.className = 'password-strength-bar';
            
            if (strength === 0) {
                strengthBar.style.width = '0%';
            } else if (strength <= 2) {
                strengthBar.classList.add('weak');
            } else if (strength === 3) {
                strengthBar.classList.add('medium');
            } else {
                strengthBar.classList.add('strong');
            }
        }

        // Toggle password visibility
        function togglePassword() {
            const passwordInput = document.getElementById('passwordInput');
            const icon = passwordInput.nextElementSibling;
            
            if (passwordInput.type === 'password') {
                passwordInput.type = 'text';
                icon.classList.remove('fa-eye');
                icon.classList.add('fa-eye-slash');
            } else {
                passwordInput.type = 'password';
                icon.classList.remove('fa-eye-slash');
                icon.classList.add('fa-eye');
            }
        }

        function toggleConfirmPassword() {
            const confirmPasswordInput = document.getElementById('confirmPasswordInput');
            const icon = confirmPasswordInput.nextElementSibling;
            
            if (confirmPasswordInput.type === 'password') {
                confirmPasswordInput.type = 'text';
                icon.classList.remove('fa-eye');
                icon.classList.add('fa-eye-slash');
            } else {
                confirmPasswordInput.type = 'password';
                icon.classList.remove('fa-eye-slash');
                icon.classList.add('fa-eye');
            }
        }

         
    </script>
</body>
</html>
