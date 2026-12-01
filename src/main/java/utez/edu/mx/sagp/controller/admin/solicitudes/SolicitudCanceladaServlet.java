package utez.edu.mx.sagp.controller.admin.solicitudes;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import utez.edu.mx.sagp.model.admin.Solicitud;
import utez.edu.mx.sagp.service.admin.SolicitudService;

import java.io.IOException;

@WebServlet(name = "solicitudCancelada", value = "/solicitudCancelada")
public class SolicitudCanceladaServlet extends HttpServlet {
    private final SolicitudService solicitudService = new SolicitudService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String folio = req.getParameter("folio");
        if (folio != null) {
            req.setAttribute("solicitud", solicitudService.buscarSolicitud(folio));
        }
        req.getRequestDispatcher("/WEB-INF/vistas/admin/solicitudes/SolicitudCancelada.jsp")
                .forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String folio = req.getParameter("folio");

        Solicitud cancelada = solicitudService.cancelarSolicitud(folio);
        req.setAttribute("solicitud", cancelada);

        req.getRequestDispatcher("/WEB-INF/vistas/admin/solicitudes/SolicitudCancelada.jsp")
                .forward(req, resp);
    }
}