package forms;

import dao.DAOFactory;
import entites.Utilisateur;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import utils.PasswordAuthentication;

/**
 *
 * @author Guillaume Vergnaud
 */
public class ChangementMDPForm extends BaseForm {
    private final String CURRENT_PW = "currentPassword";
    private final String NEW_PW = "newPassword";
    private final String NEW_PW_CONF = "newPasswordConf";
    
    public Utilisateur changerMDP(HttpServletRequest request) {
        // Création du validateur pour le nouveau mot de passe
        var factory = Validation.buildDefaultValidatorFactory();
        var validator = factory.getValidator();   
        
        // Auth
        PasswordAuthentication pwa = new PasswordAuthentication();
        
        // Récupération de l'utilisateur connecté en session
        Utilisateur utilisateur = (Utilisateur) request.getSession().getAttribute("utilisateur");
        Utilisateur tempUser = new Utilisateur();
        
        // Mots de passe saisis dans le formulaire
        String currentPassword = getParamValue(request, CURRENT_PW);
        String newPassword = getParamValue(request, NEW_PW);
        String newPasswordConf = getParamValue(request, NEW_PW_CONF);
                
        // On vérifie si le MDP donné est bien celui de l'utilisateur
        if(!pwa.authenticate(currentPassword.toCharArray(), utilisateur.getPassword())) {
            errors.put("currentPassword","Mot de passe incorrect");
        }
        // Si c'est le cas on procède au reste des vérifications
        else {
            // On assigne le nouveau mot de passe à un objet temporaire pour pouvoir utiliser le validateur
            tempUser.setPassword(newPassword);
            var passwordViolation = validator.validateProperty(tempUser, "password");
            
            // Vérification de la conformité du nouveau MDP
            if (!passwordViolation.isEmpty()) {
                errors.put("newPassword",
                    passwordViolation.stream() // convertir en stream
                    .map(ConstraintViolation::getMessage) // récupérer les messages
                    .reduce("", String::concat) // les concaténer
                );
            }
            // S'il est conforme on vérifie s'il correspond à la confirmation
            else {
                if(!newPassword.equals(newPasswordConf)) {
                    errors.put("newPassword","Le nouveau mot de passe et la confirmation ne correspondent pas.");
                }   
            }        
        }
        
        if (errors.isEmpty()) {
            // On hash le nouveau mot de passe avant de sauvegarder le changement.
            utilisateur.setPassword(pwa.hash(newPassword.toCharArray()));
            
            DAOFactory.DAOU().save(utilisateur);
            result = "Le mot de passe a été changé.";
        } else {
            result = "Impossible de changer le mot de passe";
        }
        
        // On renvoie l'utilisateur, avec le mot de passe modifié si les vérifications sont passées.
        return utilisateur;
    }
}
