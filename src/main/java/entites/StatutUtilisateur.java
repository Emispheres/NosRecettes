package entites;

/**
 *
 * @author Guillaume Vergnaud
 */
public enum StatutUtilisateur {
    ACTIF("Actif"), DESACTIVE("Désactivé"), SUPPRIME("Supprimé"), ADMIN("Admin");
    
    private final String statut;
    
    private StatutUtilisateur(String statut) {
        this.statut = statut;
    }
    
    @Override 
    public String toString() {
        return this.statut;
    }
}
