package dao;

/**
 *
 * @author Guillaume Vergnaud
 * Pattern Singleton, constructeur privé et méthodes statiques.
 * Impossible d'instancier la classe et les méthodes statiques instancient les attributs au premier appel.
 * Il suffit d'appeller la Factory pour récupérer la même instance de DAO à chaque appel.
 */
public final class DAOFactory {
    private static DAORecette daoa;
    private static DAOUtilisateur daou;
    
    private DAOFactory() {}
    
    public static DAORecette DAOA() {
        if(daoa == null) {
            daoa = new DAORecette();
        }
        return daoa;
    }
    
    public static DAOUtilisateur DAOU() {
        if(daou == null) {
            daou = new DAOUtilisateur();
        }
        return daou;
    }
}
