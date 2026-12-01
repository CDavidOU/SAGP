package utez.edu.mx.sagp.controller.admin.asignacionmanual;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import utez.edu.mx.sagp.dao.admin.asignacionmanual.AsignacionManualDao;
import utez.edu.mx.sagp.model.admin.asignacionmanual.AsignacionManualModel;
import utez.edu.mx.sagp.model.peritos.Perito;
import utez.edu.mx.sagp.service.admin.asignacionmanual.AsignacionManualService;

import javax.naming.InitialContext;
import javax.sql.DataSource;
import java.io.IOException;
import java.sql.Connection;
import java.util.List;

@WebServlet(name = "AsignacionManual", value = "/asignacionManual")
public class AsignacionManualServlet extends HttpServlet {

    private DataSource dataSource;

    @Override
    public void init() throws ServletException {
        try {
            InitialContext ctx = new InitialContext();
            // Revisa el nombre JNDI configurado en tu servidor (ej. java:comp/env/jdbc/sagp)
            this.dataSource = (DataSource) ctx.lookup("java:comp/env/jdbc/sagp");
        } catch (Exception e) {
            throw new ServletException("Error al obtener el DataSource", e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String q = request.getParameter("q");
        String estado = request.getParameter("estado");
        if (estado == null || estado.isBlank()) {
            estado = "POR_ASIGNAR_Y_EN_PROCESO";
        }

        try(Connection conn = dataSource.getConnection()){
            AsignacionManualService service = new AsignacionManualService(new AsignacionManualDao(conn));
            List<AsignacionManualModel> solicitudes = service.obtenerSolicitudesFiltradas(q, estado);
            List<Perito> peritos = service.obtenerPeritosDisponibles();

            HttpSession session = request.getSession(false);
            if (session != null) {
                Object msg = session.getAttribute("mensajeFlash");
                Object err = session.getAttribute("errorFlash");
                if (msg != null) {
                    request.setAttribute("mensaje", msg);
                    session.removeAttribute("mensajeFlash");
                }
                if (err != null) {
                    request.setAttribute("error", err);
                    session.removeAttribute("errorFlash");
                }
            }

            request.setAttribute("solicitudes", solicitudes);
            request.setAttribute("peritosDisponibles", peritos);
            request.setAttribute("q", q != null ? q : "");
            request.setAttribute("estadoSeleccionado", estado);

            request.getRequestDispatcher("/WEB-INF/vistas/admin/asignacion/AsignacionManual.jsp").forward(request, response);
        }catch (Exception e){
            throw  new ServletException("Error al cargar asignación manual", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        HttpSession session = request.getSession();

        try {
            Integer idUsuario = (Integer) session.getAttribute("idUsuario");
            if (idUsuario == null) {
                throw new IllegalStateException("Tu sesión expiró. Inicia sesión nuevamente.");
            }

            int idSolicitud = Integer.parseInt(request.getParameter("idSolicitud"));
            int idPerito = Integer.parseInt(request.getParameter("idPerito"));
            String motivo = request.getParameter("motivoReasignacion");

            try (Connection conn = dataSource.getConnection()){
                AsignacionManualService service = new AsignacionManualService(new AsignacionManualDao(conn));
                service.procesarAsignacionManual(idSolicitud, idPerito, idUsuario, motivo);
                session.setAttribute("mensaje", "Asignación manual guardada correctamente.");
            }
        } catch (IllegalArgumentException | IllegalStateException ex){
            session.setAttribute("error", ex.getMessage());
        }catch (Exception e){
            session.setAttribute("error", "Ocurrió un error al guardar la asignación.");
        }

        response.sendRedirect(request.getContextPath() + "/asignaciones-manuales");

    }

    /*@Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        request.getRequestDispatcher("/WEB-INF/vistas/admin/peritos/AsignacionManual.jsp").forward(request, response);

    }*/
}