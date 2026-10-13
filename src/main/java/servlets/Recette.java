/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servlets;

import dao.DAOCommentaire;
import dao.DAOFactory;
import dao.DAORecette;
import dao.DAOVote;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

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
        try {
            id = Integer.parseInt(request.getParameter("id"));
        } catch (NumberFormatException ex) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        entites.Recette recette = daoRecette.read(id);

        if (recette == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        // Transmettre les données à la JSP
        request.setAttribute("recette", recette);
        request.setAttribute("nombreVotes", daoVote.compterVotes(id));
        request.setAttribute("score", daoVote.calculerScore(id));
        request.setAttribute("commentaires", daoCommentaire.listerParRecette(id));
        request.getRequestDispatcher("/WEB-INF/recette.jsp").forward(request, response);

    }
    
    

}
