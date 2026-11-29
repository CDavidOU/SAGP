package utez.edu.mx.sagp.service.admin;

import utez.edu.mx.sagp.dao.admin.SolicitudDAO;
import utez.edu.mx.sagp.model.admin.Solicitud;
import utez.edu.mx.sagp.model.perito.Perito;

import java.util.List;

public class SolicitudService {

    private final SolicitudDAO solicitudDAO = new SolicitudDAO();

    public List<Solicitud> obtenerPendientes() {
        return solicitudDAO.listarPorEstado("Pendiente");
    }

    public List<Solicitud> obtenerEnProceso() {
        return solicitudDAO.listarPorEstado("En proceso");
    }

    public int contarPendientes() {
        return solicitudDAO.contarPorEstado("Pendiente");
    }

    public int contarEnProceso() {
        return solicitudDAO.contarPorEstado("En proceso");
    }

    public Solicitud buscarSolicitud(String folio) {
        if (folio == null || folio.isBlank()) {
            return null;
        }
        return solicitudDAO.buscarPorFolio(folio.trim());
    }

    public List<Perito> obtenerPeritosDisponibles() {
        return solicitudDAO.listarPeritosActivos();
    }

    public boolean asignarAutomaticamente(String folio) {
        if (folio == null || folio.isBlank()) return false;
        return solicitudDAO.asignarAutomaticamente(folio.trim());
    }

    public boolean reasignarPerito(String folio, int idNuevoPerito, String motivo) {
        if (folio == null || folio.isBlank() || idNuevoPerito <= 0) return false;
        String motivoFinal = (motivo == null || motivo.isBlank()) ? "Redistribución de carga" : motivo.trim();
        return solicitudDAO.reasignarPerito(folio.trim(), idNuevoPerito, motivoFinal);
    }

    public Solicitud cancelarSolicitud(String folio) {
        if (folio == null || folio.isBlank()) return null;
        return solicitudDAO.cancelarSolicitud(folio.trim());
    }

    public Solicitud autorizarCorreccion(String folio, String motivoDesbloqueo) {
        if (folio == null || folio.isBlank()) return null;
        String motivo = (motivoDesbloqueo == null || motivoDesbloqueo.isBlank())
                ? "Corrección solicitada por administrador"
                : motivoDesbloqueo.trim();
        return solicitudDAO.autorizarCorreccion(folio.trim(), motivo);
    }
}