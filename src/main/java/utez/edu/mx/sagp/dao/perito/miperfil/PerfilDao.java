package utez.edu.mx.sagp.dao.perito.miperfil;

import utez.edu.mx.sagp.model.perito.PerfilPerito;
import utez.edu.mx.sagp.utils.ConexionDB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Acceso a datos del perfil del perito (Oracle).
 * Tablas: PERITOS, USUARIOS, ESPECIALIDADES, MATERIAS, MUNICIPIOS.
 */
public class PerfilDao {

    public PerfilPerito findById(int idPerito) {
        String sql =
                "SELECT p.ID_PERITO, p.ID_USUARIO, p.NUMERO_CEDULA, p.DISPONIBLE, p.CARGA_ACTIVA, " +
                        "       p.NOMBRE, p.APELLIDOS, p.TELEFONO, u.CORREO, u.CONTRASENA_HASH, " +
                        "       ma.NOMBRE AS MATERIA, e.NOMBRE AS ESPECIALIDAD, mu.NOMBRE AS MUNICIPIO " +
                        "FROM PERITOS p " +
                        "JOIN USUARIOS u            ON u.ID_USUARIO = p.ID_USUARIO " +
                        "LEFT JOIN ESPECIALIDADES e ON e.ID_ESPECIALIDAD = p.ID_ESPECIALIDAD " +
                        "LEFT JOIN MATERIAS ma      ON ma.ID_MATERIA = e.ID_MATERIA " +
                        "LEFT JOIN MUNICIPIOS mu    ON mu.ID_MUNICIPIO = p.ID_MUNICIPIO " +
                        "WHERE p.ID_PERITO = ?";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idPerito);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;
                // En la BD los apellidos vienen en un solo campo (APELLIDOS):
                // se guardan en apellidoPaterno y apellidoMaterno queda vacío.
                return new PerfilPerito(
                        rs.getInt("ID_PERITO"),
                        rs.getInt("ID_USUARIO"),
                        texto(rs.getString("NUMERO_CEDULA")),
                        rs.getInt("DISPONIBLE") == 1,
                        rs.getInt("CARGA_ACTIVA"),
                        texto(rs.getString("NOMBRE")),
                        texto(rs.getString("APELLIDOS")),
                        "",
                        texto(rs.getString("CORREO")),
                        texto(rs.getString("TELEFONO")),
                        rs.getString("CONTRASENA_HASH"),
                        texto(rs.getString("MATERIA")),
                        texto(rs.getString("ESPECIALIDAD")),
                        texto(rs.getString("MUNICIPIO"))
                );
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al consultar el perfil del perito: " + e.getMessage(), e);
        }
    }

    public boolean existeCorreoEnOtroUsuario(String correo, int idUsuario) {
        String sql = "SELECT COUNT(*) FROM USUARIOS WHERE LOWER(CORREO) = LOWER(?) AND ID_USUARIO <> ?";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, correo);
            ps.setInt(2, idUsuario);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al validar el correo: " + e.getMessage(), e);
        }
    }

    /** Actualiza el correo (USUARIOS) y el teléfono (PERITOS) en una sola transacción. */
    public boolean updateContacto(int idUsuario, String correo, String telefono) {
        String sqlUsuario = "UPDATE USUARIOS SET CORREO = ?, TELEFONO_CONTACTO = ? WHERE ID_USUARIO = ?";
        String sqlPerito = "UPDATE PERITOS SET TELEFONO = ? WHERE ID_USUARIO = ?";
        try (Connection conn = ConexionDB.getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement psU = conn.prepareStatement(sqlUsuario);
                 PreparedStatement psP = conn.prepareStatement(sqlPerito)) {
                psU.setString(1, correo);
                psU.setString(2, telefono);
                psU.setInt(3, idUsuario);
                int filasUsuario = psU.executeUpdate();

                psP.setString(1, telefono);
                psP.setInt(2, idUsuario);
                psP.executeUpdate();

                conn.commit();
                return filasUsuario > 0;
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar los datos de contacto: " + e.getMessage(), e);
        }
    }

    public boolean updateContrasena(int idUsuario, String nuevaContrasena) {
        String sql = "UPDATE USUARIOS SET CONTRASENA_HASH = ? WHERE ID_USUARIO = ?";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nuevaContrasena);
            ps.setInt(2, idUsuario);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar la contraseña: " + e.getMessage(), e);
        }
    }

    /** Resta 1 a la carga solo si es mayor que 0 (la BD no permite carga negativa). */
    public boolean decrementarCargaActiva(int idPerito) {
        String sql = "UPDATE PERITOS SET CARGA_ACTIVA = CARGA_ACTIVA - 1 WHERE ID_PERITO = ? AND CARGA_ACTIVA > 0";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idPerito);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar la carga del perito: " + e.getMessage(), e);
        }
    }

    private static String texto(String s) {
        return s == null ? "" : s;
    }
}

