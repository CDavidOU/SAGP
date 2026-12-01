package utez.edu.mx.sagp.dao.admin;

import utez.edu.mx.sagp.model.admin.Solicitud;
import utez.edu.mx.sagp.model.perito.Perito;
import utez.edu.mx.sagp.utils.ConexionDB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SolicitudDAO {

    private static final String BASE_SELECT_SOLICITUD =
            "SELECT s.ID_SOLICITUD, s.FOLIO, s.JUZGADO_ORIGEN, s.NUMERO_EXPEDIENTE, " +
                    "       m.NOMBRE AS MUNICIPIO_NOMBRE, " +
                    "       (mat.NOMBRE || ' / ' || esp.NOMBRE) AS MATERIA_ESPECIALIDAD, " +
                    "       DBMS_LOB.SUBSTR(s.DESCRIPCION_CASO, 4000, 1) AS DESCRIPCION_CASO, " +
                    "       TO_CHAR(s.FECHA_REGISTRO, 'DD Mon YYYY · HH24:MI \"h\"', 'NLS_DATE_LANGUAGE=SPANISH') AS FECHA_FORMATEADA, " +
                    "       s.ESTADO, " +
                    "       NVL(p.ID_PERITO, 0) AS ID_PERITO_ASIGNADO, " +
                    "       CASE WHEN p.ID_PERITO IS NOT NULL THEN (p.NOMBRE || ' ' || p.APELLIDOS) ELSE NULL END AS NOMBRE_PERITO, " +
                    "       d.NOMBRE_ARCHIVO, " +
                    "       CASE WHEN d.FECHA_ENTREGA IS NOT NULL " +
                    "            THEN TO_CHAR(d.FECHA_ENTREGA, 'DD Mon YYYY · HH24:MI:SS \"h\"', 'NLS_DATE_LANGUAGE=SPANISH') " +
                    "            ELSE 'Pendiente de entrega' END AS FECHA_ENTREGA_FMT " +
                    "FROM SOLICITUDES s " +
                    "LEFT JOIN MUNICIPIOS m ON s.ID_MUNICIPIO = m.ID_MUNICIPIO " +
                    "LEFT JOIN ESPECIALIDADES esp ON s.ID_ESPECIALIDAD = esp.ID_ESPECIALIDAD " +
                    "LEFT JOIN MATERIAS mat ON esp.ID_MATERIA = mat.ID_MATERIA " +
                    "LEFT JOIN ASIGNACIONES a ON s.ID_SOLICITUD = a.ID_SOLICITUD AND a.ACTIVA = 1 " +
                    "LEFT JOIN PERITOS p ON a.ID_PERITO = p.ID_PERITO " +
                    "LEFT JOIN DICTAMENES d ON s.ID_SOLICITUD = d.ID_SOLICITUD ";

    private Solicitud mapearSolicitud(ResultSet rs) throws SQLException {
        return new Solicitud(
                rs.getInt("ID_SOLICITUD"),
                rs.getString("FOLIO"),
                rs.getString("JUZGADO_ORIGEN"),
                rs.getString("NUMERO_EXPEDIENTE"),
                rs.getString("MUNICIPIO_NOMBRE"),
                rs.getString("MATERIA_ESPECIALIDAD"),
                rs.getString("DESCRIPCION_CASO"),
                rs.getString("FECHA_FORMATEADA"),
                rs.getString("ESTADO"),
                rs.getInt("ID_PERITO_ASIGNADO"),
                rs.getString("NOMBRE_PERITO"),
                rs.getString("NOMBRE_ARCHIVO"),
                rs.getString("FECHA_ENTREGA_FMT")
        );
    }

    public List<Solicitud> listarPorEstado(String estado) {
        List<Solicitud> lista = new ArrayList<>();
        String sql = BASE_SELECT_SOLICITUD +
                "WHERE UPPER(s.ESTADO) = UPPER(?) " +
                "ORDER BY s.FECHA_REGISTRO DESC";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, estado);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearSolicitud(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public int contarPorEstado(String estado) {
        String sql = "SELECT COUNT(*) FROM SOLICITUDES WHERE UPPER(ESTADO) = UPPER(?)";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, estado);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public Solicitud buscarPorFolio(String folio) {
        String sql = BASE_SELECT_SOLICITUD + "WHERE UPPER(s.FOLIO) = UPPER(?)";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, folio);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearSolicitud(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Perito> listarPeritosActivos() {
        List<Perito> peritos = new ArrayList<>();
        String sql = "SELECT p.ID_PERITO, (p.NOMBRE || ' ' || p.APELLIDOS) AS NOMBRE_COMPLETO, " +
                "       p.NUMERO_CEDULA, (mat.NOMBRE || ' / ' || esp.NOMBRE) AS ESPECIALIDAD_NOMBRE, " +
                "       NVL(m.NOMBRE, 'Sin municipio') AS MUNICIPIO_NOMBRE, " +
                "       p.DISPONIBLE, NVL(p.CARGA_ACTIVA, 0) AS CARGA_ACTIVA " +
                "FROM PERITOS p " +
                "LEFT JOIN ESPECIALIDADES esp ON p.ID_ESPECIALIDAD = esp.ID_ESPECIALIDAD " +
                "LEFT JOIN MATERIAS mat ON esp.ID_MATERIA = mat.ID_MATERIA " +
                "LEFT JOIN MUNICIPIOS m ON p.ID_MUNICIPIO = m.ID_MUNICIPIO " +
                "WHERE p.DISPONIBLE = 1 AND p.FECHA_BAJA IS NULL " +
                "ORDER BY NVL(p.CARGA_ACTIVA, 0) ASC, p.NOMBRE ASC, p.APELLIDOS ASC";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                peritos.add(new Perito(
                        rs.getInt("ID_PERITO"),
                        rs.getString("NOMBRE_COMPLETO"),
                        rs.getString("NUMERO_CEDULA"),
                        rs.getString("ESPECIALIDAD_NOMBRE"),
                        rs.getString("MUNICIPIO_NOMBRE"),
                        rs.getInt("DISPONIBLE") == 1,
                        rs.getInt("CARGA_ACTIVA")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return peritos;
    }

    // Asignación automática (menor CARGA_ACTIVA y orden alfabético A-Z)
    public boolean asignarAutomaticamente(String folio) {
        String sqlSol = "SELECT ID_SOLICITUD, ID_ESPECIALIDAD FROM SOLICITUDES " +
                "WHERE UPPER(FOLIO) = UPPER(?) AND UPPER(ESTADO) = 'PENDIENTE'";

        String sqlPeritoExacto = "SELECT ID_PERITO FROM PERITOS " +
                "WHERE DISPONIBLE = 1 AND FECHA_BAJA IS NULL AND ID_ESPECIALIDAD = ? " +
                "ORDER BY NVL(CARGA_ACTIVA, 0) ASC, NOMBRE ASC, APELLIDOS ASC " +
                "FETCH FIRST 1 ROWS ONLY";

        String sqlPeritoFallback = "SELECT ID_PERITO FROM PERITOS " +
                "WHERE DISPONIBLE = 1 AND FECHA_BAJA IS NULL " +
                "ORDER BY NVL(CARGA_ACTIVA, 0) ASC, NOMBRE ASC, APELLIDOS ASC " +
                "FETCH FIRST 1 ROWS ONLY";

        String sqlInsertAsig = "INSERT INTO ASIGNACIONES (ID_SOLICITUD, ID_PERITO, TIPO_ASIGNACION, FECHA_ASIGNACION, ACTIVA) " +
                "VALUES (?, ?, 'AUTOMATICA', SYSTIMESTAMP, 1)";

        String sqlUpdSol = "UPDATE SOLICITUDES SET ESTADO = 'En proceso' WHERE ID_SOLICITUD = ?";
        String sqlUpdPerito = "UPDATE PERITOS SET CARGA_ACTIVA = NVL(CARGA_ACTIVA, 0) + 1 WHERE ID_PERITO = ?";

        try (Connection conn = ConexionDB.getConnection()) {
            conn.setAutoCommit(false);
            try {
                int idSolicitud;
                int idEspecialidad;

                try (PreparedStatement ps = conn.prepareStatement(sqlSol)) {
                    ps.setString(1, folio);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            conn.rollback();
                            return false;
                        }
                        idSolicitud = rs.getInt("ID_SOLICITUD");
                        idEspecialidad = rs.getInt("ID_ESPECIALIDAD");
                    }
                }

                Integer idPerito = null;
                try (PreparedStatement ps = conn.prepareStatement(sqlPeritoExacto)) {
                    ps.setInt(1, idEspecialidad);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (rs.next()) idPerito = rs.getInt("ID_PERITO");
                    }
                }

                if (idPerito == null) {
                    try (PreparedStatement ps = conn.prepareStatement(sqlPeritoFallback);
                         ResultSet rs = ps.executeQuery()) {
                        if (rs.next()) idPerito = rs.getInt("ID_PERITO");
                    }
                }

                if (idPerito == null) {
                    conn.rollback();
                    return false;
                }

                try (PreparedStatement ps1 = conn.prepareStatement(sqlInsertAsig);
                     PreparedStatement ps2 = conn.prepareStatement(sqlUpdSol);
                     PreparedStatement ps3 = conn.prepareStatement(sqlUpdPerito)) {

                    ps1.setInt(1, idSolicitud);
                    ps1.setInt(2, idPerito);
                    ps1.executeUpdate();

                    ps2.setInt(1, idSolicitud);
                    ps2.executeUpdate();

                    ps3.setInt(1, idPerito);
                    ps3.executeUpdate();
                }

                conn.commit();
                return true;
            } catch (SQLException ex) {
                conn.rollback();
                throw ex;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Reasignar perito (desactiva asignación anterior, ajusta cargas y crea nueva asignación)
    public boolean reasignarPerito(String folio, int idNuevoPerito, String motivo) {
        String sqlBuscar = "SELECT s.ID_SOLICITUD, a.ID_PERITO AS ID_ANTERIOR " +
                "FROM SOLICITUDES s " +
                "LEFT JOIN ASIGNACIONES a ON s.ID_SOLICITUD = a.ID_SOLICITUD AND a.ACTIVA = 1 " +
                "WHERE UPPER(s.FOLIO) = UPPER(?)";

        String sqlDesactivar = "UPDATE ASIGNACIONES SET ACTIVA = 0 WHERE ID_SOLICITUD = ? AND ACTIVA = 1";
        String sqlInsertar = "INSERT INTO ASIGNACIONES (ID_SOLICITUD, ID_PERITO, TIPO_ASIGNACION, MOTIVO_REASIGNACION, FECHA_ASIGNACION, ACTIVA) " +
                "VALUES (?, ?, 'REASIGNACION', ?, SYSTIMESTAMP, 1)";
        String sqlRestarCarga = "UPDATE PERITOS SET CARGA_ACTIVA = GREATEST(0, NVL(CARGA_ACTIVA, 0) - 1) WHERE ID_PERITO = ?";
        String sqlSumarCarga = "UPDATE PERITOS SET CARGA_ACTIVA = NVL(CARGA_ACTIVA, 0) + 1 WHERE ID_PERITO = ?";
        String sqlUpdSol = "UPDATE SOLICITUDES SET ESTADO = 'En proceso' WHERE ID_SOLICITUD = ?";

        try (Connection conn = ConexionDB.getConnection()) {
            conn.setAutoCommit(false);
            try {
                int idSolicitud;
                int idPeritoAnterior;

                try (PreparedStatement ps = conn.prepareStatement(sqlBuscar)) {
                    ps.setString(1, folio);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            conn.rollback();
                            return false;
                        }
                        idSolicitud = rs.getInt("ID_SOLICITUD");
                        idPeritoAnterior = rs.getInt("ID_ANTERIOR");
                    }
                }

                try (PreparedStatement psDes = conn.prepareStatement(sqlDesactivar)) {
                    psDes.setInt(1, idSolicitud);
                    psDes.executeUpdate();
                }

                if (idPeritoAnterior > 0) {
                    try (PreparedStatement psRes = conn.prepareStatement(sqlRestarCarga)) {
                        psRes.setInt(1, idPeritoAnterior);
                        psRes.executeUpdate();
                    }
                }

                try (PreparedStatement psSum = conn.prepareStatement(sqlSumarCarga)) {
                    psSum.setInt(1, idNuevoPerito);
                    psSum.executeUpdate();
                }

                try (PreparedStatement psIns = conn.prepareStatement(sqlInsertar)) {
                    psIns.setInt(1, idSolicitud);
                    psIns.setInt(2, idNuevoPerito);
                    psIns.setString(3, motivo);
                    psIns.executeUpdate();
                }

                try (PreparedStatement psSol = conn.prepareStatement(sqlUpdSol)) {
                    psSol.setInt(1, idSolicitud);
                    psSol.executeUpdate();
                }

                conn.commit();
                return true;
            } catch (SQLException ex) {
                conn.rollback();
                throw ex;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Cancelar solicitud (y liberar carga si tenía perito asignado)
    public Solicitud cancelarSolicitud(String folio) {
        Solicitud sol = buscarPorFolio(folio);
        if (sol == null) return null;

        String sqlUpdSol = "UPDATE SOLICITUDES SET ESTADO = 'Cancelada' WHERE ID_SOLICITUD = ?";
        String sqlDesAsig = "UPDATE ASIGNACIONES SET ACTIVA = 0 WHERE ID_SOLICITUD = ? AND ACTIVA = 1";
        String sqlLibPerito = "UPDATE PERITOS SET CARGA_ACTIVA = GREATEST(0, NVL(CARGA_ACTIVA, 0) - 1) WHERE ID_PERITO = ?";

        try (Connection conn = ConexionDB.getConnection()) {
            conn.setAutoCommit(false);
            try {
                try (PreparedStatement ps1 = conn.prepareStatement(sqlUpdSol);
                     PreparedStatement ps2 = conn.prepareStatement(sqlDesAsig)) {
                    ps1.setInt(1, sol.getIdSolicitud());
                    ps1.executeUpdate();

                    ps2.setInt(1, sol.getIdSolicitud());
                    ps2.executeUpdate();
                }

                if (sol.getIdPeritoAsignado() > 0) {
                    try (PreparedStatement ps3 = conn.prepareStatement(sqlLibPerito)) {
                        ps3.setInt(1, sol.getIdPeritoAsignado());
                        ps3.executeUpdate();
                    }
                }

                conn.commit();
                sol.setEstado("Cancelada");
            } catch (SQLException ex) {
                conn.rollback();
                throw ex;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return sol;
    }

    // Autorizar corrección de entrega en DICTAMENES y regresar solicitud a 'En proceso'
    public Solicitud autorizarCorreccion(String folio, String motivoDesbloqueo) {
        Solicitud sol = buscarPorFolio(folio);
        if (sol == null) return null;

        String sqlSol = "UPDATE SOLICITUDES SET ESTADO = 'En proceso' WHERE ID_SOLICITUD = ?";
        String sqlDic = "UPDATE DICTAMENES SET ESTADO_REVISION = 'CORRECCION', COMENTARIOS_ADMIN = ? WHERE ID_SOLICITUD = ?";

        try (Connection conn = ConexionDB.getConnection()) {
            conn.setAutoCommit(false);
            try {
                try (PreparedStatement ps1 = conn.prepareStatement(sqlSol);
                     PreparedStatement ps2 = conn.prepareStatement(sqlDic)) {
                    ps1.setInt(1, sol.getIdSolicitud());
                    ps1.executeUpdate();

                    ps2.setString(1, motivoDesbloqueo);
                    ps2.setInt(2, sol.getIdSolicitud());
                    ps2.executeUpdate();
                }
                conn.commit();
                sol.setEstado("En proceso");
                sol.setFechaEntregaFormateada("Habilitada para corrección (" + motivoDesbloqueo + ")");
            } catch (SQLException ex) {
                conn.rollback();
                throw ex;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return sol;
    }
}