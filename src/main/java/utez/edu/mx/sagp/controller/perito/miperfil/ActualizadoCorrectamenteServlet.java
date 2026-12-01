package utez.edu.mx.sagp.controller.perito.miperfil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import utez.edu.mx.sagp.service.perito.miperfil.PerfilService;
import utez.edu.mx.sagp.utils.SesionPerito;

import java.io.IOException;

@WebServlet (name = "actualizadoCorrectamente", value = "/actualizadoCorrectamente")
public class ActualizadoCorrectamenteServlet extends HttpServlet {
    private final PerfilService perfilService = new PerfilService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("perfil", perfilService.obtenerPerfil(SesionPerito.obtenerIdPerito(req)));
        req.getRequestDispatcher("/WEB-INF/vistas/perito/ActualizadosCorrectamente.jsp").forward(req,resp);
    }
}
