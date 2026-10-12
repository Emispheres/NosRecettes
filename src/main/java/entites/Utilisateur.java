package entites;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 *
 * @author Guillaume Vergnaud
 */
public class Utilisateur implements Identifiable {

    private static final int MIN_PW_LENGTH = 3;
    private Integer id;
    @NotBlank(message = "Ce champ est obligatoire")
    @Email(message = "Ce n'est pas une adresse email valide")
    private String email;
    @NotBlank(message = "Ce champ est obligatoire")
    @Size(min = MIN_PW_LENGTH, message = "Mot de passe trop court")
    private String password;
    private StatutUtilisateur statut;

    public Utilisateur() {
        // Statut actif par défaut lors de la création.
        statut = StatutUtilisateur.ACTIF;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Email :").append(email);
        sb.append(", password :").append(password);
        sb.append(", statut : ").append(statut);
        return sb.toString();
    }

    // Getters and setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    
    public StatutUtilisateur getStatut() {
        return statut;
    }
    
    public void setStatut(StatutUtilisateur statut) {
        this.statut = statut;
    }
}
