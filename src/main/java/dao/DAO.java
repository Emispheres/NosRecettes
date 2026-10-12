package dao;

import bdd.DBConnection;
import bdd.DBConnectionException;
import entites.Identifiable;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;

/**
 *
 * @author Guillaume Vergnaud
 * @param <T> Type de la DAO
 * Classe abstraite de base de la DAO avec généricité.
 * Contient le CRUD + list() et count() ainsi que save() qui détermine l'appel à create() ou update() selon.
 * Instanciable sur n'importe quel type pourvu qu'il contienne les méthodes createEntity(),
 * createInsertStatement et createUpdate() statement pour aligner manuellement l'objet SQL sur la classe Java.
 */
public abstract class DAO<T extends Identifiable> {
    protected String table;
    protected String id_field;
        
    public DAO(String table, String id_field) {
        this.table = table;
        this.id_field = id_field;
    }
    
    // Méthodes à overrider pour pouvoir instancer une DAO<Type>
    protected abstract T createEntity(ResultSet rs);
    protected abstract PreparedStatement createInsertStatement(T entity) throws DBConnectionException;
    protected abstract PreparedStatement createUpdateStatement(T entity) throws DBConnectionException;
    
    protected void create(T entity) throws DBConnectionException {
        try {
            var stmt = createInsertStatement(entity);
            stmt.executeUpdate();
            var keys = stmt.getGeneratedKeys();
            if (keys.next()) {
                int key = keys.getInt(1);
                entity.setId(key);
            }
        } catch (SQLException ex) {
            throw new DBConnectionException(ex);
        }
    }
    
    public T read(int id) {
        T entity = null;
        String sql = "SELECT * FROM "+table+" WHERE "+id_field+"=?";
        try(PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if(rs.next()) {
                entity = createEntity(rs);
            }
            return entity;
        }
        catch(SQLException ex) {
            throw new DBConnectionException(ex);
        }
    }
    
    protected void update(T entity) throws DBConnectionException {
        try {
            var stmt = createUpdateStatement(entity);
            stmt.executeUpdate();
        } catch (SQLException ex) {
            throw new DBConnectionException(ex);
        }
    }
    
    public void delete(T entity) {
        delete(entity.getId());
    }
    
    public void delete(int id) {
        String sql = "DELETE FROM "+table+" WHERE "+id_field+"=?";
        try(PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
        catch(SQLException ex) {
            throw new DBConnectionException(ex);
        }
    }
    
    public int count() {
        String sql = "SELECT COUNT(*) FROM "+table;
        int count = 0;
        try(PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();
            if(rs.next()) {
                count = rs.getInt(1);
            }
            return count;
        }
        catch(SQLException ex) {
            throw new DBConnectionException(ex);
        }
    }
    
    public Collection<T> list() {
        Collection<T> entities = new ArrayList<>();
        String sql = "SELECT * FROM "+table;
        try(PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();
            while(rs.next()) {
                entities.add(createEntity(rs));
            }
            return entities;
        }
        catch(SQLException ex) {
            throw new DBConnectionException(ex);
        }
    }
    
    /**
     * Crée ou met à jour une entité en base de donnée selon son statut.
     * ID à null : objet créé côté code, pas encore en base.
     * ID attribué : objet issue de la BDD, mise à jour.
     * @param entity L'entité à créer/updater en base
     */
    public void save(T entity) {
        if (entity.getId() == null) {
            create(entity);
        } else {
            update(entity);
        }
    }
}
