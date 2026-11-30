package utez.edu.mx.sagp.controller.perito.miperfil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import utez.edu.mx.sagp.service.perito.miperfil.PerfilService;
import utez.edu.mx.sagp.utils.SesionPerito;

import java.io.IOException;

/**
 * el formulario vive en un cuadro dentro de "Mi perfil".
 * GET  /cambiarcontrasena :manda a Mi perfil con el cuadro abierto.
 * POST /cambiarcontrasena : valida y cambia la contraseña.
 */
@WebServlet(name = "cambiarContrasena", value = "/cambiarcontrasena")
public class CambiarContrasenaServlet extends HttpServlet {
    private final PerfilService perfilService = new PerfilService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.sendRedirect(req.getContextPath() + "/perfil?cambiar=1");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        int idPerito = SesionPerito.obtenerIdPerito(req);
        try {
            perfilService.cambiarContrasena(idPerito,
                    req.getParameter("actual"), req.getParameter("nueva"), req.getParameter("confirmaNueva"));
            resp.sendRedirect(req.getContextPath() + "/contrasenaActualizada");
        } catch (IllegalArgumentException e) {

            // Regresa a Mi perfil con el cuadro de contraseña abierto y el mensaje (las contraseñas NO se regresan)
            req.setAttribute("perfil", perfilService.obtenerPerfil(idPerito));
            req.setAttribute("errorContrasena", e.getMessage());
            req.setAttribute("mostrarContrasena", true);
            req.getRequestDispatcher("/WEB-INF/vistas/perito/mi-perfil.jsp").forward(req, resp);
        }
    }
}
