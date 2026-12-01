package utez.edu.mx.sagp.utils;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

public class PasswordUtil {

    public static String sha256(String textoPlano) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(textoPlano.getBytes(StandardCharsets.UTF_8));
            StringBuilder hex = new StringBuilder();
            for (byte b : hash) {
                hex.append(String.format("%02x", b));
            }
            return hex.toString();
        } catch (Exception e) {
            throw new RuntimeException("Error al cifrar contraseña", e);
        }
    }

    public static boolean verificar(String textoPlano, String hashGuardado) {
        if (textoPlano == null || hashGuardado == null) return false;
        return sha256(textoPlano).equalsIgnoreCase(hashGuardado) || textoPlano.equals(hashGuardado);
    }
}