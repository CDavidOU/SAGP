package utez.edu.mx.sagp.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import utez.edu.mx.sagp.dao.AuthDao;

import java.io.IOException;

@WebServlet(urlPatterns = {
        "/login",
        "/logout",
        "/recuperar",
        "/correo-enviado",
        "/restablecer",
        "/bloqueado"
})
public class AuthController extends HttpServlet {

    private final AuthDao authDao = new AuthDao();

    private void procesarLogin(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String correo = request.getParameter("correo");
        String contrasena = request.getParameter("contrasena");

        if (correo == null || correo.isBlank() || contrasena == null || contrasena.isBlank()) {
            request.setAttribute("error", "Ingresa tu correo electrónico y contraseña.");
            request.getRequestDispatcher("/WEB-INF/vistas/auth/login.jsp").forward(request, response);
            return;
        }

        AuthDao.ResultadoLogin res = authDao.autenticar(correo, contrasena);

        if (res.bloqueado) {
            response.sendRedirect(request.getContextPath() + "/bloqueado");
            return;
        }

        if (!res.exito) {
            request.setAttribute("error", res.mensajeError);
            request.setAttribute("correoIngresado", correo);
            request.getRequestDispatcher("/WEB-INF/vistas/auth/login.jsp").forward(request, response);
            return;
        }

        AuthDao.SesionData u = res.datos;
        HttpSession sesion = request.getSession(true);
        sesion.setAttribute("idUsuario", u.idUsuario);
        sesion.setAttribute("correo", u.correo);
        sesion.setAttribute("rol", u.rol);
        sesion.setAttribute("nombreUsuario", u.nombreCompleto);

        if (u.idAdmin != null) sesion.setAttribute("idAdmin", u.idAdmin);
        if (u.idPerito != null) sesion.setAttribute("idPerito", u.idPerito);
        if (u.idAbogado != null) sesion.setAttribute("idAbogado", u.idAbogado);
        if (u.idMagistrado != null) sesion.setAttribute("idMagistrado", u.idMagistrado);

        String ctx = request.getContextPath();
        String destino = switch (u.rol) {
            case "ADMIN", "ADMIN_PERITOS" -> "/admin/peritos";
            case "PERITO"                   -> "/perito/asignaciones";
            case "ADMIN_OFICIALIA"          -> "/admin/peritos";
            case "ADMIN_AUDIENCIAS"         -> "/audiencias/admin";
            case "ABOGADO_AUDIENCIAS"       -> "/audiencias/abogado";
            case "ADMIN_TOCAS"              -> "/tocas/admin";
            case "MAGISTRADO"               -> "/tocas/magistrado";
            default                         -> "/login";
        };

        response.sendRedirect(ctx + destino);
    }

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws ServletException, IOException {

        String ruta = request.getServletPath();

        if ("/logout".equals(ruta)) {
            HttpSession sesion = request.getSession(false);
            if (sesion != null) {
                sesion.invalidate();
            }
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        if ("/restablecer".equals(ruta)) {
            String token = request.getParameter("token");
            if (!authDao.tokenEsValido(token)) {
                request.setAttribute("error", "El enlace de recuperación es inválido o ya expiró. Solicita uno nuevo.");
                request.getRequestDispatcher("/WEB-INF/vistas/auth/recuperar.jsp").forward(request, response);
                return;
            }
            request.setAttribute("token", token);
        }

        String vista = switch (ruta) {
            case "/recuperar" -> "/WEB-INF/vistas/auth/recuperar.jsp";
            case "/correo-enviado" -> "/WEB-INF/vistas/auth/correo-enviado.jsp";
            case "/restablecer" -> "/WEB-INF/vistas/auth/restablecer.jsp";
            case "/bloqueado" -> "/WEB-INF/vistas/auth/bloqueado.jsp";
            default -> "/WEB-INF/vistas/auth/login.jsp";
        };

        request.getRequestDispatcher(vista).forward(request, response);
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws ServletException, IOException {

        String ruta = request.getServletPath();

        switch (ruta) {
            case "/login" -> procesarLogin(request, response);
            case "/recuperar" -> procesarRecuperar(request, response);
            case "/restablecer" -> procesarRestablecer(request, response);
            default -> response.sendRedirect(request.getContextPath() + "/login");
        }
    }

    private void procesarRecuperar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String correo = request.getParameter("correo");
        if (correo == null || correo.isBlank()) {
            request.setAttribute("error", "Ingresa tu correo electrónico institucional.");
            request.getRequestDispatcher("/WEB-INF/vistas/auth/recuperar.jsp").forward(request, response);
            return;
        }

        String token = authDao.generarTokenRecuperacion(correo);
        if (token != null) {
            String enlace = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort()
                    + request.getContextPath() + "/restablecer?token=" + token;
            try {
                utez.edu.mx.sagp.utils.CorreoUtil.enviarEnlaceRecuperacion(correo.trim(), enlace);
            } catch (Exception e) {
                e.printStackTrace();
                request.setAttribute("error", "No se pudo enviar el correo de recuperación. Verifica la configuración SMTP.");
                request.getRequestDispatcher("/WEB-INF/vistas/auth/recuperar.jsp").forward(request, response);
                return;
            }
        }

        request.setAttribute("correoDestino", correo.trim());
        request.getRequestDispatcher("/WEB-INF/vistas/auth/correo-enviado.jsp").forward(request, response);
    }

    private void procesarRestablecer(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String token = request.getParameter("token");
        String nueva = request.getParameter("contrasena");
        String confirmar = request.getParameter("confirmarContrasena");

        if (!authDao.tokenEsValido(token)) {
            request.setAttribute("error", "El enlace de recuperación es inválido o ya expiró.");
            request.getRequestDispatcher("/WEB-INF/vistas/auth/recuperar.jsp").forward(request, response);
            return;
        }

        if (nueva == null || nueva.length() < 8) {
            request.setAttribute("token", token);
            request.setAttribute("error", "La nueva contraseña debe tener al menos 8 caracteres.");
            request.getRequestDispatcher("/WEB-INF/vistas/auth/restablecer.jsp").forward(request, response);
            return;
        }

        if (confirmar != null && !nueva.equals(confirmar)) {
            request.setAttribute("token", token);
            request.setAttribute("error", "Las contraseñas no coinciden.");
            request.getRequestDispatcher("/WEB-INF/vistas/auth/restablecer.jsp").forward(request, response);
            return;
        }

        if (!authDao.actualizarContrasenaConToken(token, nueva)) {
            request.setAttribute("token", token);
            request.setAttribute("error", "No se pudo actualizar la contraseña. Intenta de nuevo.");
            request.getRequestDispatcher("/WEB-INF/vistas/auth/restablecer.jsp").forward(request, response);
            return;
        }

        request.setAttribute("mensaje", "Contraseña actualizada correctamente. Ya puedes iniciar sesión.");
        request.getRequestDispatcher("/WEB-INF/vistas/auth/login.jsp").forward(request, response);
    }
}