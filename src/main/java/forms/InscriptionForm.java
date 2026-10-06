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
public final class InscriptionForm extends BaseForm {
    private final String CHAMP_EMAIL = "email";
    private final String CHAMP_MDP = "mdp";
    private final String CHAMP_CONFIRMER = "confirmer";
    private final String CHAMP_NOM = "pseudo";
            
    /*
    * Méthode centrale de validation du formulaire
    */
    public Utilisateur inscribeUser(HttpServletRequest request) {
        /* Récupération des champs du formulaire. */
        String email = getParamValue(request, CHAMP_EMAIL);
        String mdp = getParamValue(request, CHAMP_MDP);
        String confirmer = getParamValue(request, CHAMP_CONFIRMER);
        String nom = getParamValue(request, CHAMP_NOM);
        // Le bean à retourner
        Utilisateur utilisateur = new Utilisateur();
        utilisateur.setEmail(email);
        utilisateur.setPassword(mdp);
        utilisateur.setName(nom);
        
        // Verification TD13bis
        var factory = Validation.buildDefaultValidatorFactory();
        var validator = factory.getValidator();        
        
        var emailViolation = validator.validateProperty(utilisateur, "email");
        var passwordViolation = validator.validateProperty(utilisateur, "password");
        var nameViolation = validator.validateProperty(utilisateur, "name");
        
        if (!passwordViolation.isEmpty()) {
            errors.put("mdp",
                passwordViolation.stream() // convertir en stream
                .map(ConstraintViolation::getMessage) // récupérer les messages
                .reduce("", String::concat) // les concaténer
            );
        }
        // Si le MDP est valide on le compare avec la confirmation
        else {
            if(!mdp.equals(confirmer)) {
                errors.put("mdp","Les mots de passe entrés sont différents, merci de les saisir à nouveau.");
            }
        }
        
        if(!emailViolation.isEmpty()) {
            errors.put("email",
                emailViolation.stream() // convertir en stream
                .map(ConstraintViolation::getMessage) // récupérer les messages
                .reduce("", String::concat) // les concaténer
            );
        }
        // Si c'est un email valide on doit vérifier qu'il n'est pas déjà inscrit.
        else {
            // S'il est déjà inscrit on l'invalide
            if(DAOFactory.DAOU().readByEmail(email).getEmail() != null) {
                errors.put("email", "Cet email est déjà enregistré");
            }
        }
        
        if(!nameViolation.isEmpty() && (nom != null || !nom.isEmpty())) {
            errors.put("nom",
                nameViolation.stream() // convertir en stream
                .map(ConstraintViolation::getMessage) // récupérer les messages
                .reduce("", String::concat) // les concaténer
            );
        }
        
        /* Initialisation du résultat global de la validation. */
        if (errors.isEmpty()) {
            // On hash le mot de passe avant de le stocker en base.
            PasswordAuthentication pwa = new PasswordAuthentication();
            utilisateur.setPassword(pwa.hash(utilisateur.getPassword().toCharArray()));
            //On sauvegarde l'utilisateur dans la base
            DAOFactory.DAOU().save(utilisateur);
            result = "Succès de l'inscription.";
        } 
        else {
            result = "Échec de l'inscription.";
        }
        // Retourner le bean au code appelant
        return utilisateur;
    }
}
