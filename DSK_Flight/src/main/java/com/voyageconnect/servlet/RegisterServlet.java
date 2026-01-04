package com.voyageconnect.servlet;

import com.voyageconnect.model.Role;
import com.voyageconnect.model.User;
import com.voyageconnect.service.AuthService;

import com.voyageconnect.dao.DestinationDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Servlet pour l'inscription des utilisateurs
 */
@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    
    private AuthService authService;
    
    @Override
    public void init() throws ServletException {
        authService = new AuthService();
    }
    
    /**
     * GET : Affiche le formulaire d'inscription
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // Rediriger vers la page JSP d'inscription
        request.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(request, response);
    }
    
    /**
     * POST : Traite l'inscription
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Récupérer les paramètres du formulaire
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");
        String firstName = request.getParameter("prenom");
        String lastName = request.getParameter("nom");
        String telephone = request.getParameter("telephone");
        
        String date_string = request.getParameter("date");
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
			Date birthdate = sdf.parse(date_string);
			
			if(password.equals(confirmPassword)) {
				User user = new User();
				user.setEmail(email);
				user.setPasswordHash(confirmPassword);
				user.setFirstName(firstName);
				user.setLastName(lastName);
				user.setNumber(telephone);
			user=	authService.register(user);
				
				   // Connexion automatique après inscription
	            HttpSession session = request.getSession();
	            session.setAttribute("user", user);
	            session.setAttribute("userId", user.getId());
	            session.setAttribute("userEmail", user.getEmail());
	            session.setAttribute("isAdmin", authService.isAdmin(user));
	            
	            // Message de succès
	            session.setAttribute("successMessage", "Inscription réussie ! Bienvenue " + user.getFirstName());
	            
	          
				request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
			}
			else {
				
				 request.setAttribute("errorMessage", "Les mots de passe ne correspondent pas");
	                request.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(request, response);
	                return;
	            
			}
		
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

       
       
        
      
         
             
         
            
        
            
      
    }
}