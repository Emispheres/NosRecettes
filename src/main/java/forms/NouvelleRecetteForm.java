package forms;

import dao.DAOFactory;
import entites.Recette;
import entites.Utilisateur;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import java.time.LocalDate;

/**
 *
 * @author Guillaume Vergnaud
 */
public class NouvelleRecetteForm extends BaseForm {
    private final String TITRE = "titre";
    private final String CONTENU = "contenu";
    
    // Méthode principale
    public Recette creerArticle(HttpServletRequest request) {
        // Création du validateur
        var factory = Validation.buildDefaultValidatorFactory();
        var validator = factory.getValidator();   
        
        // Récupération du contenu du formulaire
        String titreArticle = getParamValue(request, TITRE);
        String contenuArticle = getParamValue(request, CONTENU);
        
        Recette recette = new Recette();
        recette.setTitre(titreArticle);
        recette.setContenu(contenuArticle);
        
        var titreViolation = validator.validateProperty(recette, "titre");
        var contenuViolation = validator.validateProperty(recette, "contenu");
        
        if(!titreViolation.isEmpty()) {
            errors.put("titre",
                    titreViolation.stream() // convertir en stream
                    .map(ConstraintViolation::getMessage) // récupérer les messages
                    .reduce("", String::concat) // les concaténer
                );
        }
        if(!contenuViolation.isEmpty()) {
            errors.put("contenu",
                    contenuViolation.stream() // convertir en stream
                    .map(ConstraintViolation::getMessage) // récupérer les messages
                    .reduce("", String::concat) // les concaténer
                );
        }
        
        if(errors.isEmpty()) {
            Utilisateur tempUser = (Utilisateur) request.getSession().getAttribute("user");
            recette.setId_utilisateur(tempUser.getId());
            recette.setDate(LocalDate.now());
            System.out.println(recette);
            DAOFactory.DAOA().save(recette);
            
            result = "Nouvelle recette créé";
        }
        else {
            result = "Erreur lors de la création de la recette";
        }
        return recette;
    }
}
