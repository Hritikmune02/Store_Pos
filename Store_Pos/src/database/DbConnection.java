package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Centralized Oracle database connection for the Store POS application.
 *
 * <p>Configure the connection through environment variables instead of
 * committing credentials to source control.</p>
 */
public class DbConnection {
    private Connection con;
    private static DbConnection dbc;

    private DbConnection() {
        try {
            String url = getEnv("STOREPOS_DB_URL",
                    "jdbc:oracle:thin:@localhost:1521:orcl");
            String user = getEnv("STOREPOS_DB_USER", "");
            String password = getEnv("STOREPOS_DB_PASSWORD", "");

            DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
            con = DriverManager.getConnection(url, user, password);
        } catch (SQLException ex) {
            Logger.getLogger(DbConnection.class.getName()).log(Level.SEVERE,
                    "Unable to connect to the Oracle database.", ex);
        }
    }

    private static String getEnv(String name, String fallback) {
        String value = System.getenv(name);
        return value == null ? fallback : value;
    }

    public static DbConnection getDatabaseConnection() {
        if (dbc == null) {
            dbc = new DbConnection();
        }
        return dbc;
    }

    public Connection getConnection() {
        return con;
    }

    public static void main(String[] args) {
        new DbConnection();
    }
}
