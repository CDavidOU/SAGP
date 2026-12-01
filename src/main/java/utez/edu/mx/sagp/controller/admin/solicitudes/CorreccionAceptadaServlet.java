package utez.edu.mx.sagp.controller.admin.solicitudes;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import utez.edu.mx.sagp.model.admin.Solicitud;
import utez.edu.mx.sagp.service.admin.SolicitudService;

import java.io.IOException;

@WebServlet(name = "correccionAceptada", value = "/correccionAceptada")
public class CorreccionAceptadaServlet extends HttpServlet {
    private final SolicitudService solicitudService = new SolicitudService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/vistas/admin/solicitudes/CorreccionAceptada.jsp")
                .forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String folio = req.getParameter("folio");
        String motivoDesbloqueo = req.getParameter("motivoDesbloqueo");

        Solicitud actualizada = solicitudService.autorizarCorreccion(folio, motivoDesbloqueo);
        req.setAttribute("solicitud", actualizada);

        req.getRequestDispatcher("/WEB-INF/vistas/admin/solicitudes/CorreccionAceptada.jsp")
                .forward(req, resp);
    }
}