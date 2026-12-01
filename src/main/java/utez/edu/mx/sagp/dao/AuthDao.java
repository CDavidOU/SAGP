package utez.edu.mx.sagp.dao;

import utez.edu.mx.sagp.utils.ConexionDB;
import utez.edu.mx.sagp.utils.PasswordUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.Instant;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class AuthDao {

    public static class SesionData {
        public int idUsuario;
        public String correo;
        public String rol;
        public String nombreCompleto;
        public Integer idAdmin;
        public Integer idPerito;
        public Integer idAbogado;
        public Integer idMagistrado;
    }

    public static class ResultadoLogin {
        public final boolean exito;
        public final boolean bloqueado;
        public final String mensajeError;
        public final SesionData datos;

        public ResultadoLogin(boolean exito, boolean bloqueado, String mensajeError, SesionData datos) {
            this.exito = exito;
            this.bloqueado = bloqueado;
            this.mensajeError = mensajeError;
            this.datos = datos;
        }
    }

    public ResultadoLogin autenticar(String correo, String contrasena) {
        String sql = """
            SELECT U.ID_USUARIO, U.CORREO, U.CONTRASENA_HASH, U.ACTIVO,
                   R.NOMBRE AS ROL_NOMBRE,
                   A.ID_ADMIN, A.CARGO AS ADMIN_CARGO,
                   P.ID_PERITO, P.NUMERO_CEDULA AS PER_CEDULA,
                   AB.ID_ABOGADO_AUDIENCIA, AB.NOMBRE AS ABO_NOM, AB.APELLIDOS AS ABO_APE,
                   M.ID_MAGISTRADO
              FROM USUARIOS U
              JOIN ROLES R ON U.ID_ROL = R.ID_ROL
              LEFT JOIN ADMINISTRADORES A ON A.ID_USUARIO = U.ID_USUARIO
              LEFT JOIN PERITOS P ON P.ID_USUARIO = U.ID_USUARIO
              LEFT JOIN ABOGADOS_AUDIENCIA AB ON AB.ID_USUARIO = U.ID_USUARIO
              LEFT JOIN MAGISTRADOS M ON M.ID_USUARIO = U.ID_USUARIO
             WHERE LOWER(U.CORREO) = LOWER(?)
            """;

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, correo.trim());

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return new ResultadoLogin(false, false, "Correo o contraseña incorrectos.", null);
                }

                int idUsuario = rs.getInt("ID_USUARIO");
                int activo = rs.getInt("ACTIVO");

                if (activo == 0) {
                    return new ResultadoLogin(false, false, "Esta cuenta está desactivada. Contacta al administrador.", null);
                }

                String hashGuardado = rs.getString("CONTRASENA_HASH");
                if (!PasswordUtil.verificar(contrasena, hashGuardado)) {
                    return new ResultadoLogin(false, false, "Contraseña incorrecta.", null);
                }

                actualizarUltimoAcceso(conn, idUsuario);

                SesionData data = new SesionData();
                data.idUsuario = idUsuario;
                data.correo = rs.getString("CORREO");
                data.rol = rs.getString("ROL_NOMBRE");

                switch (data.rol) {
                    case "ADMIN_PERITOS", "ADMIN_OFICIALIA", "ADMIN_AUDIENCIAS", "ADMIN_TOCAS" -> {
                        data.idAdmin = rs.getObject("ID_ADMIN", Integer.class);
                        String cargo = rs.getString("ADMIN_CARGO");
                        data.nombreCompleto = (cargo != null && !cargo.isBlank()) ? cargo : "Administrador";
                    }
                    case "PERITO" -> {
                        data.idPerito = rs.getObject("ID_PERITO", Integer.class);
                        String cedula = rs.getString("PER_CEDULA");
                        data.nombreCompleto = (cedula != null && !cedula.isBlank())
                                ? "Perito · Céd. " + cedula
                                : "Perito";
                    }
                    case "ABOGADO_AUDIENCIAS" -> {
                        data.idAbogado = rs.getObject("ID_ABOGADO_AUDIENCIA", Integer.class);
                        data.nombreCompleto = unirNombre(rs.getString("ABO_NOM"), rs.getString("ABO_APE"), "Abogado");
                    }
                    case "MAGISTRADO" -> {
                        data.idMagistrado = rs.getObject("ID_MAGISTRADO", Integer.class);
                        data.nombreCompleto = "Magistrado";
                    }
                    default -> data.nombreCompleto = data.correo;
                }

                return new ResultadoLogin(true, false, null, data);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return new ResultadoLogin(false, false, "No se pudo iniciar sesión en este momento. Intenta de nuevo.", null);
        }
    }

    private void actualizarUltimoAcceso(Connection conn, int idUsuario) {
        String sql = "UPDATE USUARIOS SET ULTIMO_ACCESO = CURRENT_TIMESTAMP WHERE ID_USUARIO = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idUsuario);
            ps.executeUpdate();
        } catch (Exception ignored) {}
    }

    private String unirNombre(String nombre, String apellidos, String respaldo) {
        if (nombre == null && apellidos == null) return respaldo;
        return ((nombre != null ? nombre : "") + " " + (apellidos != null ? apellidos : "")).trim();
    }

    private record TokenRecuperacion(int idUsuario, String correo, Instant expiraEn) {}
    private static final Map<String, TokenRecuperacion> TOKENS_ACTIVIDAD = new ConcurrentHashMap<>();

    public String generarTokenRecuperacion(String correo) {
        String sql = "SELECT ID_USUARIO, CORREO, ACTIVO FROM USUARIOS WHERE LOWER(CORREO) = LOWER(?)";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, correo.trim());

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next() || rs.getInt("ACTIVO") == 0) {
                    return null;
                }

                int idUsuario = rs.getInt("ID_USUARIO");
                String correoReal = rs.getString("CORREO");

                // Limpiar tokens previos del mismo usuario
                TOKENS_ACTIVIDAD.entrySet().removeIf(e -> e.getValue().idUsuario() == idUsuario);

                String token = UUID.randomUUID().toString();
                TOKENS_ACTIVIDAD.put(token, new TokenRecuperacion(
                        idUsuario,
                        correoReal,
                        Instant.now().plusSeconds(15 * 60) // 15 minutos
                ));
                return token;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public boolean tokenEsValido(String token) {
        if (token == null || token.isBlank()) return false;
        TokenRecuperacion info = TOKENS_ACTIVIDAD.get(token.trim());
        if (info == null) return false;
        if (Instant.now().isAfter(info.expiraEn())) {
            TOKENS_ACTIVIDAD.remove(token.trim());
            return false;
        }
        return true;
    }

    public boolean actualizarContrasenaConToken(String token, String nuevaContrasena) {
        if (!tokenEsValido(token)) return false;

        TokenRecuperacion info = TOKENS_ACTIVIDAD.get(token.trim());
        String nuevoHash = PasswordUtil.sha256(nuevaContrasena);

        String sql = "UPDATE USUARIOS SET CONTRASENA_HASH = ? WHERE ID_USUARIO = ?";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nuevoHash);
            ps.setInt(2, info.idUsuario());

            if (ps.executeUpdate() > 0) {
                TOKENS_ACTIVIDAD.remove(token.trim());
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}