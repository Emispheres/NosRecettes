package dao;

import bdd.DBConnection;
import bdd.DBConnectionException;
import entites.Commentaire;
import entites.StatutCommentaire;
import entites.StatutUtilisateur;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * DAO des commentaires, dans le même style que DAORecette. Les opérations
 * génériques (recherche par id, suppression...) sont celles héritées de DAO.
 */
public class DAOCommentaire extends DAO<Commentaire> {

    public DAOCommentaire() {
        super("commentaire", "id");
    }

    @Override
    protected Commentaire createEntity(ResultSet rs) {
        Commentaire commentaire = new Commentaire();

        try {
            commentaire.setId(rs.getInt(id_field));
            commentaire.setContenu(rs.getString("contenu"));
            commentaire.setStatut(StatutCommentaire.valueOf(rs.getString("statut")));
            commentaire.setDateCreation(rs.getTimestamp("date_creation").toLocalDateTime());
            commentaire.setIdAuteur(rs.getInt("id_utilisateur"));
            commentaire.setIdRecette(rs.getInt("id_recette"));
        } catch (SQLException ex) {
            throw new DBConnectionException(ex);
        }
        return commentaire;
    }

    /* Le statut (NORMAL) et la date de création sont fournis par 
     * les valeurs par défaut de la base
     */
    @Override
    protected PreparedStatement createInsertStatement(Commentaire commentaire) throws DBConnectionException {
        String sql = "INSERT INTO " + table + " (contenu, id_utilisateur, id_recette) VALUES (?, ?, ?)";
        try {

            PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
            stmt.setString(1, commentaire.getContenu());
            stmt.setInt(2, commentaire.getIdAuteur());
            stmt.setInt(3, commentaire.getIdRecette());

            return stmt;
        } catch (SQLException ex) {
            throw new DBConnectionException(ex);
        }
    }

    @Override
    protected PreparedStatement createUpdateStatement(Commentaire commentaire) throws DBConnectionException {
        String sql = "UPDATE " + table
                + " SET contenu = ?, statut = ?, id_utilisateur = ?, id_recette = ?"
                + " WHERE " + id_field + " = ?";

        try {
            PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql);
            stmt.setString(1, commentaire.getContenu());
            stmt.setString(2, commentaire.getStatut().name());
            stmt.setInt(3, commentaire.getIdAuteur());
            stmt.setInt(4, commentaire.getIdRecette());
            stmt.setInt(5, commentaire.getId());
            return stmt;
        } catch (SQLException ex) {
            throw new DBConnectionException(ex);
        }
    }

    /**
     * Signale un commentaire. Ne fonctionne que s'il est NORMAL.
     */
    public boolean signaler(int id) {
        return changerStatut(id, StatutCommentaire.NORMAL, StatutCommentaire.SIGNALE);
    }

    /**
     * Validation par l'administrateur. Le commentaire ne pourra plus être
     * signale siVALIDE
     */
    public boolean valider(int id) {
        return changerStatut(id, StatutCommentaire.SIGNALE, StatutCommentaire.VALIDE);
    }

    // Le test sur l'ancien statut est dans le WHERE : l'opération est atomique
    private boolean changerStatut(int id, StatutCommentaire ancien, StatutCommentaire nouveau) {
        String sql = "UPDATE " + table + " SET statut = ? WHERE " + id_field + " = ? AND statut = ?";
        try (PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql)) {
            stmt.setString(1, nouveau.name());
            stmt.setInt(2, id);
            stmt.setString(3, ancien.name());
            return stmt.executeUpdate() > 0;
        } catch (SQLException ex) {
            throw new DBConnectionException(ex);
        }
    }

    // Liste les commentaires d'une recette, du plus ancien au plus récent
    public List<Commentaire> listerParRecette(int idRecette) {
        String sql = "SELECT * FROM commentaire WHERE id_recette = ? ORDER BY date_creation ASC";

        List<Commentaire> liste = new ArrayList<>();

        try (PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql)) {
            stmt.setInt(1, idRecette);                  // remplace le "?" par l'id de la recette
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {                     // pour chaque ligne trouvée
                    liste.add(createEntity(rs));        // on crée un commentaire et on l'ajoute
                }
            }
        } catch (SQLException ex) {
            throw new DBConnectionException(ex);
        }
        return liste;
    }

    public List<Commentaire> listerSignales() {
        // on selectionne toutes les colonnes du commentaire et les join avec les utilisateur
        // pour trouver ceux qui sont des commentaires signalés et sortir l'utilisateur
        String sql = "SELECT c.*, u.email AS email_auteur, u.statut AS statut_auteur "
                + "FROM commentaire c JOIN utilisateur u ON u.id = c.id_utilisateur "
                + "WHERE c.statut = ? ORDER BY c.date_creation ASC";

        List<Commentaire> liste = new ArrayList<>();

        try (PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql)) {
            stmt.setString(1, StatutCommentaire.SIGNALE.name());                  // remplace le "?" par l'id de la recette
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Commentaire commentaire = createEntity(rs);
                    commentaire.setEmailAuteur(rs.getString("email_auteur"));
                    commentaire.setAuteurSupprime(StatutUtilisateur.SUPPRIME.name().equals(rs.getString("statut_auteur")));
                    liste.add(commentaire);        // on crée un commentaire et on l'ajoute
                }
            }
        } catch (SQLException ex) {
            throw new DBConnectionException(ex);
        }
        return liste;
    }
}
