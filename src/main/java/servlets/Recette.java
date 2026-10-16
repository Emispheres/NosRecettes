/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servlets;

import dao.DAOCommentaire;
import dao.DAOFactory;
import dao.DAORecette;
import dao.DAOVote;
import entites.StatutUtilisateur;
import entites.Utilisateur;
import entites.Vote;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import static java.lang.System.console;

/**
 *
 * @author Emile Dzawa
 */
@WebServlet("/recette")
public class Recette extends HttpServlet {

    private static final String VUE = "/WEB-INF/recette.jsp";
    private final DAORecette daoRecette = new DAORecette();
    private final DAOCommentaire daoCommentaire = new DAOCommentaire();
    private final DAOVote daoVote = new DAOVote();

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        int id;
        Utilisateur utilisateur;
        try {
            id = Integer.parseInt(request.getParameter("id"));
        } catch (NumberFormatException ex) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        entites.Recette recette = daoRecette.read(id);
        utilisateur = recette.getAuthorBean();
        
        if (recette == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        // Transmettre les données à la JSP
        request.setAttribute("recette", recette);
        request.setAttribute("email", utilisateur.getEmail());
        request.setAttribute("nombreVotes", daoVote.compterVotes(id));
        request.setAttribute("score", daoVote.calculerScore(id));
        request.setAttribute("commentaires", daoCommentaire.listerParRecette(id));
        // Dit à la JSP s'il faut afficher les boutons de vote ou un message à la place
        Utilisateur connecte = (Utilisateur) request.getSession().getAttribute("utilisateur");
        request.setAttribute("etatVote", etatVote(recette, connecte));
        request.getRequestDispatcher("/WEB-INF/recette.jsp").forward(request, response);

    }

    /* Soumission du formulaire => réception et contrôle des données */
    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        /* Récupération de la session depuis la requête */
        HttpSession session = request.getSession();
        Vote vote = new Vote();
        boolean valeurVote = Boolean.parseBoolean(request.getParameter("vote"));

        int id;

        try {
            id = Integer.parseInt(request.getParameter("id"));
        } catch (NumberFormatException ex) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        Utilisateur tempUser = (Utilisateur) request.getSession().getAttribute("utilisateur");

        if (tempUser == null) {
            response.sendRedirect(request.getContextPath() + "/connexion");
            return;
        }
        
        // ligne verification
        System.out.println("le post fonctionne?=" + tempUser.getId() + 
                ", recette=" + id + ", vote=" + valeurVote);
        System.out.println("existe = " + daoVote.existe(tempUser.getId(), id));
        
        vote.setId_utilisateur(tempUser.getId());
        vote.setId_recette(id);
        vote.setVote(valeurVote);

        // On relit la recette en base pour connaître sa date (règle des 30 jours)
        entites.Recette recette = daoRecette.read(id);
        if (recette == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        // Le vote n'est enregistré que si toutes les conditions sont réunies
        // (recette de moins de 30 jours, pas déjà voté, pas l'auteur, pas l'admin)
        if (etatVote(recette, tempUser).equals("PEUT_VOTER")) {
            daoVote.save(vote);
        }

        response.sendRedirect(request.getContextPath() + "/recette?id=" + id);

    }

 
    private String etatVote(entites.Recette recette, Utilisateur utilisateur) {
        if (!recette.votable()) {
            return "TERMINE";
        }
        if (utilisateur == null) {
            return "VISITEUR";
        }
        if (utilisateur.getStatut() == StatutUtilisateur.ADMIN) {
            return "ADMIN";
        }
        if (recette.getId_utilisateur() == utilisateur.getId()) {
            return "AUTEUR";
        }
        if (daoVote.existe(utilisateur.getId(), recette.getId())) {
            return "DEJA_VOTE";
        }
        return "PEUT_VOTER";
    }

}