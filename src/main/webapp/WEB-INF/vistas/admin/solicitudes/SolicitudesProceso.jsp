<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="utez.edu.mx.sagp.model.admin.Solicitud" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Solicitudes en proceso | SAGP</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/estilos.css?v=2">
</head>
<body>

<div class="d-flex">
    <!-- BARRA LATERAL REUTILIZABLE -->
    <jsp:include page="/WEB-INF/vistas/sidebar.jsp">
        <jsp:param name="seccionActiva" value="solicitudes"/>
    </jsp:include>

    <main class="fondo-crema" style="flex: 1;">
          <div class="p-3 bg-white row">
            <div class="col-8">
              <p class="texto mb-0">Gestión y asignación de peritos judiciales</p>
            </div>
            <div class="col-4">
              <p class="texto-verde fw-bold mb-1">Administrador/Morelos</p>
            </div>
          </div>

        <div class="p-5 flex-grow-1">
            <small class="texto-verde fw-bold" style="font-size: 0.75rem;">ADMINISTRACIÓN / SOLICITUDES DE AUDIENCIAS</small>
            <h2 class="texto">Solicitudes en proceso</h2>
            <p class="texto-dorado mb-4">Peritajes activos y dictámenes que requieren seguimiento.</p>

            <!-- Card principal unificada -->
            <div class="panel-peritos p-4 mb-4">
                <!-- Filtros de Pestañas -->
                <div class="mb-4 d-flex gap-2">
                    <a href="${pageContext.request.contextPath}/solicitudes" class="btn btn-secundario px-3">
                        Pendientes · ${totalPendientes != null ? totalPendientes : 0}
                    </a>
                    <a href="${pageContext.request.contextPath}/solicitudProceso" class="btn btn-primario px-3">
                        En proceso · ${totalEnProceso != null ? totalEnProceso : 0}
                    </a>
                </div>

                <!-- Tabla limpia -->
                <div class="table-responsive">
                    <table class="tabla-peritos" id="tablaSolicitudesProceso">
                        <thead>
                        <tr>
                            <th>SOLICITUD</th>
                            <th>CLASIFICACIÓN</th>
                            <th>PERITO</th>
                            <th>FECHA DE INICIO</th>
                            <th class="text-end">ACCIONES</th>
                        </tr>
                        </thead>
                        <tbody>
                        <%
                            List<Solicitud> enProceso = (List<Solicitud>) request.getAttribute("listaSolicitudesProceso");
                            if (enProceso != null && !enProceso.isEmpty()) {
                                for (Solicitud sol : enProceso) {
                                    String folioActual = sol.getFolio();
                        %>
                        <tr>
                            <td>
                                <a href="${pageContext.request.contextPath}/controlEntregas?folio=<%= folioActual %>"
                                   class="folio-link">
                                    <%= folioActual %>
                                </a><br>
                                <small class="texto-muted">
                                    <%= sol.getMunicipioNombre() != null ? sol.getMunicipioNombre() : sol.getJuzgadoOrigen() %>
                                </small>
                            </td>
                            <td><%= sol.getMateriaEspecialidad() %></td>
                            <td><%= sol.getNombrePeritoAsignado() != null ? sol.getNombrePeritoAsignado() : "Sin asignar" %></td>
                            <td class="texto-muted"><%= sol.getFechaFormateada() %></td>
                            <td>
                                <div class="d-flex justify-content-end gap-2 flex-nowrap">
                                    <!-- 1. Reasignar perito -->
                                    <a href="${pageContext.request.contextPath}/admin/solicitudes/detalle-reasignacion?folio=<%= folioActual %>"
                                       class="btn btn-primario btn-sm px-3 py-1 text-nowrap">
                                        Reasignar
                                    </a>

                                    <!-- 2. Gestionar entrega -->
                                    <a href="${pageContext.request.contextPath}/controlEntregas?folio=<%= folioActual %>"
                                       class="btn btn-secundario btn-sm px-3 py-1 text-nowrap">
                                        Gestionar entrega
                                    </a>
                                </div>
                            </td>
                        </tr>
                        <%
                                }
                            } else {
                        %>
                        <tr>
                            <td colspan="5" class="text-center py-4 texto-muted">No hay solicitudes en proceso actualmente.</td>
                        </tr>
                        <%
                            }
                        %>
                        </tbody>
                    </table>
                </div>

                <small class="texto-muted d-block mt-3" style="font-size: 0.8rem;">
                    Selecciona una acción para reasignar perito o gestionar la entrega finalizada de la solicitud.
                </small>
            </div>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>