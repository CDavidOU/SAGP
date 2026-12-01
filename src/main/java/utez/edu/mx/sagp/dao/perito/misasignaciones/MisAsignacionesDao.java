package utez.edu.mx.sagp.dao.perito.misasignaciones;

import utez.edu.mx.sagp.model.perito.AsignacionPerito;
import utez.edu.mx.sagp.utils.ConexionDB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Acceso a datos de las asignaciones del perito (Oracle).
 * Tablas: ASIGNACIONES, SOLICITUDES, ESPECIALIDADES, MATERIAS, MUNICIPIOS.
 */
public class MisAsignacionesDao {

    private static final String SELECT_BASE =
            "SELECT a.ID_ASIGNACION, a.ID_PERITO, a.FECHA_ASIGNACION, a.ACTIVA, " +
                    "       s.ID_SOLICITUD, s.FOLIO, s.NUMERO_EXPEDIENTE, s.JUZGADO_ORIGEN, s.DESCRIPCION_CASO, " +
                    "       s.FECHA_LIMITE, s.ESTADO, " +
                    "       ma.NOMBRE AS MATERIA, e.NOMBRE AS ESPECIALIDAD, mu.NOMBRE AS MUNICIPIO " +
                    "FROM ASIGNACIONES a " +
                    "JOIN SOLICITUDES s          ON s.ID_SOLICITUD = a.ID_SOLICITUD " +
                    "LEFT JOIN ESPECIALIDADES e  ON e.ID_ESPECIALIDAD = s.ID_ESPECIALIDAD " +
                    "LEFT JOIN MATERIAS ma       ON ma.ID_MATERIA = e.ID_MATERIA " +
                    "LEFT JOIN MUNICIPIOS mu     ON mu.ID_MUNICIPIO = s.ID_MUNICIPIO " +
                    "WHERE a.ID_PERITO = ? AND a.ACTIVA = 1 ";

    public List<AsignacionPerito> findByPerito(int idPerito) {
        String sql = SELECT_BASE + "ORDER BY a.FECHA_ASIGNACION DESC";
        List<AsignacionPerito> resultado = new ArrayList<>();
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idPerito);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    resultado.add(mapear(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al consultar las asignaciones del perito: " + e.getMessage(), e);
        }
        return resultado;
    }

    public AsignacionPerito findByPeritoYSolicitud(int idPerito, int idSolicitud) {
        String sql = SELECT_BASE + "AND s.ID_SOLICITUD = ?";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idPerito);
            ps.setInt(2, idSolicitud);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al consultar el caso: " + e.getMessage(), e);
        }
    }

    public boolean updateEstadoSolicitud(int idSolicitud, String estado) {
        String sql = "UPDATE SOLICITUDES SET ESTADO = ? WHERE ID_SOLICITUD = ?";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, estado);
            ps.setInt(2, idSolicitud);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar el estado de la solicitud: " + e.getMessage(), e);
        }
    }

    private AsignacionPerito mapear(ResultSet rs) throws SQLException {
        return new AsignacionPerito(
                rs.getInt("ID_ASIGNACION"),
                rs.getInt("ID_PERITO"),
                fecha(rs.getTimestamp("FECHA_ASIGNACION")),
                rs.getInt("ACTIVA") == 1,
                rs.getInt("ID_SOLICITUD"),
                rs.getString("FOLIO"),
                rs.getString("NUMERO_EXPEDIENTE"),
                rs.getString("JUZGADO_ORIGEN"),
                rs.getString("DESCRIPCION_CASO"),
                fecha(rs.getTimestamp("FECHA_LIMITE")),
                rs.getString("ESTADO"),
                texto(rs.getString("MATERIA")),
                texto(rs.getString("ESPECIALIDAD")),
                texto(rs.getString("MUNICIPIO"))
        );
    }

    private static LocalDateTime fecha(Timestamp t) {
        return t == null ? null : t.toLocalDateTime();
    }

    private static String texto(String s) {
        return s == null ? "" : s;
    }
}