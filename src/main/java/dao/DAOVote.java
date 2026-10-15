/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import bdd.DBConnection;
import bdd.DBConnectionException;
import entites.Vote;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author David
 */
public class DAOVote extends DAO<Vote> {

    public DAOVote() {
        super("vote", "id");
    }

    public boolean existe(int id_utilisateur, int id_recette) {
        String sql = "SELECT 1 FROM vote WHERE id_utilisateur = ? AND id_recette = ?";
        try (PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);) {
            stmt.setInt(1, id_utilisateur);
            stmt.setInt(2, id_recette);

            ResultSet rs = stmt.executeQuery();
            return rs.next();
        } catch (SQLException ex) {
            throw new DBConnectionException(ex);
        }

    }

    public int countVote(int id_recette, boolean positif) {
        String sql = "SELECT COUNT (*) FROM vote WHERE id_recette = ? AND vote_positif = ?";
        try (PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql)) {
            stmt.setInt(1, id_recette);
            stmt.setBoolean(2, positif);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                } else {
                    return 0;
                }
            }
        } catch (SQLException ex) {
            throw new DBConnectionException(ex);
        }
    }

//    public int calculRatio(int id_recette) {
//        String sql = "SELECT COUNT (*) FROM vote WHERE(id_recette) VALUES (?)";
//        int ratio = 0;
//        try (PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql)) {
//            ResultSet rs = stmt.executeQuery();
//            if (rs.next()) {
//                ratio = rs.getInt(1);
//            }
//            return count;
//        } catch (SQLException ex) {
//            throw new DBConnectionException(ex);
//        }
//    }
    
    @Override
    protected Vote createEntity(ResultSet rs) {
        Vote vote = new Vote();

        try {
            vote.setId(rs.getInt(id_field));
            vote.setId_utilisateur(rs.getInt("id_utilisateur"));
            vote.setId_recette(rs.getInt("id_recette"));
            vote.setVote(rs.getBoolean("vote_positif"));
        } catch (SQLException ex) {
            throw new DBConnectionException(ex);
        }
        return vote;
    }

    @Override
    protected PreparedStatement createInsertStatement(Vote entity) throws DBConnectionException {
        String sql = "INSERT INTO vote (id_utilisateur, id_recette, vote_positif) VALUES (?, ?, ?)";
        try {
            PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
            stmt.setInt(1, entity.getId_utilisateur());
            stmt.setInt(2, entity.getId_recette());
            stmt.setBoolean(3, entity.isVote());

            return stmt;
        } catch (SQLException ex) {
            throw new DBConnectionException(ex);
        }
    }

    @Override
    protected PreparedStatement createUpdateStatement(Vote entity) throws DBConnectionException {
        String sql = "UPDATE vote SET id_utilisateur = ?, id_recette = ?"
                + " WHERE " + id_field + " = ?";
        try {
            PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql);
            stmt.setInt(1, entity.getId_utilisateur());
            stmt.setInt(2, entity.getId_recette());
            stmt.setInt(3, entity.getId());
            return stmt;
        } catch (SQLException ex) {
            throw new DBConnectionException(ex);
        }
    }
}
