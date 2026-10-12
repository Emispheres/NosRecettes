package entites;

import entites.Identifiable;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 *
 * @author Guillaume Vergnaud
 */
public class Utilisateur implements Identifiable {

    private static final int MIN_NAME_LENGTH = 3;
    private static final int MIN_PW_LENGTH = 3;
    private Integer id;
    @NotBlank(message = "Ce champ est obligatoire")
    @Email(message = "Ce n'est pas une adresse email valide")
    private String email;
    @NotBlank(message = "Ce champ est obligatoire")
    @Size(min = MIN_PW_LENGTH, message = "Mot de passe trop court")
    private String password;
    @Size(min = MIN_NAME_LENGTH, message = "Nom trop court")
    private String name;

    public Utilisateur() {
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Email :").append(email);
        sb.append(", password :").append(password);
        sb.append(", name :").append(name);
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
