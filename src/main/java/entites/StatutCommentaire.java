/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package entites;

/**
 *
 * @author Emile Dzawa
 */
/**
 * Statut d'un commentaire.
 * NORMAL  : jamais signalé, peut être signalé
 * SIGNALE : signalé, en attente de décision de l'administrateur
 * VALIDE  : validé par l'administrateur, ne peut plus être signalé
 */

public enum StatutCommentaire {
    NORMAL("Normal"), SIGNALE("Signalé"), VALIDE("Valide");
    
    private final String statut;
    
    private StatutCommentaire(String statut) {
        this.statut = statut;
    }
    
    @Override 
    public String toString() {
        return this.statut;
    }
    
}
