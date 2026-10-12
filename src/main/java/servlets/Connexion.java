/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package servlets;

import entites.Utilisateur;
import forms.ConnexionForm;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 *
 * @author Guillaume Vergnaud
 */
public class Connexion extends HttpServlet {
    private static final String VUE = "/WEB-INF/connexion.jsp";
    
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        /* Affichage de la page de connexion */
        this.getServletContext().getRequestDispatcher(VUE).forward(request,response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        /* Préparation de l'objet formulaire */
        ConnexionForm form = new ConnexionForm();
        /* Traitement de la requête et récupération du bean en résultant */
        Utilisateur utilisateur = form.connectUser(request);
        /* Récupération de la session depuis la requête */
        HttpSession session = request.getSession();
        
        /**
        * Si aucune erreur de validation n'a eu lieu, alors ajout du bean
        * Utilisateur à la session, sinon suppression du bean de la session.
        */        
        if (form.getErrors().isEmpty()) {
            session.setAttribute("utilisateur", utilisateur);
        } 
        else {
            session.setAttribute("utilisateur", null);
        }
        
        /* Stockage du formulaire et du bean dans l'objet request */
        request.setAttribute("form", form);
        request.setAttribute("utilisateur", utilisateur);
        
        this.getServletContext().getRequestDispatcher(VUE).forward(request,response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }

}
