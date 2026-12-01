package utez.edu.mx.sagp.dao.admin;

import utez.edu.mx.sagp.model.admin.Solicitud;
import utez.edu.mx.sagp.model.perito.Perito;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SolicitudDAO {

    // Simulación temporal en memoria mientras conectamos la BD
    private static final List<Solicitud> SOLICITUDES = new ArrayList<>();
    private static final List<Perito> PERITOS = new ArrayList<>();

    static {
        PERITOS.add(new Perito(1, "Lucía Hernández López", "CED-9012", "Familiar / Psicología", "Cuernavaca", true, 3));
        PERITOS.add(new Perito(2, "Carlos Méndez Ruiz", "CED-4421", "Civil / Grafoscopía", "Cuautla", true, 2));
        PERITOS.add(new Perito(3, "María Torres", "CED-7731", "Familiar / Psicología", "Cuernavaca", true, 4));
        PERITOS.add(new Perito(4, "Gabriel Ortega", "CED-1189", "Civil / Valuación", "Temixco", true, 2));
        PERITOS.add(new Perito(5, "Elena Ruiz", "CED-6650", "Familiar / Psicología", "Cuernavaca", true, 3));

        SOLICITUDES.add(new Solicitud(1, "SOL-2026-0149", "Juzgado Civil de Temixco", "EXP-402/2026",
                "Temixco", "Civil / Valuación", "Avalúo comercial de inmueble en disputa.",
                "29 oct 2026 · 08:15 h", "Pendiente", 0, null, null, null));

        SOLICITUDES.add(new Solicitud(2, "SOL-2026-0150", "Juzgado Familiar de Cuernavaca", "EXP-405/2026",
                "Cuernavaca", "Familiar / Psicología", "Evaluación psicológica de menor.",
                "29 oct 2026 · 09:30 h", "Pendiente", 0, null, null, null));

        SOLICITUDES.add(new Solicitud(3, "SOL-2026-0148", "Juzgado Familiar de Cuernavaca", "EXP-391/2026",
                "Cuernavaca", "Familiar / Psicología", "Evaluación psicológica solicitada por el juzgado para integrar el dictamen al expediente.",
                "22 oct 2026 · 09:42 h", "En proceso", 1, "Lucía Hernández López",
                "Dictamen_SOL-2026-0148.pdf", "29 oct 2026 · 20:25:18 h"));

        SOLICITUDES.add(new Solicitud(4, "SOL-2026-0147", "Juzgado Civil de Cuautla", "EXP-380/2026",
                "Cuautla", "Civil / Grafoscopía", "Peritaje grafoscópico en pagaré mercantil.",
                "21 oct 2026 · 11:10 h", "En proceso", 2, "Carlos Méndez Ruiz",
                null, "Pendiente de entrega"));
    }

    public List<Solicitud> listarPorEstado(String estado) {
        return SOLICITUDES.stream()
                .filter(s -> s.getEstado().equalsIgnoreCase(estado))
                .collect(Collectors.toList());
    }

    public int contarPorEstado(String estado) {
        return (int) SOLICITUDES.stream()
                .filter(s -> s.getEstado().equalsIgnoreCase(estado))
                .count();
    }

    public Solicitud buscarPorFolio(String folio) {
        return SOLICITUDES.stream()
                .filter(s -> s.getFolio().equalsIgnoreCase(folio))
                .findFirst()
                .orElse(null);
    }

    public List<Perito> listarPeritosActivos() {
        return PERITOS.stream()
                .filter(Perito::isDisponible)
                .sorted(Comparator.comparingInt(Perito::getCargaActiva)
                        .thenComparing(Perito::getNombreCompleto))
                .collect(Collectors.toList());
    }

    // Asignación automática (menor cargaActiva y orden alfabético A-Z)
    public boolean asignarAutomaticamente(String folio) {
        Solicitud sol = buscarPorFolio(folio);
        if (sol == null || !"Pendiente".equalsIgnoreCase(sol.getEstado())) return false;

        Perito elegido = PERITOS.stream()
                .filter(Perito::isDisponible)
                .filter(p -> p.getEspecialidadNombre().equalsIgnoreCase(sol.getMateriaEspecialidad()))
                .min(Comparator.comparingInt(Perito::getCargaActiva)
                        .thenComparing(Perito::getNombreCompleto))
                .orElse(
                        // Si no hay coincidencia exacta de especialidad, toma el disponible con menor carga
                        PERITOS.stream()
                                .filter(Perito::isDisponible)
                                .min(Comparator.comparingInt(Perito::getCargaActiva)
                                        .thenComparing(Perito::getNombreCompleto))
                                .orElse(null)
                );

        if (elegido == null) return false;

        sol.setEstado("En proceso");
        sol.setIdPeritoAsignado(elegido.getIdPerito());
        sol.setNombrePeritoAsignado(elegido.getNombreCompleto());
        elegido.setCargaActiva(elegido.getCargaActiva() + 1);
        return true;
    }

    // Reasignar perito (actualiza cargas y registra motivo)
    public boolean reasignarPerito(String folio, int idNuevoPerito, String motivo) {
        Solicitud sol = buscarPorFolio(folio);
        if (sol == null) return false;

        Perito nuevo = PERITOS.stream()
                .filter(p -> p.getIdPerito() == idNuevoPerito)
                .findFirst()
                .orElse(null);
        if (nuevo == null) return false;

        // Restar carga al perito anterior
        PERITOS.stream()
                .filter(p -> p.getIdPerito() == sol.getIdPeritoAsignado())
                .findFirst()
                .ifPresent(anterior -> anterior.setCargaActiva(Math.max(0, anterior.getCargaActiva() - 1)));

        // Sumar carga al nuevo perito
        nuevo.setCargaActiva(nuevo.getCargaActiva() + 1);
        sol.setIdPeritoAsignado(nuevo.getIdPerito());
        sol.setNombrePeritoAsignado(nuevo.getNombreCompleto());
        sol.setEstado("En proceso");
        return true;
    }

    // Cancelar solicitud
    public Solicitud cancelarSolicitud(String folio) {
        Solicitud sol = buscarPorFolio(folio);
        if (sol != null) {
            sol.setEstado("Cancelada");
        }
        return sol;
    }

    // Autorizar corrección de entrega
    public Solicitud autorizarCorreccion(String folio, String motivoDesbloqueo) {
        Solicitud sol = buscarPorFolio(folio);
        if (sol != null) {
            sol.setEstado("En proceso");
            sol.setFechaEntregaFormateada("Habilitada para corrección (" + motivoDesbloqueo + ")");
        }
        return sol;
    }
}