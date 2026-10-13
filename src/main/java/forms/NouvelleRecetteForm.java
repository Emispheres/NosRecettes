package forms;

import dao.DAOFactory;
import entites.Recette;
import entites.Utilisateur;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import java.awt.image.BufferedImage;
import static java.lang.Integer.parseInt;
import java.time.LocalDate;

/**
 *
 * @author Guillaume Vergnaud
 */
public class NouvelleRecetteForm extends BaseForm {
    private final String TITRE = "titre";
    private final String INGREDIENTS = "ingredients";
    private final String DIFFICULTE = "difficulte";
    private final String DESCRIPTION = "description";
    private final String PHOTO = "photo";
    
    
    // Méthode principale
    public Recette creerRecette(HttpServletRequest request) {
        // Création du validateur
        var factory = Validation.buildDefaultValidatorFactory();
        var validator = factory.getValidator();   
        
        // Récupération du contenu du formulaire
        String titreRecette = getParamValue(request, TITRE);
        String ingredientsRecette = getParamValue(request, INGREDIENTS);
        int difficulteRecette = 0;
        try {
            difficulteRecette = parseInt(getParamValue(request, DIFFICULTE));
        }
        catch (NumberFormatException ex) {}
        String descriptionRecette = getParamValue(request, DESCRIPTION);
        BufferedImage photoRecette;
        photoRecette = (BufferedImage) getParamValue(request, PHOTO);
        
        
        Recette recette = new Recette();
        recette.setTitre(titreRecette);
        recette.setIngredients(ingredientsRecette);
        recette.setDifficulte(difficulteRecette);
        recette.setDescription(descriptionRecette);
        recette.setPhoto(photoRecette);
        
        var titreViolation = validator.validateProperty(recette, "titre");
        var ingredientsViolation = validator.validateProperty(recette, "ingredients");
        var difficulteViolation = validator.validateProperty(recette, "difficulte");
        var descriptionViolation = validator.validateProperty(recette, "description");
        
        
        if(!titreViolation.isEmpty()) {
            errors.put("titre",
                    titreViolation.stream() // convertir en stream
                    .map(ConstraintViolation::getMessage) // récupérer les messages
                    .reduce("", String::concat) // les concaténer
            );
        }
        
        if(!ingredientsViolation.isEmpty()) {
            errors.put("ingredients",
                    ingredientsViolation.stream() // convertir en stream
                    .map(ConstraintViolation::getMessage) // récupérer les messages
                    .reduce("", String::concat) // les concaténer
            );
        }
        
        if(!difficulteViolation.isEmpty()) {
            errors.put("difficulte",
                    difficulteViolation.stream() // convertir en stream
                    .map(ConstraintViolation::getMessage) // récupérer les messages
                    .reduce("", String::concat) // les concaténer
            );
        }
        
        if(!descriptionViolation.isEmpty()) {
            errors.put("description",
                    descriptionViolation.stream() // convertir en stream
                    .map(ConstraintViolation::getMessage) // récupérer les messages
                    .reduce("", String::concat) // les concaténer
            );
        }
        
        if(errors.isEmpty()) {
            Utilisateur tempUser = (Utilisateur) request.getSession().getAttribute("utilisateur");
            recette.setId_utilisateur(tempUser.getId());
            recette.setDate(LocalDate.now());
            System.out.println(recette);
            DAOFactory.DAOR().save(recette);
            
            result = "Nouvelle recette créée";
        }
        else {
            result = "Erreur lors de la création de la recette";
        }
        return recette;
    }
}
