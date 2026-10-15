package servlets;

import dao.DAOFactory;
import entites.StatutUtilisateur;
import entites.Utilisateur;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Page d'administration : liste des recettes, des commentaires signalés et des
 * inscrits, avec les boutons d'action correspondants.
 *
 * La sécurité (accès réservé à l'admin) est assurée par AdminFilter.
 * Cette servlet ne fait qu'aiguiller : elle appelle les DAO puis la vue (MVC).
 */
@WebServlet("/admin")   // remplace <servlet> + <servlet-mapping> dans web.xml (cf. TD3)
public class Admin extends HttpServlet {

    private static final String VUE = "/WEB-INF/admin.jsp";

    /**
     * GET : on charge les 3 listes, puis on affiche la page.
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        chargerDonnees(request);
        this.getServletContext().getRequestDispatcher(VUE).forward(request, response);
    }

    /**
     * POST : un clic sur un bouton de la page envoie "action" + "id".
     * On exécute l'action, puis on REDIRIGE vers la page (et on ne fait pas de
     * forward). Ainsi un F5 ne rejoue pas l'action (cf. tableau forward/redirect, TD11).
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        int id;

        try {
            // getParameter renvoie un String : il faut le convertir en int.
            // Si "id" est absent (null) ou n'est pas un nombre, parseInt lève
            // une NumberFormatException : on répond alors "400 requête incorrecte".
            id = Integer.parseInt(request.getParameter("id"));
        } catch (NumberFormatException ex) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return; // on s'arrête là, sinon le code continuerait sans id valide
        }

        // executerAction renvoie false si l'action est inconnue (ou absente)
        if (action == null || !executerAction(action, id)) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        // getContextPath() = nom de l'application (ex : "/NosRecettes"), car l'URL
        // doit être complète pour que le navigateur la rappelle correctement.
        response.sendRedirect(request.getContextPath() + "/admin");
    }

    /**
     * Aiguille vers la bonne méthode de DAO selon le nom de l'action.
     *
     * @return true si l'action est reconnue, false sinon
     */
    private boolean executerAction(String action, int id) {
        switch (action) {
            case "supprimerRecette":
                DAOFactory.DAOR().supprimerRecette(id);
                return true;
            case "validerCommentaire":
                DAOFactory.DAOC().valider(id);
                return true;
            case "supprimerCommentaire":
                DAOFactory.DAOC().delete(id);
                return true;
            case "desactiverUtilisateur":
                DAOFactory.DAOU().desactiver(id);
                return true;
            case "reactiverUtilisateur":
                DAOFactory.DAOU().reactiver(id);
                return true;
            case "supprimerUtilisateur":
                DAOFactory.DAOU().supprimer(id);
                return true;
            default:
                return false;
        }
    }

    /**
     * Prépare les attributs de requête lus par admin.jsp (${requestScope.xxx}).
     * setAttribute doit être fait AVANT le forward (cf. TD4).
     */
    private void chargerDonnees(HttpServletRequest request) {
        request.setAttribute("recettes", DAOFactory.DAOR().list());
        request.setAttribute("commentairesSignales", DAOFactory.DAOC().listerSignales());

        // L'administrateur est dans la même table que les inscrits : on le retire
        // de la liste pour qu'il ne puisse pas se désactiver lui-même.
        List<Utilisateur> inscrits = new ArrayList<>();
        for (Utilisateur u : DAOFactory.DAOU().list()) {
            if (u.getStatut() != StatutUtilisateur.ADMIN) {
                inscrits.add(u);
            }
        }
        request.setAttribute("utilisateurs", inscrits);
    }
}