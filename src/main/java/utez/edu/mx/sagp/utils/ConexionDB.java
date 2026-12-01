package utez.edu.mx.sagp.utils;

import java.io.InputStream;
import java.net.URL;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Properties;

public class ConexionDB {

    private static final Properties props = new Properties();
    private static final String jdbcUrl;

    static {
        try (InputStream input = ConexionDB.class.getClassLoader().getResourceAsStream("db.properties")) {
            if (input == null) {
                throw new RuntimeException("No se encontró el archivo db.properties en resources.");
            }
            props.load(input);
            Class.forName(props.getProperty("db.driver"));

            // Ajusta "db.wallet" si en tu db.properties la propiedad tiene otro nombre (ej. db.walletDir)
            String walletDir = props.getProperty("db.wallet", "Wallet_integradoranat");

            URL walletUrl = ConexionDB.class.getClassLoader().getResource(walletDir);
            if (walletUrl == null) {
                throw new RuntimeException("No se encontró la carpeta '" + walletDir + "' dentro de resources.");
            }

            String walletPath = Paths.get(walletUrl.toURI()).toString().replace("\\", "/");
            String service = props.getProperty("db.service");
            jdbcUrl = "jdbc:oracle:thin:@" + service + "?TNS_ADMIN=" + walletPath;

        } catch (Exception e) {
            throw new RuntimeException("Error al inicializar la conexión a Oracle: " + e.getMessage(), e);
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                jdbcUrl,
                props.getProperty("db.user"),
                props.getProperty("db.password")
        );
    }

    public static void main(String[] args) {
        String sql = "SELECT COUNT(*) AS TOTAL FROM ESPECIALIDADES";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                System.out.println("CONEXION EXITOSA A ORACLE.");
                System.out.println("Especialidades encontradas: " + rs.getInt("TOTAL"));
            }
        } catch (Exception e) {
            System.err.println("FALLO LA CONEXION:");
            e.printStackTrace();
        }
    }
}