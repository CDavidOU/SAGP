package utez.edu.mx.sagp.controller.admin.cargatrabajo;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import utez.edu.mx.sagp.model.admin.CargaTrabajo;
import utez.edu.mx.sagp.service.admin.CargaTrabajoService;

import java.io.IOException;

@WebServlet("/admin/carga-trabajo")
public class CargaTrabajoServlet extends HttpServlet {
    private final CargaTrabajoService cargaTrabajoService = new CargaTrabajoService();

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws ServletException, IOException {

        String materia = request.getParameter("materia");
        String especialidad = request.getParameter("especialidad");

        CargaTrabajo resultado = cargaTrabajoService.consultarDistribucion(materia, especialidad);
        request.setAttribute("cargaTrabajo", resultado);

        request.getRequestDispatcher(
                "/WEB-INF/vistas/admin/carga-trabajo.jsp"
        ).forward(request, response);
    }
}