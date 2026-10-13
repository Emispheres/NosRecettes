package dao;

import bdd.DBConnection;
import bdd.DBConnectionException;
import entites.Recette;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author Guillaume Vergnaud
 */

public class DAORecette extends DAO<Recette> {
    
    public DAORecette() {
        super("recette","id");
    }

    @Override
    protected Recette createEntity(ResultSet rs) {
        Recette article = new Recette();
        
        try {
            article.setId(rs.getInt(id_field));
            article.setTitre(rs.getString("titre"));
            article.setDate(rs.getDate("dateCreation").toLocalDate());
            article.setAuteur(rs.getInt("auteur"));
            article.setContenu(rs.getString("contenu"));
        } catch (SQLException ex) {
            throw new DBConnectionException(ex);
        }
        return article;
    }

    @Override
    protected PreparedStatement createInsertStatement(Recette article) throws DBConnectionException {
        String sql = "INSERT INTO " + table + " (titre, dateCreation, auteur, contenu) VALUES (?, ?, ?, ?)";
        try {
            PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
            stmt.setString(1, article.getTitre());
            stmt.setDate(2, Date.valueOf(article.getDate()));
            stmt.setInt(3, article.getAuteur());
            stmt.setString(4, article.getContenu());
            
            return stmt;
        } catch (SQLException ex) {
            throw new DBConnectionException(ex);
        }
    }

    @Override
    protected PreparedStatement createUpdateStatement(Recette article) throws DBConnectionException {
        String sql = "UPDATE " + table
                + " SET titre = ?, dateCreation = ?, auteur = ?, contenu = ?"
                + " WHERE " + id_field + " = ?";
        try {
            PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql);
            stmt.setString(1, article.getTitre());
            stmt.setDate(2, Date.valueOf(article.getDate()));
            stmt.setInt(3, article.getAuteur());
            stmt.setString(4, article.getContenu());
            stmt.setInt(5, article.getId());
            return stmt;
        } catch (SQLException ex) {
            throw new DBConnectionException(ex);
        }
    }
}
