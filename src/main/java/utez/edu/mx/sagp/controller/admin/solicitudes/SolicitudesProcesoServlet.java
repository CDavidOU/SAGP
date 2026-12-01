package utez.edu.mx.sagp.controller.admin.solicitudes;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import utez.edu.mx.sagp.model.admin.Solicitud;
import utez.edu.mx.sagp.service.admin.SolicitudService;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "solicitudProceso", value = "/solicitudProceso")
public class SolicitudesProcesoServlet extends HttpServlet {
    private final SolicitudService solicitudService = new SolicitudService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Solicitud> enProceso = solicitudService.obtenerEnProceso();

        req.setAttribute("listaSolicitudesProceso", enProceso);
        req.setAttribute("totalPendientes", solicitudService.contarPendientes());
        req.setAttribute("totalEnProceso", solicitudService.contarEnProceso());

        req.getRequestDispatcher("/WEB-INF/vistas/admin/solicitudes/SolicitudesProceso.jsp")
                .forward(req, resp);
    }
}