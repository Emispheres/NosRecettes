package dao;

/**
 *
 * @author Guillaume Vergnaud
 * Pattern Singleton, constructeur privé et méthodes statiques.
 * Impossible d'instancier la classe et les méthodes statiques instancient les attributs au premier appel.
 * Il suffit d'appeller la Factory pour récupérer la même instance de DAO à chaque appel.
 */
public final class DAOFactory {
    
    private static DAORecette daor;
    private static DAOUtilisateur daou;
    private static DAOCommentaire daoc;
    
    private DAOFactory() {}
    
    public static DAORecette DAOR() {
        if(daor == null) {
            daor = new DAORecette();
        }
        return daor;
    }
    public static DAOUtilisateur DAOU() {
        if(daou == null) {
            daou = new DAOUtilisateur();
        }
        return daou;
    }
    
    public static DAOCommentaire DAOC(){
        if(daoc == null) {
            daoc = new DAOCommentaire();
        }
        return daoc;
    }
}
