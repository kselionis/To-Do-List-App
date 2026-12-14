import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Creates JDBC connections to the MySQL database.
 *
 * Connection settings are read from environment variables so that no
 * credentials are stored in source control:
 *   DB_URL      (default: jdbc:mysql://localhost:3306/todo_list_app)
 *   DB_USER     (default: root)
 *   DB_PASSWORD (default: empty)
 */
public class DatabaseConnection {
    private static final String URL = env("DB_URL", "jdbc:mysql://localhost:3306/todo_list_app");
    private static final String USER = env("DB_USER", "root");
    private static final String PASSWORD = env("DB_PASSWORD", "");

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    private static String env(String name, String fallback) {
        String value = System.getenv(name);
        return (value == null || value.isBlank()) ? fallback : value;
    }
}
