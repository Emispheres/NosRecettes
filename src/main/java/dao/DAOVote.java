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

<<<<<<< HEAD
    
/*************************************************
 * Fonctions de base
 *************************************************
 */
=======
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
>>>>>>> main
    @Override
    protected Vote createEntity(ResultSet rs) {
        Vote vote = new Vote();

        try {
            vote.setId(rs.getInt(id_field));
            vote.setId_utilisateur(rs.getInt("id_auteur"));
            vote.setId_recette(rs.getInt("id_recette"));
            vote.setVote(rs.getBoolean("vote_positif"));
        } catch (SQLException ex) {
            throw new DBConnectionException(ex);
        }
        return vote;
    }

    @Override
    protected PreparedStatement createInsertStatement(Vote entity) throws DBConnectionException {
        String sql = "INSERT INTO vote (id_auteur, id_recette, vote_positif) VALUES (?, ?, ?)";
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
        String sql = "UPDATE vote SET id_auteur = ?, id_recette = ?"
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
<<<<<<< HEAD
    
    
    public boolean existe(int id_utilisateur, int id_recette) {
        String sql = "SELECT * FROM vote WHERE id_auteur = ? AND id_recette = ? LIMIT 1 ";
        try (PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);) {
            stmt.setInt(1, id_utilisateur);
            stmt.setInt(2, id_recette);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return true;
            } else {
                return false;
            }

        } catch (SQLException ex) {
            throw new DBConnectionException(ex);
        }
    }
    
    // Emile
    public int compterVotes(int idRecette) {
        String sql = "SELECT COUNT(*) FROM vote WHERE id_recette = ?";
        return compter(sql, idRecette);
    }

    public int compterVotesPositifs(int idRecette) {
        String sql = "SELECT COUNT(*) FROM vote WHERE id_recette = ? AND vote_positif = TRUE";
        return compter(sql, idRecette);
    }

    // compter nombre de vote
    public int compter(String sql, int idRecette) {
        
        try (PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql)) {
            stmt.setInt(1, idRecette);
            try (ResultSet rs = stmt.executeQuery()) {
                rs.next();
                return rs.getInt(1);
            }
            
        } catch (SQLException ex) {
            throw new DBConnectionException(ex);
        }
    }

    //calcul score
    public int calculerScore(int idRecette) {
        int total = compterVotes(idRecette); // Vote TOTAL
        int positifs = compterVotesPositifs(idRecette); // vote POSITIF

        if (total == 0) {
            return 0;
        }
        return positifs * 100 / total; // SCORE FINAL
    }
    
=======
>>>>>>> main
}
