/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servlets;

import dao.DAOCommentaire;
import entites.Commentaire;
import entites.Utilisateur;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDateTime;

/**
 *
 * @author Emile Dzawa
 */

@WebServlet("/signaler")
public class SignalerCommentaire extends HttpServlet {

    public final DAOCommentaire daoCommentaire = new DAOCommentaire();

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        
        Commentaire commentaire = new Commentaire();
        Utilisateur tempUser = (Utilisateur) request.getSession().getAttribute("utilisateur");

        commentaire.setIdAuteur(tempUser.getId());
        int idRecette;
        int idCommentaire;
        
        try {
            idRecette = Integer.parseInt(request.getParameter("idRecette"));
            idCommentaire = Integer.parseInt(request.getParameter("idCommentaire"));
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
        
        daoCommentaire.signaler(idCommentaire);
        
        response.sendRedirect(request.getContextPath() + "/recette?id=" + idRecette);

    }

}
