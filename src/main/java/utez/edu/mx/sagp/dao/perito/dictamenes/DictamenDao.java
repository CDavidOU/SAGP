package utez.edu.mx.sagp.dao.perito.dictamenes;

import utez.edu.mx.sagp.model.Dictamen;
import utez.edu.mx.sagp.utils.ConexionDB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.Types;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Acceso a datos de la tabla DICTAMENES (Oracle).
 */
public class DictamenDao {

    private static final String COLUMNAS =
            "SELECT ID_DICTAMEN, ID_SOLICITUD, ID_PERITO, RUTA_ARCHIVO_PDF, OBSERVACIONES_PERITO, " +
                    "       ESTADO_REVISION, COMENTARIOS_ADMIN, FECHA_ENTREGA, FECHA_VALIDACION, TAMANO_ARCHIVO " +
                    "FROM DICTAMENES ";

    public Dictamen findById(int idDictamen) {
        String sql = COLUMNAS + "WHERE ID_DICTAMEN = ?";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idDictamen);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al consultar el dictamen: " + e.getMessage(), e);
        }
    }

    public Dictamen findBySolicitudYPerito(int idSolicitud, int idPerito) {
        String sql = COLUMNAS + "WHERE ID_SOLICITUD = ? AND ID_PERITO = ? ORDER BY FECHA_ENTREGA DESC";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idSolicitud);
            ps.setInt(2, idPerito);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al consultar el dictamen del caso: " + e.getMessage(), e);
        }
    }

    public List<Dictamen> findByPerito(int idPerito) {
        String sql = COLUMNAS + "WHERE ID_PERITO = ? ORDER BY FECHA_ENTREGA DESC";
        List<Dictamen> resultado = new ArrayList<>();
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idPerito);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    resultado.add(mapear(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al consultar los dictámenes: " + e.getMessage(), e);
        }
        return resultado;
    }

    public int countByPerito(int idPerito) {
        String sql = "SELECT COUNT(*) FROM DICTAMENES WHERE ID_PERITO = ?";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idPerito);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al contar los dictámenes: " + e.getMessage(), e);
        }
    }

    /** Inserta el dictamen y devuelve el ID que generó Oracle. */
    public int save(Dictamen dictamen) {
        String sql = "INSERT INTO DICTAMENES (ID_SOLICITUD, ID_PERITO, RUTA_ARCHIVO_PDF, NOMBRE_ARCHIVO, " +
                "TAMANO_ARCHIVO, OBSERVACIONES_PERITO, ESTADO_REVISION, FECHA_ENTREGA) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, new String[]{"ID_DICTAMEN"})) {
            ps.setInt(1, dictamen.getIdSolicitud());
            ps.setInt(2, dictamen.getIdPerito());
            ps.setString(3, dictamen.getRutaArchivoPdf());
            ps.setString(4, dictamen.getNombreArchivo());
            ps.setLong(5, dictamen.getTamanoArchivo());
            if (dictamen.getObservacionesPerito() == null) {
                ps.setNull(6, Types.CLOB);
            } else {
                ps.setString(6, dictamen.getObservacionesPerito());
            }
            ps.setString(7, dictamen.getEstadoRevision());
            ps.setTimestamp(8, Timestamp.valueOf(dictamen.getFechaEntrega()));
            ps.executeUpdate();

            try (ResultSet llaves = ps.getGeneratedKeys()) {
                if (llaves.next()) {
                    dictamen.setIdDictamen(llaves.getInt(1));
                }
            }
            return dictamen.getIdDictamen();
        } catch (SQLException e) {
            throw new RuntimeException("Error al guardar el dictamen: " + e.getMessage(), e);
        }
    }

    private Dictamen mapear(ResultSet rs) throws SQLException {
        Dictamen d = new Dictamen(
                rs.getInt("ID_DICTAMEN"),
                rs.getInt("ID_SOLICITUD"),
                rs.getInt("ID_PERITO"),
                rs.getString("RUTA_ARCHIVO_PDF"),
                rs.getString("OBSERVACIONES_PERITO"),
                rs.getString("ESTADO_REVISION"),
                rs.getString("COMENTARIOS_ADMIN"),
                fecha(rs.getTimestamp("FECHA_ENTREGA")),
                fecha(rs.getTimestamp("FECHA_VALIDACION"))
        );
        d.setTamanoArchivo(rs.getLong("TAMANO_ARCHIVO"));
        return d;
    }

    private static LocalDateTime fecha(Timestamp t) {
        return t == null ? null : t.toLocalDateTime();
    }
}