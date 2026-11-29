package bdd;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Connexion à la base de données. Les paramètres sont lus dans le fichier
 * db.properties (voir db.properties.example), qui n'est pas versionné.
 *
 * @author Guillaume Vergnaud
 */
public final class DBConnection {
    private static Connection connection;
    
    private DBConnection() {}

    public static Connection getConnection() throws DBConnectionException {
        if(connection != null) {
            return connection;
        }
        else {
            try (InputStream in = DBConnection.class.getClassLoader().getResourceAsStream("db.properties")) {
                if(in == null) {
                    throw new IOException("Fichier db.properties introuvable : copier db.properties.example en db.properties");
                }
                Properties props = new Properties();
                props.load(in);
                Class.forName("org.mariadb.jdbc.Driver");
                String url = props.getProperty("url") + props.getProperty("dbname");
                connection = DriverManager.getConnection(url, props.getProperty("user"), props.getProperty("password"));
                System.out.println("Connexion établie.");
                return connection;
            }
            catch(ClassNotFoundException | SQLException | IOException ex) {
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
