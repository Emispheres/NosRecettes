package dao;

import bdd.DBConnection;
import bdd.DBConnectionException;
import entites.Recette;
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
        String sql = "SELECT r.*, SUM(v.vote_positif) / COUNT(v.id) AS score "
                + "FROM recette r "
                + "JOIN vote v ON v.id_recette = r.id "
                + "WHERE DATEDIFF(NOW(), r.date_creation) < 30 "
                + "GROUP BY r.id "
                + "ORDER BY score DESC, COUNT(v.id) DESC "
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

    
    // on doit effectuer en plusieurs fois car delete ne peut se faire que dans une table
    public void supprimerRecette(int id_recette) {
        String sql = "DELETE FROM vote WHERE id_recette = ?";
        try (PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql)) {
            stmt.setInt(1, id_recette);
            stmt.executeUpdate();
        } catch (SQLException ex) {
            throw new DBConnectionException(ex);
        }
        String sql2 = "DELETE FROM commentaire WHERE id_recette = ?";
        try (PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql2)) {
            stmt.setInt(1, id_recette);
            stmt.executeUpdate();
            delete(id_recette);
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
            recette.setDescription(rs.getString("description"));
            recette.setDifficulte(rs.getInt("difficulte"));
            recette.setPhoto(rs.getString("photo"));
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
            stmt.setString(6, recette.getPhoto());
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
            stmt.setString(6, recette.getPhoto());
            stmt.setDate(7, Date.valueOf(recette.getDate()));
            stmt.setInt(8, recette.getId());
            return stmt;
        } catch (SQLException ex) {
            throw new DBConnectionException(ex);
        }
    }
}
