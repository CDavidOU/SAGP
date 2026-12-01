package utez.edu.mx.sagp.utils;

import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

import java.util.Properties;

public class CorreoUtil {

    // Cambia estos dos datos por el correo institucional/Gmail desde donde enviarás los avisos
    private static final String REMITENTE = "20253ds043@utez.edu.mx"; // El Gmail donde generaste la clave
    private static final String CLAVE_APLICACION = "lrxmszdjoxsezilp";

    public static void enviarEnlaceRecuperacion(String destinatario, String enlace) throws MessagingException {
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.ssl.trust", "smtp.gmail.com");

        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(REMITENTE, CLAVE_APLICACION);
            }
        });

        Message mensaje = new MimeMessage(session);
        mensaje.setFrom(new InternetAddress(REMITENTE));
        mensaje.setRecipients(Message.RecipientType.TO, InternetAddress.parse(destinatario));
        mensaje.setSubject("Recuperación de contraseña · Peritos Morelos (SAGP)");

        String html = """
                <div style="font-family: Arial, sans-serif; max-width: 520px; margin: auto; border: 1px solid #e0e0e0; border-radius: 8px; padding: 24px;">
                    <h2 style="color: #2f4538; margin-top: 0;">Peritos Morelos · SAGP</h2>
                    <p>Recibimos una solicitud para restablecer la contraseña de tu cuenta institucional.</p>
                    <p>Haz clic en el siguiente botón para crear una nueva contraseña (válido por 15 minutos):</p>
                    <p style="text-align: center; margin: 28px 0;">
                        <a href="%s" style="background-color: #3d5645; color: #ffffff; padding: 12px 24px; text-decoration: none; border-radius: 6px; font-weight: bold;">
                            Restablecer contraseña
                        </a>
                    </p>
                    <p style="font-size: 12px; color: #666;">Si el botón no funciona, copia y pega este enlace en tu navegador:<br>%s</p>
                    <hr style="border: none; border-top: 1px solid #eee;">
                    <p style="font-size: 11px; color: #888;">Si no solicitaste este cambio, puedes ignorar este mensaje.</p>
                </div>
                """.formatted(enlace, enlace);

        mensaje.setContent(html, "text/html; charset=UTF-8");
        Transport.send(mensaje);
    }
}