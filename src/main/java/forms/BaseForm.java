package forms;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.Part;
import java.util.HashMap;
import java.util.Map;

/**
 * Classe de base pour tous les formulaires de l'application.
 * @author Guillaume Vergnaud
 */
public abstract class BaseForm {
    protected String result;
    protected final Map<String, String> errors = new HashMap<>();
    
    public String getResult() {return result;}    
    public Map<String, String> getErrors() {return errors;} 
    
    /*
    * Méthode utilitaire qui retourne null si un champ est vide, et son contenu sinon.
    */
    protected static String getParamValue(HttpServletRequest request, String paramKey) {
        String value = request.getParameter(paramKey);
        if (value == null || value.trim().length() == 0) {
            return null;
        } 
        else {
            return value.trim();
        }
    }
    
    // Methode qui renvoie le nom d'un fichier à partir d'une partie de requête
    protected static String getFileName( Part part ) {
        for ( String content : part.getHeader( "content-disposition" ).split( ";" ) ) {
            if ( content.trim().startsWith( "filename" ) )
                return content.substring( content.indexOf( "=" ) + 2, content.length() - 1 );
        }
        return "Default.file";
    }
}
