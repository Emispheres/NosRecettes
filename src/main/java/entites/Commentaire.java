/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entites;

import java.time.LocalDateTime;

/**
 *
 * @author Emile Dzawa
 */
public class Commentaire implements Identifiable {

    /**
     * Variables *
     */
    public static final String TEXTE_SUPPRIME
            = "Commentaire supprimé, ça pédale dans la choucroute !";

    private Integer id;
    private int idAuteur;
    private int idRecette;
    private String contenu;
    private StatutCommentaire statut = StatutCommentaire.NORMAL;
    private LocalDateTime dateCreation ;

    // Remplis uniquement par les requêtes avec jointure sur utilisateur (affichage)
    private String emailAuteur;
    private boolean auteurSupprime;

    /**
     * Constructeur *
     */
    public Commentaire() {
    }

    /**
     * Getters et Setters *
     */
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getIdAuteur() {
        return idAuteur;
    }

    public void setIdAuteur(int idAuteur) {
        this.idAuteur = idAuteur;
    }

    public int getIdRecette() {
        return idRecette;
    }

    public void setIdRecette(int idRecette) {
        this.idRecette = idRecette;
    }

    public String getContenu() {
        return contenu;
    }

    public void setContenu(String contenu) {
        this.contenu = contenu;
    }

    public StatutCommentaire getStatut() {
        return statut;
    }

    public void setStatut(StatutCommentaire statut) {
        this.statut = statut;
    }

    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }

    public String getEmailAuteur() {
        return emailAuteur;
    }

    public void setEmailAuteur(String emailAuteur) {
        this.emailAuteur = emailAuteur;
    }

    public boolean isAuteurSupprime() {
        return auteurSupprime;
    }

    public void setAuteurSupprime(boolean auteurSupprime) {
        this.auteurSupprime = auteurSupprime;
    }

    /**
     * Fonctions *
     */
    public String getContenuAffiche() {

        if (auteurSupprime) {
            return TEXTE_SUPPRIME;
        } else {
            return contenu;
        }

        //return auteurSupprime ? TEXTE_SUPPRIME : contenu;
    }

    public boolean isSignalable() {
        return statut == StatutCommentaire.NORMAL;
    }

}
