package nur.prog3.basedatos.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConfig {

    private static volatile DatabaseConfig instance;

    private final String URL =
            System.getenv().getOrDefault(
                    "DB_URL",
                    "jdbc:postgresql://localhost:5432/biblioteca"
            );

    private final String USER =
            System.getenv().getOrDefault("DB_USER", "postgres");

    private final String PASSWORD =
            System.getenv().getOrDefault("DB_PASSWORD", "");

    private DatabaseConfig() {
    }

    public static DatabaseConfig getInstance() {

        if (instance == null) {

            synchronized (DatabaseConfig.class) {

                if (instance == null) {
                    instance = new DatabaseConfig();
                }
            }
        }

        return instance;
    }

    public Connection getConnection() throws SQLException {

        return DriverManager.getConnection(
                URL,
                USER,
                PASSWORD
        );
    }
}