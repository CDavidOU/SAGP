package utez.edu.mx.sagp.dao.admin;

import utez.edu.mx.sagp.model.admin.CargaTrabajo;
import utez.edu.mx.sagp.model.perito.Perito;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class CargaTrabajoDAO {

    private final SolicitudDAO solicitudDAO = new SolicitudDAO();

    public CargaTrabajo consultarCarga(String materia, String especialidad) {
        String filtroClasificacion = materia + " / " + especialidad;

        // 1. Obtener peritos activos que coincidan con Materia / Especialidad, ordenados por menor carga y A-Z
        List<Perito> filtrados = solicitudDAO.listarPeritosActivos().stream()
                .filter(p -> p.getEspecialidadNombre() != null &&
                        p.getEspecialidadNombre().equalsIgnoreCase(filtroClasificacion))
                .sorted(Comparator.comparingInt(Perito::getCargaActiva)
                        .thenComparing(Perito::getNombreCompleto))
                .collect(Collectors.toList());

        // 2. El primero de la lista ya es el de menor carga (y desempate A-Z)
        Perito candidato = filtrados.isEmpty() ? null : filtrados.get(0);

        // 3. Calcular carga máxima del grupo (mínimo 5 para mantener escala visual proporcional)
        int maxCarga = filtrados.stream()
                .mapToInt(Perito::getCargaActiva)
                .max()
                .orElse(5);
        int escalaMaxima = Math.max(maxCarga, 5);

        return new CargaTrabajo(materia, especialidad, filtrados, candidato, escalaMaxima);
    }
}