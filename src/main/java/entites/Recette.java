package entites;

import dao.DAOFactory;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.awt.image.BufferedImage;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 *
 * @author Guillaume Vergnaud
 */
public class Recette implements Identifiable {

    private static final int MIN_DIFFICULTE = 1;
    private static final int MAX_DIFFICULTE = 5;

    private Integer id;
    private int id_utilisateur;
    @NotBlank(message = "Ce champ est obligatoire")
    private String titre;
    @NotBlank(message = "Ce champ est obligatoire")
    private String ingredients;
    @NotNull(message = "Ce champ est obligatoire")
    @Min(value = MIN_DIFFICULTE, message = "Difficulté trop basse")
    @Max(value = MAX_DIFFICULTE, message = "Difficulté trop haute")
    private int difficulte;
    @NotBlank(message = "Ce champ est obligatoire")
    private String description;
    private String photo;
    private LocalDate date;

    private int score;        // pourcentage de votes positifs
    private int nombreVotes;  // nombre total de votes

    public Recette() {
        // Date du jour par défaut à la création
        date = LocalDate.now();
    }

    public boolean isVotable() {
        long joursEcoules = ChronoUnit.DAYS.between(date, LocalDate.now());
        return joursEcoules < 30;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(titre);
        sb.append(", publié le ").append(date);
        sb.append("par auteur=").append(id_utilisateur);
        return sb.toString();
    }
    // Fait appel à la DAO pour retourner l'objet User complet qui est associé à l'ID stockée.

    public Utilisateur getAuthorBean() {
        return DAOFactory.DAOU().read(id_utilisateur);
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

    public int getId_utilisateur() {
        return id_utilisateur;
    }

    public void setId_utilisateur(int id_utilisateur) {
        this.id_utilisateur = id_utilisateur;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getIngredients() {
        return ingredients;
    }

    public void setIngredients(String ingredients) {
        this.ingredients = ingredients;
    }

    public int getDifficulte() {
        return difficulte;
    }

    public void setDifficulte(int difficulte) {
        this.difficulte = difficulte;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
}
