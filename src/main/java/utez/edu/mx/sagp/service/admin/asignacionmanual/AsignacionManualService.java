package utez.edu.mx.sagp.service.admin.asignacionmanual;

import
import utez.edu.mx.sagp.dao.admin.asignacionmanual.AsignacionManualDao;
import utez.edu.mx.sagp.model.admin.asignacionmanual.AsignacionManualModel;
import utez.edu.mx.sagp.model.peritos.Perito;

import java.sql.SQLException;
import java.util.List;

public class AsignacionManualService {

    private final AsignacionManualDao dao;

    public AsignacionManualService(AsignacionManualDao dao) {
        this.dao = dao;
    }

    public List<AsignacionManualModel> obtenerSolicitudesFiltradas(String termino, String estado) throws SQLException {
        String estadoNormalizado = (estado == null || estado.isBlank())
                ? "POR_ASIGNAR_Y_EN_PROCESO"
                : estado.trim();
        return dao.buscarSolicitudes(termino, estadoNormalizado);
    }

    public List<Perito> obtenerPeritosDisponibles() throws SQLException {
        return dao.listarPeritosDisponibles();
    }

    public void procesarAsignacionManual(int idSolicitud, int idPerito, int idUsuarioAdmin, String motivoReasignacion)
            throws SQLException {
        AsignacionManualModel solicitud = dao.obtenerSolicitudPorId(idSolicitud);
        if (solicitud == null) {
            throw new IllegalArgumentException("La solicitud seleccionada no existe.");
        }
        if ("FINALIZADA".equalsIgnoreCase(solicitud.getEstado())) {
            throw new IllegalStateException("Las solicitudes finalizadas se consultan en el historial; no se reasignan.");
        }

        Perito perito = dao.obtenerPeritoPorId(idPerito);
        if (perito == null || perito.getDisponible() != 1) {
            throw new IllegalArgumentException("El perito seleccionado no existe o no está disponible.");
        }
        if (solicitud.getIdEspecialidad() != perito.getIdEspecialidad()) {
            throw new IllegalArgumentException("El perito no cumple con la especialidad de la solicitud.");
        }

        Integer idAdmin = dao.obtenerIdAdminPorUsuario(idUsuarioAdmin);
        if (idAdmin == null) {
            throw new IllegalStateException("El usuario en sesión no tiene perfil de administrador.");
        }

        boolean esReasignacion = solicitud.isTienePerito();
        String tipo = esReasignacion ? "REASIGNACION_MANUAL" : "ASIGNACION_MANUAL";
        String motivoLimpio = null;

        if (esReasignacion) {
            motivoLimpio = (motivoReasignacion == null || motivoReasignacion.isBlank())
                    ? "Reasignación manual"
                    : motivoReasignacion.trim();
        }

        dao.guardarAsignacionManual(
                idSolicitud,
                idPerito,
                solicitud.getIdPeritoActual(),
                idAdmin,
                tipo,
                motivoLimpio
        );
    }
}
