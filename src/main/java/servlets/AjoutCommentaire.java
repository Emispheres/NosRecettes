/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package servlets;

import dao.DAOCommentaire;
import entites.Commentaire;
import entites.Utilisateur;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.time.LocalDateTime;

/**
 *
 * @author Emile Dzawa
 */
@WebServlet("/commentaire")
public class AjoutCommentaire extends HttpServlet {

    private final DAOCommentaire daoCommentaire = new DAOCommentaire();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Commentaire commentaire = new Commentaire();
        Utilisateur tempUser = (Utilisateur) request.getSession().getAttribute("utilisateur");

        commentaire.setIdAuteur(tempUser.getId());
        int idRecette;

        try {
            idRecette = Integer.parseInt(request.getParameter("idRecette"));
        } catch (NumberFormatException ex) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }
        // ligne verification
        System.out.println("le post fonctionne?=" + tempUser.getId() +", recette=" + idRecette + ", commentaire=" + commentaire);
        
        String contenu = request.getParameter("contenu");

        commentaire.setIdAuteur(tempUser.getId());
        commentaire.setIdRecette(idRecette);
        commentaire.setContenu(contenu);
        commentaire.setDateCreation(LocalDateTime.now());
        System.out.println("commentaire = " + commentaire.getDateCreation());
        
        daoCommentaire.save(commentaire);
        
        response.sendRedirect(request.getContextPath() + "/recette?id=" + idRecette);

    }

}
