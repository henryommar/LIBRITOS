
package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Conexion {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(Conexion.class);

    // MySQL
    private static final String URL =
            "jdbc:mysql://localhost:3306/libritos?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String USUARIO = "root";
    private static final String CLAVE = "SQLazo";

    public static Connection getConexion() throws SQLException {
        try {
            Connection conexion =
                    DriverManager.getConnection(URL, USUARIO, CLAVE);

            LOGGER.info("Conexión a la base de datos establecida correctamente.");
            return conexion;

        } catch (SQLException e) {
            LOGGER.error("Error al conectar con la base de datos MySQL.", e);
            throw e;
        }
    }
}
