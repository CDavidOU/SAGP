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

@WebServlet(name = "solicitudes", value = "/solicitudes")
public class SolicitudesPendientesServlet extends HttpServlet {
    private final SolicitudService solicitudService = new SolicitudService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Solicitud> solicitudes = solicitudService.obtenerPendientes();

        request.setAttribute("listaSolicitudes", solicitudes);
        request.setAttribute("totalPendientes", solicitudService.contarPendientes());
        request.setAttribute("totalEnProceso", solicitudService.contarEnProceso());

        request.getRequestDispatcher("/WEB-INF/vistas/admin/solicitudes/SolicitudPendiente.jsp")
                .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String folio = request.getParameter("folio");

        solicitudService.asignarAutomaticamente(folio);
        response.sendRedirect(request.getContextPath() + "/solicitudProceso");
    }
}