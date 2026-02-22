package Pool;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import java.sql.Connection;
import java.sql.SQLException;

public class PoolConexiones {

    private static HikariDataSource dataSource;

    static {
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl("jdbc:mysql://localhost:3306/tienda_examen");
        config.setUsername("root");
        config.setPassword("alumno");
        config.setMaximumPoolSize(10);        // máximo 10 conexiones simultáneas
        config.setMinimumIdle(2);             // mínimo 2 conexiones en espera
        config.setConnectionTimeout(30000);   // espera máx 30 segundos
        config.setIdleTimeout(600000);        // cierra conexiones inactivas a los 10 min

        dataSource = new HikariDataSource(config);
    }

    public static Connection getConexion() {
        try {
            return dataSource.getConnection();
        } catch (SQLException e) {
            System.out.println("Error al obtener conexión: " + e.getMessage());
            return null;
        }
    }
}