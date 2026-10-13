package entites;

import dao.DAOFactory;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;

/**
 *
 * @author Guillaume Vergnaud
 */
public class Recette implements Identifiable {

    private Integer id;
    @NotBlank(message = "Ce champ est obligatoire")
    private String titre;
    private LocalDate date;
    private int auteur;
    @NotBlank(message = "Ce champ est obligatoire")
    private String contenu;

    public Recette() {
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(titre);
        sb.append(", publié le ").append(date);
        sb.append("par auteur=").append(auteur);
        sb.append(".\n").append(contenu);
        return sb.toString();
    }

    // Fait appel à la DAO pour retourner l'objet User complet qui est associé à l'ID stockée.
    public Utilisateur getAuthorBean() {
        return DAOFactory.DAOU().read(auteur);
    }

    // Getters et setters
    @Override
    public Integer getId() {
        return id;
    }

    @Override
    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public int getAuteur() {
        return auteur;
    }

    public void setAuteur(int auteur) {
        this.auteur = auteur;
    }

    public String getContenu() {
        return contenu;
    }

    public void setContenu(String contenu) {
        this.contenu = contenu;
    }

}
