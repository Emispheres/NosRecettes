package bdd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Guillaume Vergnaud
 */
public final class DBConnection {
    private static Connection connection;
    private static final String url = "jdbc:mariadb://localhost:3306/ma_base",
    user="votre_identifiant",
    password="votre_mot_de_passe";
    
    private DBConnection() {}

    public static Connection getConnection() throws DBConnectionException {
        if(connection != null) {
            return connection;
        }
        else {
            try {
                Class.forName("org.mariadb.jdbc.Driver");
                connection = DriverManager.getConnection(url, user, password);
                System.out.println("Connexion établie.");
                return connection;
            }
            catch(ClassNotFoundException | SQLException ex) {
                throw new DBConnectionException(ex);
            }
        }
    }
    
    public static void closeConnection() throws DBConnectionException {
        if(connection != null) {
            try {
                connection.close();
                connection = null;
                System.out.println("Connection fermée.");
            }
            catch(SQLException ex) {
                throw new DBConnectionException(ex);
            }
        }
    }
}
