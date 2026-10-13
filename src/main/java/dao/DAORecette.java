package dao;

import bdd.DBConnection;
import bdd.DBConnectionException;
import entites.Recette;
import java.awt.image.BufferedImage;
import java.sql.Blob;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Guillaume Vergnaud
 */

public class DAORecette extends DAO<Recette> {

    public DAORecette() {
        super("recette", "id");
    }

    public List<Recette> top3() {
        String sql = "SELECT * FROM recette r, recette r1"
                + "WHERE (DATEDIFF(NOW(), r.date_creation) < 30)"
                + "AND (DATEDIFF(NOW(), r1.date_creation) < 30) "
                + "HAVING (r.vote = MAX(r1.vote))"
                + "LIMIT 3";
        List<Recette> top = new ArrayList<>();
        try (PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                top.add(createEntity(rs));
            }
            return top;
        } catch (SQLException ex) {
            throw new DBConnectionException(ex);
        }
    }

    @Override
    protected Recette createEntity(ResultSet rs) {
        Recette recette = new Recette();

        try {
            recette.setId(rs.getInt(id_field));
            recette.setId_utilisateur(rs.getInt("id_utilisateur"));
            recette.setTitre(rs.getString("titre"));
            recette.setIngredients(rs.getString("ingredients"));
            recette.setDifficulte(rs.getInt("difficulte"));
            recette.setIngredients(rs.getString("description"));
            recette.setPhoto( (BufferedImage) rs.getBlob("photo"));
            recette.setDate(rs.getDate("date_creation").toLocalDate());
        } catch (SQLException ex) {
            throw new DBConnectionException(ex);
        }
        return recette;
    }

    @Override
    protected PreparedStatement createInsertStatement(Recette recette) throws DBConnectionException {
        String sql = "INSERT INTO " + table + " (id_utilisateur, titre, ingredients, difficulte, description, photo, date_creation) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try {
            PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
            stmt.setInt(1, recette.getId_utilisateur());
            stmt.setString(2, recette.getTitre());
            stmt.setString(3, recette.getIngredients());
            stmt.setInt(4, recette.getDifficulte());
            stmt.setString(5, recette.getDescription());
            stmt.setBlob(6, (Blob) recette.getPhoto());
            stmt.setDate(7, Date.valueOf(recette.getDate()));
            return stmt;
        } catch (SQLException ex) {
            throw new DBConnectionException(ex);
        }
    }

    @Override
    protected PreparedStatement createUpdateStatement(Recette recette) throws DBConnectionException {
        String sql = "UPDATE " + table
                + " SET id_utilisateur = ?, titre = ?, ingredients = ?, difficulte = ?, description = ?, photo = ?, date_creation = ?"
                + " WHERE " + id_field + " = ?";
        try {
            PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql);
            stmt.setInt(1, recette.getId_utilisateur());
            stmt.setString(2, recette.getTitre());
            stmt.setString(3, recette.getIngredients());
            stmt.setInt(4, recette.getDifficulte());
            stmt.setString(5, recette.getDescription());
            stmt.setBlob(6, (Blob) recette.getPhoto());
            stmt.setDate(7, Date.valueOf(recette.getDate()));
            stmt.setInt(8, recette.getId());
            return stmt;
        } catch (SQLException ex) {
            throw new DBConnectionException(ex);
        }
    }
}
