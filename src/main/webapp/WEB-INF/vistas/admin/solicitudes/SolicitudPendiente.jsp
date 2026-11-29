<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="utez.edu.mx.sagp.model.admin.Solicitud" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Solicitudes de audiencias - Administrador</title>
    <!-- Bootstrap CSS y Bootstrap Icons -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css">
    <!-- Hoja de estilos oficial del proyecto -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/estilos.css">
</head>
<body>

<div class="d-flex">
    <!-- AQUÍ SE INSERTA LA BARRA LATERAL REUTILIZABLE -->
    <jsp:include page="/WEB-INF/vistas/sidebar.jsp">
        <jsp:param name="seccionActiva" value="solicitudes" />
    </jsp:include>

    <!-- Contenido Principal -->
    <div class="flex-grow-1 fondo-crema d-flex flex-column">
        <!-- Barra superior institucional -->
        <div class="p-3 bg-white border-bottom d-flex justify-content-between header-top">
            <span class="texto-muted">Gestión y asignación de peritos judiciales</span>
            <div><span class="texto-verde fw-bold">MORELOS</span> <span class="texto-muted">/ Administrador</span></div>
        </div>

        <div class="p-5 flex-grow-1">
            <small class="texto-verde fw-bold" style="font-size: 0.75rem;">ADMINISTRACIÓN / SOLICITUDES DE AUDIENCIAS</small>
            <h2 class="fw-bold text-dark mt-2 mb-1">Solicitudes de audiencias</h2>
            <p class="texto-muted mb-4">Revisa cada solicitud antes de asignarla o cambiar su estado.</p>

            <!-- Filtros de Pestañas con contadores dinámicos -->
            <div class="mb-4 d-flex gap-2">
                <a href="${pageContext.request.contextPath}/solicitudes" class="btn btn-primario px-3">
                    Pendientes · ${totalPendientes != null ? totalPendientes : 0}
                </a>
                <a href="${pageContext.request.contextPath}/solicitudProceso" class="btn btn-secundario px-3">
                    En proceso · ${totalEnProceso != null ? totalEnProceso : 0}
                </a>
            </div>

            <!-- Tabla de Solicitudes -->
            <div class="card-custom mb-4 overflow-hidden">
                <table class="table table-custom table-hover align-middle mb-0" id="tablaSolicitudes">
                    <thead>
                    <tr>
                        <th class="ps-3">NÚMERO DE SOLICITUD</th>
                        <th>JUZGADO DE ORIGEN</th>
                        <th>MATERIA / ESPECIALIDAD</th>
                        <th>FECHA</th>
                        <th>ESTADO</th>
                    </tr>
                    </thead>
                    <tbody>
                    <%
                        List<Solicitud> solicitudes = (List<Solicitud>) request.getAttribute("listaSolicitudes");
                        String folioInicial = "";
                        if (solicitudes != null && !solicitudes.isEmpty()) {
                            folioInicial = solicitudes.get(0).getNumeroSolicitud();
                            for (int i = 0; i < solicitudes.size(); i++) {
                                Solicitud sol = solicitudes.get(i);
                                String estado = sol.getEstado() != null ? sol.getEstado() : "";
                                String claseBadge = estado.equalsIgnoreCase("En proceso") ? "badge-proceso" : "badge-pendiente";
                                String filaActiva = (i == 0) ? "table-active" : "";
                    %>
                    <tr class="fila-solicitud <%= filaActiva %>"
                        style="cursor: pointer;"
                        data-folio="<%= sol.getNumeroSolicitud() %>"
                        onclick="seleccionarSolicitud(this)">
                        <td class="ps-3 texto-verde fw-bold"><%= sol.getNumeroSolicitud() %></td>
                        <td><%= sol.getJuzgadoOrigen() %></td>
                        <td><%= sol.getMateriaEspecialidad() %></td>
                        <td class="texto-muted"><%= sol.getFecha() %></td>
                        <td><span class="badge <%= claseBadge %>"><%= estado %></span></td>
                    </tr>
                    <%
                            }
                        } else {
                    %>
                    <tr>
                        <td colspan="5" class="text-center py-4 texto-muted">No hay solicitudes pendientes disponibles.</td>
                    </tr>
                    <%
                        }
                    %>
                    </tbody>
                </table>
            </div>

            <!-- Panel de Acciones (solo se muestra si hay solicitudes pendientes) -->
            <% if (solicitudes != null && !solicitudes.isEmpty()) { %>
            <div class="card-custom p-4">
                <h6 class="fw-bold text-dark mb-3" id="tituloAcciones">Acciones · <%= folioInicial %></h6>
                <div class="d-flex gap-2 flex-wrap">
                    <!-- 1. Asignación automática (POST a SolicitudesPendientesServlet) -->
                    <form action="${pageContext.request.contextPath}/solicitudes" method="post" class="m-0">
                        <input type="hidden" name="folio" id="folioAuto" value="<%= folioInicial %>">
                        <button type="submit" class="btn btn-primario px-4 py-2 rounded-2">
                            Aceptar / Asignar automáticamente
                        </button>
                    </form>

                    <!-- 2. Asignación manual (GET enviando el folio seleccionado) -->
                    <a id="btnManual"
                       href="${pageContext.request.contextPath}/seleccionar-perito?folio=<%= folioInicial %>"
                       class="btn btn-secundario px-4 py-2 rounded-2">
                        Asignación manual
                    </a>

                    <!-- 3. Rechazar / Cancelar (POST a SolicitudCanceladaServlet) -->
                    <form action="${pageContext.request.contextPath}/solicitudCancelada" method="post" class="m-0"
                          onsubmit="return confirm('¿Seguro que deseas cancelar esta solicitud?');">
                        <input type="hidden" name="folio" id="folioCancelar" value="<%= folioInicial %>">
                        <button type="submit" class="btn btn-outline-danger px-4 py-2 rounded-2">
                            Rechazar / Cancelar
                        </button>
                    </form>
                </div>
            </div>
            <% } %>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
<script>
    const contextPath = '${pageContext.request.contextPath}';

    function seleccionarSolicitud(fila) {
        // Quitar resaltado de las demás filas y resaltar la seleccionada
        document.querySelectorAll('.fila-solicitud').forEach(tr => tr.classList.remove('table-active'));
        fila.classList.add('table-active');

        // Obtener el folio de la fila seleccionada
        const folio = fila.getAttribute('data-folio');

        // Actualizar el panel inferior de acciones
        document.getElementById('tituloAcciones').textContent = 'Acciones · ' + folio;
        document.getElementById('folioAuto').value = folio;
        document.getElementById('folioCancelar').value = folio;
        document.getElementById('btnManual').href = contextPath + '/seleccionar-perito?folio=' + encodeURIComponent(folio);
    }
</script>
</body>
</html>