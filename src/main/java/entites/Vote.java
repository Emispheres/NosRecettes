/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entites;

/**
 *
 * @author David
 */
public class Vote implements Identifiable{
    
    private Integer id;
    private int id_utilisateur;
    private int id_recette;
    private boolean vote;
    
    public Vote(){
        }

    public Vote(int id_utilisateur, int id_recette, boolean vote) {
        this.id_utilisateur = id_utilisateur;
        this.id_recette = id_recette;
        this.vote = vote;
    }
    
    public boolean estPositif() {
        return vote;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getId_utilisateur() {
        return id_utilisateur;
    }

    public void setId_utilisateur(int id_utilisateur) {
        this.id_utilisateur = id_utilisateur;
    }

    public int getId_recette() {
        return id_recette;
    }

    public void setId_recette(int id_recette) {
        this.id_recette = id_recette;
    }

    public boolean isVote() {
        return vote;
    }

    public void setVote(boolean vote) {
        this.vote = vote;
    }
    
    

    
}
