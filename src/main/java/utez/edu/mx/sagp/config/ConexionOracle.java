package utez.edu.mx.sagp.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionOracle {

    private static final String URL =
            System.getenv("SAGP_DB_URL");

    private static final String USER =
            System.getenv("SAGP_DB_USER");

    private static final String PASSWORD =
            System.getenv("SAGP_DB_PASSWORD");

    public static Connection getConnection() throws SQLException {

        try {
            Class.forName("oracle.jdbc.OracleDriver");
        } catch (ClassNotFoundException e) {
            throw new SQLException(
                    "No se encontro el driver de Oracle", e
            );
        }

        if (URL == null || USER == null || PASSWORD == null) {
            throw new SQLException(
                    "Faltan las credenciales de Oracle."
            );
        }

        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
