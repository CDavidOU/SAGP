package utez.edu.mx.sagp.service.admin;

import utez.edu.mx.sagp.dao.admin.CargaTrabajoDAO;
import utez.edu.mx.sagp.model.admin.CargaTrabajo;

public class CargaTrabajoService {

    private final CargaTrabajoDAO cargaTrabajoDAO = new CargaTrabajoDAO();

    public CargaTrabajo consultarDistribucion(String materia, String especialidad) {
        String mat = (materia == null || materia.isBlank()) ? "Familiar" : materia.trim();
        String esp = (especialidad == null || especialidad.isBlank()) ? "Psicología" : especialidad.trim();
        return cargaTrabajoDAO.consultarCarga(mat, esp);
    }
}