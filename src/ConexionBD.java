import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    private static final String DEFAULT_URL =
            "jdbc:mysql://localhost:3306/fabrica_galletas?useSSL=false&serverTimezone=UTC";
    private static final String DEFAULT_USER = "root";
    private static final String DEFAULT_PASS = "123456";

    public static Connection obtenerConexion() throws SQLException {
        String url = envOrDefault("DB_URL", DEFAULT_URL);
        String user = envOrDefault("DB_USER", DEFAULT_USER);
        String pass = envOrDefault("DB_PASS", DEFAULT_PASS);
        return DriverManager.getConnection(url, user, pass);
    }

    private static String envOrDefault(String key, String fallback) {
        String value = System.getenv(key);
        return (value == null || value.isBlank()) ? fallback : value;
    }

    public static void main(String[] args) {
    try (Connection conn = obtenerConexion()) {
        String catalog = conn.getCatalog();
        System.out.println("Conexión exitosa a " + catalog + ".");
    } catch (SQLException e) {
        System.out.println("Error de conexión: " + e.getMessage());
    }
}
}
