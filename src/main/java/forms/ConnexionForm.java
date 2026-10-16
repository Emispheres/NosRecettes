package forms;

import dao.DAOFactory;
import entites.StatutUtilisateur;
import entites.Utilisateur;
import jakarta.servlet.http.HttpServletRequest;
import utils.PasswordAuthentication;

/**
 *
 * @author Guillaume Vergnaud
 */
public class ConnexionForm extends BaseForm {
    private static final String EMAIL = "email";
    private static final String MDP = "mdp";
    
    /**
    * Méthode de validation du formulaire.
    *
    * @param request La requête utilisateur
    * @return Un bean user hydraté par les données utilisateur.
    */
    public Utilisateur connectUser(HttpServletRequest request) {
        
        /* Récupération des champs du formulaire */
        String email = getParamValue(request, EMAIL);
        String mdp = getParamValue(request, MDP);
        
        // On essaye de trouver l'utilisateur en base (seulement si un email a été saisi)
        Utilisateur utilisateur = new Utilisateur();
        if (email != null) {
            utilisateur = DAOFactory.DAOU().readByEmail(email);
        }
        
        // Champs vides : on le dit avant de tester quoi que ce soit d'autre
        if (email == null) {
            errors.put("email", "Merci de saisir votre adresse email");
        }
        else if (mdp == null) {
            errors.put("mdp", "Merci de saisir votre mot de passe");
        }
        // S'il n'existe pas, on sort.
        else if (utilisateur.getPassword() == null) {
            errors.put("email","Adresse email inconnue");
        }
        // Compte administrateur : son mot de passe est enregistré en clair en base
        else if ("admin@admin.fr".equals(utilisateur.getEmail())
                && "admin".equals(utilisateur.getPassword())) {
            if (mdp.equals("admin")) {
                utilisateur.setStatut(StatutUtilisateur.ADMIN);
            } else {
                errors.put("mdp", "Mot de passe erroné");
            }
        }
        // Sinon on vérifie la correspondance des mots de passe
        else {
            PasswordAuthentication pwa = new PasswordAuthentication();
            if(!pwa.authenticate(mdp.toCharArray(), utilisateur.getPassword())) {
                errors.put("mdp", "Mot de passe erroné");
        // Si son mdp est bon mais qu'il est désactivé/supprimé, on affiche un message d'erreur
            } else if (utilisateur.getStatut().equals(StatutUtilisateur.DESACTIVE)
                || utilisateur.getStatut().equals(StatutUtilisateur.SUPPRIME)) {
                errors.put("email", "Ce compte est désactivé ou supprimé.");
            }
        }
        
        /* Initialisation du résultat global de la validation. */
        if (errors.isEmpty()) {
            result = "Succès de la connexion.";
        } else {
            result = "Échec de la connexion.";
        }
        return utilisateur;
    }
}