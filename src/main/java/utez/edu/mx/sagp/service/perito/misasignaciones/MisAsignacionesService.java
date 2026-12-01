package utez.edu.mx.sagp.service.perito.misasignaciones;

import utez.edu.mx.sagp.dao.perito.dictamenes.DictamenDao;
import utez.edu.mx.sagp.dao.perito.misasignaciones.MisAsignacionesDao;
import utez.edu.mx.sagp.model.perito.AsignacionPerito;

import java.util.ArrayList;
import java.util.List;

/**
 * un peritaje está "en proceso" mientras su asignación esté activa
 * y todavía no tenga dictamen entregado.
 */
public class MisAsignacionesService {
    private final MisAsignacionesDao asignacionesDao = new MisAsignacionesDao();
    private final DictamenDao dictamenDao = new DictamenDao();

    public List<AsignacionPerito> listarEnProceso(int idPerito) {
        validarId(idPerito);
        List<AsignacionPerito> enProceso = new ArrayList<>();
        for (AsignacionPerito a : asignacionesDao.findByPerito(idPerito)) {
            if (dictamenDao.findBySolicitudYPerito(a.getIdSolicitud(), idPerito) == null) {
                enProceso.add(a);
            }
        }
        return enProceso;
    }

    /**
     * TODAS las asignaciones del perito (en proceso y entregadas), para la tabla de "Mis asignaciones".
     * Marca cada una como entregada si ya tiene dictamen.
     */
    public List<AsignacionPerito> listarTodas(int idPerito) {
        validarId(idPerito);
        List<AsignacionPerito> todas = asignacionesDao.findByPerito(idPerito);
        for (AsignacionPerito a : todas) {
            a.setEntregado(dictamenDao.findBySolicitudYPerito(a.getIdSolicitud(), idPerito) != null);
        }
        return todas;
    }


    public int contarEnProceso(int idPerito) {

        return listarEnProceso(idPerito).size();
    }

    public int contarDictamenesEntregados(int idPerito) {
        validarId(idPerito);
        return dictamenDao.countByPerito(idPerito);
    }

    private void validarId(int id) {
        if (id <= 0) throw new IllegalArgumentException("Identificador de perito no válido.");
    }
}