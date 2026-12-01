package utez.edu.mx.sagp.dao.admin.asignacionmanual;

import utez.edu.mx.sagp.model.admin.asignacionmanual.AsignacionManualModel;
import utez.edu.mx.sagp.model.admin.asignacionmanual.PeritoDisponibleModel;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AsignacionManualDao {

    private final Connection conn;

    public AsignacionManualDao(Connection conn) {
        this.conn = conn;
    }

    public List<AsignacionManualModel> buscarSolicitudes(String termino, String estadoFiltro) throws SQLException {
        StringBuilder sql = new StringBuilder(
                "SELECT s.ID_SOLICITUD, s.ID_ESPECIALIDAD, s.FOLIO, s.JUZGADO_ORIGEN, " +
                        "       s.NUMERO_EXPEDIENTE, s.ESTADO, m.NOMBRE AS MUNICIPIO, e.NOMBRE AS ESPECIALIDAD, " +
                        "       a.ID_PERITO, p.NUMERO_CEDULA, u.CORREO " +
                        "FROM SOLICITUDES s " +
                        "JOIN MUNICIPIOS m ON s.ID_MUNICIPIO = m.ID_MUNICIPIO " +
                        "JOIN ESPECIALIDADES e ON s.ID_ESPECIALIDAD = e.ID_ESPECIALIDAD " +
                        "LEFT JOIN ASIGNACIONES a ON s.ID_SOLICITUD = a.ID_SOLICITUD AND a.ACTIVA = 1 " +
                        "LEFT JOIN PERITOS p ON a.ID_PERITO = p.ID_PERITO " +
                        "LEFT JOIN USUARIOS u ON p.ID_USUARIO = u.ID_USUARIO " +
                        "WHERE 1=1 "
        );

        List<Object> params = new ArrayList<>();

        if ("Pendiente".equalsIgnoreCase(estadoFiltro) || "POR_ASIGNAR".equalsIgnoreCase(estadoFiltro)) {
            sql.append("AND s.ESTADO IN ('Pendiente', 'Sin candidatos') ");
        } else if ("En actuación".equalsIgnoreCase(estadoFiltro) || "EN_PROCESO".equalsIgnoreCase(estadoFiltro)) {
            sql.append("AND s.ESTADO = 'En actuación' ");
        } else {
            sql.append("AND s.ESTADO IN ('Pendiente', 'Sin candidatos', 'En actuación') ");
        }

        if (termino != null && !termino.isBlank()) {
            sql.append("AND (LOWER(s.FOLIO) LIKE ? OR LOWER(s.NUMERO_EXPEDIENTE) LIKE ? " +
                    "OR LOWER(s.JUZGADO_ORIGEN) LIKE ? OR LOWER(m.NOMBRE) LIKE ?) ");
            String like = "%" + termino.trim().toLowerCase() + "%";
            params.add(like);
            params.add(like);
            params.add(like);
            params.add(like);
        }

        sql.append("ORDER BY s.FOLIO ASC");

        List<AsignacionManualModel> lista = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    AsignacionManualModel item = new AsignacionManualModel();
                    item.setIdSolicitud(rs.getInt("ID_SOLICITUD"));
                    item.setIdEspecialidad(rs.getInt("ID_ESPECIALIDAD"));
                    item.setFolio(rs.getString("FOLIO"));
                    item.setJuzgadoOrigen(rs.getString("JUZGADO_ORIGEN"));
                    item.setNumeroExpediente(rs.getString("NUMERO_EXPEDIENTE"));
                    item.setEstado(rs.getString("ESTADO"));
                    item.setMunicipio(rs.getString("MUNICIPIO"));
                    item.setEspecialidad(rs.getString("ESPECIALIDAD"));

                    int idPerito = rs.getInt("ID_PERITO");
                    if (!rs.wasNull()) {
                        item.setIdPeritoActual(idPerito);
                        item.setPeritoActualLabel(rs.getString("CORREO") + " · Céd. " + rs.getString("NUMERO_CEDULA"));
                    }
                    lista.add(item);
                }
            }
        }
        return lista;
    }

    public AsignacionManualModel obtenerSolicitudPorId(int idSolicitud) throws SQLException {
        String sql = "SELECT s.ID_SOLICITUD, s.ID_ESPECIALIDAD, s.FOLIO, s.JUZGADO_ORIGEN, " +
                "       s.NUMERO_EXPEDIENTE, s.ESTADO, m.NOMBRE AS MUNICIPIO, e.NOMBRE AS ESPECIALIDAD, " +
                "       a.ID_PERITO " +
                "FROM SOLICITUDES s " +
                "JOIN MUNICIPIOS m ON s.ID_MUNICIPIO = m.ID_MUNICIPIO " +
                "JOIN ESPECIALIDADES e ON s.ID_ESPECIALIDAD = e.ID_ESPECIALIDAD " +
                "LEFT JOIN ASIGNACIONES a ON s.ID_SOLICITUD = a.ID_SOLICITUD AND a.ACTIVA = 1 " +
                "WHERE s.ID_SOLICITUD = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idSolicitud);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    AsignacionManualModel item = new AsignacionManualModel();
                    item.setIdSolicitud(rs.getInt("ID_SOLICITUD"));
                    item.setIdEspecialidad(rs.getInt("ID_ESPECIALIDAD"));
                    item.setFolio(rs.getString("FOLIO"));
                    item.setJuzgadoOrigen(rs.getString("JUZGADO_ORIGEN"));
                    item.setNumeroExpediente(rs.getString("NUMERO_EXPEDIENTE"));
                    item.setEstado(rs.getString("ESTADO"));
                    item.setMunicipio(rs.getString("MUNICIPIO"));
                    item.setEspecialidad(rs.getString("ESPECIALIDAD"));
                    int idPerito = rs.getInt("ID_PERITO");
                    if (!rs.wasNull()) {
                        item.setIdPeritoActual(idPerito);
                    }
                    return item;
                }
            }
        }
        return null;
    }

    public List<PeritoDisponibleModel> listarPeritosDisponibles() throws SQLException {
        String sql = "SELECT p.ID_PERITO, p.ID_ESPECIALIDAD, p.NUMERO_CEDULA, p.DISPONIBLE, p.CARGA_ACTIVA, u.CORREO " +
                "FROM PERITOS p " +
                "JOIN USUARIOS u ON p.ID_USUARIO = u.ID_USUARIO " +
                "WHERE p.DISPONIBLE = 1 AND u.ACTIVO = 1 " +
                "ORDER BY p.ID_PERITO ASC";

        List<PeritoDisponibleModel> peritos = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                PeritoDisponibleModel p = new PeritoDisponibleModel();
                p.setIdPerito(rs.getInt("ID_PERITO"));
                p.setIdEspecialidad(rs.getInt("ID_ESPECIALIDAD"));
                p.setNumeroCedula(rs.getString("NUMERO_CEDULA"));
                p.setDisponible(rs.getInt("DISPONIBLE"));
                p.setCargaActiva(rs.getInt("CARGA_ACTIVA"));
                p.setCorreo(rs.getString("CORREO"));
                peritos.add(p);
            }
        }
        return peritos;
    }

    public PeritoDisponibleModel obtenerPeritoPorId(int idPerito) throws SQLException {
        String sql = "SELECT p.ID_PERITO, p.ID_ESPECIALIDAD, p.NUMERO_CEDULA, p.DISPONIBLE, p.CARGA_ACTIVA, u.CORREO " +
                "FROM PERITOS p " +
                "JOIN USUARIOS u ON p.ID_USUARIO = u.ID_USUARIO " +
                "WHERE p.ID_PERITO = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idPerito);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    PeritoDisponibleModel p = new PeritoDisponibleModel();
                    p.setIdPerito(rs.getInt("ID_PERITO"));
                    p.setIdEspecialidad(rs.getInt("ID_ESPECIALIDAD"));
                    p.setNumeroCedula(rs.getString("NUMERO_CEDULA"));
                    p.setDisponible(rs.getInt("DISPONIBLE"));
                    p.setCargaActiva(rs.getInt("CARGA_ACTIVA"));
                    p.setCorreo(rs.getString("CORREO"));
                    return p;
                }
            }
        }
        return null;
    }

    public Integer obtenerIdAdminPorUsuario(int idUsuario) throws SQLException {
        String sql = "SELECT ID_ADMIN FROM ADMINISTRADORES WHERE ID_USUARIO = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idUsuario);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("ID_ADMIN");
                }
            }
        }
        return null;
    }

    public void guardarAsignacionManual(
            int idSolicitud,
            int idPeritoNuevo,
            Integer idPeritoAnterior,
            int idAdminAsigno,
            String tipoAsignacion,
            String motivoReasignacion
    ) throws SQLException {
        boolean autoCommitInicial = conn.getAutoCommit();
        conn.setAutoCommit(false);
        try {
            if (idPeritoAnterior != null) {
                try (PreparedStatement ps = conn.prepareStatement(
                        "UPDATE ASIGNACIONES SET ACTIVA = 0 WHERE ID_SOLICITUD = ? AND ACTIVA = 1")) {
                    ps.setInt(1, idSolicitud);
                    ps.executeUpdate();
                }

                try (PreparedStatement ps = conn.prepareStatement(
                        "UPDATE PERITOS SET CARGA_ACTIVA = CASE WHEN CARGA_ACTIVA > 0 THEN CARGA_ACTIVA - 1 ELSE 0 END WHERE ID_PERITO = ?")) {
                    ps.setInt(1, idPeritoAnterior);
                    ps.executeUpdate();
                }
            }

            String insertSql = "INSERT INTO ASIGNACIONES " +
                    "(ID_SOLICITUD, ID_PERITO, ID_ADMIN_ASIGNO, TIPO_ASIGNACION, MOTIVO_REASIGNACION, FECHA_ASIGNACION, ACTIVA) " +
                    "VALUES (?, ?, ?, ?, ?, CURRENT_TIMESTAMP, 1)";
            try (PreparedStatement ps = conn.prepareStatement(insertSql)) {
                ps.setInt(1, idSolicitud);
                ps.setInt(2, idPeritoNuevo);
                ps.setInt(3, idAdminAsigno);
                ps.setString(4, tipoAsignacion);
                ps.setString(5, motivoReasignacion);
                ps.executeUpdate();
            }

            try (PreparedStatement ps = conn.prepareStatement(
                    "UPDATE PERITOS SET CARGA_ACTIVA = CARGA_ACTIVA + 1 WHERE ID_PERITO = ?")) {
                ps.setInt(1, idPeritoNuevo);
                ps.executeUpdate();
            }

            try (PreparedStatement ps = conn.prepareStatement(
                    "UPDATE SOLICITUDES SET ESTADO = 'En actuación' WHERE ID_SOLICITUD = ? AND ESTADO IN ('Pendiente', 'Sin candidatos')")) {
                ps.setInt(1, idSolicitud);
                ps.executeUpdate();
            }

            conn.commit();
        } catch (SQLException e) {
            conn.rollback();
            throw e;
        } finally {
            conn.setAutoCommit(autoCommitInicial);
        }
    }
}