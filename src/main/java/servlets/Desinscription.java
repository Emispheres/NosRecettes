package servlets;

import dao.DAOFactory;
import entites.StatutUtilisateur;
import entites.Utilisateur;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;


@WebServlet("/desinscription")
public class Desinscription extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Utilisateur utilisateur = (Utilisateur) request.getSession().getAttribute("utilisateur");

        // L'administrateur ne peut pas se désinscrire
        if (utilisateur != null && utilisateur.getStatut() != StatutUtilisateur.ADMIN) {
            DAOFactory.DAOU().desactiver(utilisateur.getId());
        }

        // On détruit la session : l'utilisateur est déconnecté
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }

        response.sendRedirect(request.getContextPath() + "/");
    }
}