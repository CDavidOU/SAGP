package utez.edu.mx.sagp.controller.admin.solicitudes;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import utez.edu.mx.sagp.model.admin.Solicitud;
import utez.edu.mx.sagp.service.admin.SolicitudService;

import java.io.IOException;

@WebServlet("/admin/solicitudes/detalle-reasignacion")
public class DetalleReasignacionServlet extends HttpServlet {
    private final SolicitudService solicitudService = new SolicitudService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String folio = request.getParameter("folio");
        Solicitud sol = (folio != null) ? solicitudService.buscarSolicitud(folio)
                : solicitudService.buscarSolicitud("SOL-2026-0148");

        request.setAttribute("solicitud", sol);
        request.setAttribute("peritosDisponibles", solicitudService.obtenerPeritosDisponibles());

        request.getRequestDispatcher("/WEB-INF/vistas/admin/solicitudes/detalle-reasignacion.jsp")
                .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String folio = request.getParameter("folio");
        int idNuevoPerito = Integer.parseInt(request.getParameter("nuevoPerito"));
        String motivo = request.getParameter("motivo");

        solicitudService.reasignarPerito(folio, idNuevoPerito, motivo);
        response.sendRedirect(request.getContextPath() + "/solicitudProceso");
    }
}