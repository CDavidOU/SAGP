package utez.edu.mx.sagp.controller.admin.solicitudes;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import utez.edu.mx.sagp.model.admin.Solicitud;
import utez.edu.mx.sagp.service.admin.SolicitudService;

import java.io.IOException;

@WebServlet(name = "ControlEntregas", value = "/controlEntregas")
public class ControlEntregasServlet extends HttpServlet {
    private final SolicitudService solicitudService = new SolicitudService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String folio = req.getParameter("folio");
        Solicitud sol = (folio != null) ? solicitudService.buscarSolicitud(folio)
                : solicitudService.buscarSolicitud("SOL-2026-0148");

        req.setAttribute("solicitud", sol);
        req.getRequestDispatcher("/WEB-INF/vistas/admin/solicitudes/controlEntregas.jsp")
                .forward(req, resp);
    }
}