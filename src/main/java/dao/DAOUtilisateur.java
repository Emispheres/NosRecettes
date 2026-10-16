package dao;

import bdd.DBConnection;
import bdd.DBConnectionException;
import entites.StatutUtilisateur;
import entites.Utilisateur;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author Guillaume Vergnaud
 */
public class DAOUtilisateur extends DAO<Utilisateur> {

    public DAOUtilisateur() {
        super("utilisateur", "id");
    }

    @Override
    protected Utilisateur createEntity(ResultSet rs) {
        Utilisateur utilisateur = new Utilisateur();

        try {
            utilisateur.setId(rs.getInt(id_field));
            utilisateur.setEmail(rs.getString("email"));
            utilisateur.setPassword(rs.getString("motdepasse"));
            utilisateur.setStatut(StatutUtilisateur.valueOf(rs.getString("statut")));
        } catch (SQLException ex) {
            throw new DBConnectionException(ex);
        }
        return utilisateur;
    }

    @Override
    protected PreparedStatement createInsertStatement(Utilisateur utilisateur) throws DBConnectionException {
        String sql = "INSERT INTO " + table + " (email, motdepasse, statut) VALUES (?, ?, ?)";
        try {
            PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
            stmt.setString(1, utilisateur.getEmail());
            stmt.setString(2, utilisateur.getPassword());
            stmt.setString(3, utilisateur.getStatut().name());
            System.out.println(stmt.toString());
            return stmt;
        } catch (SQLException ex) {
            throw new DBConnectionException(ex);
        }
    }

    @Override
    protected PreparedStatement createUpdateStatement(Utilisateur utilisateur) throws DBConnectionException {
        String sql = "UPDATE " + table
                + " SET email = ?, motdepasse = ?, statut = ?"
                + " WHERE " + id_field + " = ?";
        try {
            PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql);
            stmt.setString(1, utilisateur.getEmail());
            stmt.setString(2, utilisateur.getPassword());
            stmt.setString(3, utilisateur.getStatut().name());
            stmt.setInt(4, utilisateur.getId());
            return stmt;
        } catch (SQLException ex) {
            throw new DBConnectionException(ex);
        }
    }

    /**
     * Retourne un bean User d'après un email fourni
     *
     * @param email l'email correspondant
     * @return un objet de type User ou Null si introuvable
     */
    public Utilisateur readByEmail(String email) {
        Utilisateur utilisateur = new Utilisateur();
        // On ne prend que le premier vu que l'email doit être unique
        String sql = "SELECT * FROM " + table + " WHERE email=? LIMIT 1";
        try (PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql)) {
            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                utilisateur = createEntity(rs);
            }
            return utilisateur;
        } catch (SQLException ex) {
            throw new DBConnectionException(ex);
        }
    }

    private boolean changerStatut(int id, StatutUtilisateur ancien, StatutUtilisateur nouveau) {
        String sql = "UPDATE " + table + " SET statut = ? WHERE " + id_field + " = ? AND statut = ?";
        try (PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql)) {
            stmt.setString(1, nouveau.name());
            stmt.setInt(2, id);
            stmt.setString(3, ancien.name());
            return stmt.executeUpdate() >0;
        } catch (SQLException ex) {
            throw new DBConnectionException(ex);
        }
    }

    public boolean reactiver(int id) {
        return changerStatut(id, StatutUtilisateur.DESACTIVE, StatutUtilisateur.ACTIF);
    }

    public boolean desactiver(int id) {
        return changerStatut(id, StatutUtilisateur.ACTIF, StatutUtilisateur.DESACTIVE);
    }

    
    // supprimer "cache" juste l'user, on garde l'email en base pour empecher la réinscription
    public boolean supprimer(int id) {
        String sql = "UPDATE " + table + " SET statut = ? WHERE " + id_field + " = ? AND statut IN (?, ?)";
        try (PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql)) {
            stmt.setString(1, StatutUtilisateur.SUPPRIME.name());
            stmt.setInt(2, id);
            stmt.setString(3, StatutUtilisateur.ACTIF.name());
            stmt.setString(4, StatutUtilisateur.DESACTIVE.name());
            return stmt.executeUpdate() >0;
        } catch (SQLException ex) {
            throw new DBConnectionException(ex);
        }
    }

}
