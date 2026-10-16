package forms;

import dao.DAOFactory;
import entites.Recette;
import entites.Utilisateur;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.Part;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import java.io.File;
import java.io.IOException;
import static java.lang.Integer.parseInt;
import java.time.LocalDate;

/**
 *
 * @author Guillaume Vergnaud
 */
public class NouvelleRecetteForm extends BaseForm {
    private static final String TITRE = "titre";
    private static final String INGREDIENTS = "ingredients";
    private static final String DIFFICULTE = "difficulte";
    private static final String DESCRIPTION = "description";
    private static final String PHOTO = "photo";
    private static final String PHOTO_PATH = "/assets/images";
    
    
    // Méthode principale
    public Recette creerRecette(HttpServletRequest request) {
        // Création du validateur
        var factory = Validation.buildDefaultValidatorFactory();
        var validator = factory.getValidator();   
        
        // Récupération du contenu du formulaire
        int difficulteRecette = 0;
        String titreRecette = getParamValue(request, TITRE);
        String ingredientsRecette = getParamValue(request, INGREDIENTS);
        String descriptionRecette = getParamValue(request, DESCRIPTION);
        try {
            difficulteRecette = parseInt(getParamValue(request, DIFFICULTE));
        }
        catch (NumberFormatException ex) {}
        
        
        Recette recette = new Recette();
        recette.setTitre(titreRecette);
        recette.setIngredients(ingredientsRecette);
        recette.setDifficulte(difficulteRecette);
        recette.setDescription(descriptionRecette);
        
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
        
        System.out.println(errors);
        if(errors.isEmpty()) {
            Utilisateur tempUser = (Utilisateur) request.getSession().getAttribute("utilisateur");
            recette.setId_utilisateur(tempUser.getId());
            recette.setDate(LocalDate.now());
            
            // Sauvegarde de la photo sur le serveur
            // Assignation du nom de fichier dans le bean
            try {
                Part part = request.getPart(PHOTO);
                String fileName = getFileName(part);
                String fullPath = request.getServletContext().getRealPath(PHOTO_PATH) + File.separator + fileName;
                part.write(fullPath);
                recette.setPhoto(fileName);
                System.out.println(fullPath);
            }
            catch (IOException | ServletException ex) {
                System.getLogger(NouvelleRecetteForm.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
            
            System.out.println(recette.getPhoto());
            DAOFactory.DAOR().save(recette);
            
            
            result = "Nouvelle recette créée";
        }
        else {
            result = "Erreur lors de la création de la recette";
        }
        return recette;
    }
}
