package servlets;

import entites.Utilisateur;
import forms.ChangementMDPForm;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 *
 * @author Guillaume Vergnaud
 */
public class Profil extends HttpServlet {
    private static final String VUE = "/WEB-INF/profil.jsp";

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
        this.getServletContext().getRequestDispatcher(VUE).forward(request, response);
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
        
        // Traiter le changement de MDP ici.
        ChangementMDPForm form = new ChangementMDPForm();
        // On récupère un objet User avec le mot de passe mis à jour
        Utilisateur utilisateur = form.changerMDP(request);
        
        // Si pas d'erreur on met à jour l'utilisateur en session
        // Il faudrait aussi l'avoir répercuté en BDD plus bas
        if (form.getErrors().isEmpty()) {
            request.getSession().setAttribute("sessionUtilisateur", utilisateur);
        } 
        
        request.setAttribute("form", form);
        
        // On réaffiche la page avec le résultat du formulaire
        this.getServletContext().getRequestDispatcher(VUE).forward(request, response);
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
