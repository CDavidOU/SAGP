<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="utez.edu.mx.sagp.model.admin.Solicitud" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Solicitudes en proceso | SAGP</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/estilos.css">
</head>
<body class="bg-light" style="overflow-x: hidden">

<div class="container-fluid p-0 d-flex">
    <!-- Izquierdo -->
    <aside class="menu d-flex flex-column border-end" style="width:250px; height: 100vh; position: sticky; top: 0;">
        <jsp:include page="/WEB-INF/vistas/sidebar.jsp">
            <jsp:param name="seccionActiva" value="solicitudes"/>
        </jsp:include>
    </aside>

    <main class="fondo-crema" style="flex: 1;">
        <div class="p-3 bg-white row">
            <div class="col-8">
                <p class="texto mb-0">
                    Gestión y asignación de peritos judiciales
                </p>
            </div>
            <div class="col-4">
                <p class="texto-verde fw-bold mb-1">
                    Administrador/Morelos
                </p>
            </div>
        </div>

        <div class="px-4 my-4">
            <h3 class="texto">Solicitudes en proceso</h3>
            <p class="texto-dorado">Peritajes activos y dictámenes que requieren seguimiento.</p>
        </div>

        <div class="px-4 my-4">
            <div class="d-flex flex-wrap gap-2">
                <a href="${pageContext.request.contextPath}/solicitudes" class="btn btn-secundario px-3">
                    Pendientes · ${totalPendientes != null ? totalPendientes : 0}
                </a>
                <a href="${pageContext.request.contextPath}/solicitudProceso" class="btn btn-primario px-3">
                    En proceso · ${totalEnProceso != null ? totalEnProceso : 0}
                </a>
            </div>
        </div>

        <div class="px-4 mt-4">
            <div class="border rounded bg-white overflow-hidden shadow">
                <table class="table table-hover mb-0 align-middle">
                    <thead class="table-light">
                    <tr>
                        <th scope="col" class="text-muted" style="font-size: 0.85rem; letter-spacing: 0.5px;">SOLICITUD</th>
                        <th scope="col" class="text-muted" style="font-size: 0.85rem; letter-spacing: 0.5px;">CLASIFICACIÓN</th>
                        <th scope="col" class="text-muted" style="font-size: 0.85rem; letter-spacing: 0.5px;">PERITO</th>
                        <th scope="col" class="text-muted" style="font-size: 0.85rem; letter-spacing: 0.5px;">FECHA DE INICIO</th>
                    </tr>
                    </thead>
                    <tbody>
                    <%
                        List<Solicitud> enProceso = (List<Solicitud>) request.getAttribute("listaSolicitudesProceso");
                        String folioInicial = "";
                        if (enProceso != null && !enProceso.isEmpty()) {
                            folioInicial = enProceso.get(0).getFolio();
                            for (int i = 0; i < enProceso.size(); i++) {
                                Solicitud sol = enProceso.get(i);
                                String filaActiva = (i == 0) ? "table-active" : "";
                    %>
                    <tr class="fila-proceso <%= filaActiva %>"
                        style="cursor: pointer;"
                        data-folio="<%= sol.getFolio() %>"
                        onclick="seleccionarProceso(this)">
                        <td class="texto-gris">
                            <a href="${pageContext.request.contextPath}/controlEntregas?folio=<%= sol.getFolio() %>" class="fw-bold text-decoration-none">
                                <%= sol.getFolio() %>
                            </a><br>
                            <%= sol.getMunicipioNombre() != null ? sol.getMunicipioNombre() : sol.getJuzgadoOrigen() %>
                        </td>
                        <td class="texto-gris"><%= sol.getMateriaEspecialidad() %></td>
                        <td class="texto-gris"><%= sol.getNombrePeritoAsignado() != null ? sol.getNombrePeritoAsignado() : "Sin asignar" %></td>
                        <td class="texto-gris"><%= sol.getFechaFormateada() %></td>
                    </tr>
                    <%
                            }
                        } else {
                    %>
                    <tr>
                        <td colspan="4" class="text-center py-4 texto-muted">No hay solicitudes en proceso actualmente.</td>
                    </tr>
                    <%
                        }
                    %>
                    </tbody>
                </table>
            </div>
        </div>

        <% if (enProceso != null && !enProceso.isEmpty()) { %>
        <div class="px-4 my-4">
            <div class="d-flex flex-wrap gap-3">
                <a id="btnReasignar"
                   href="${pageContext.request.contextPath}/admin/solicitudes/detalle-reasignacion?folio=<%= folioInicial %>"
                   class="btn btn-primario px-4">
                    Reasignar <%= folioInicial %>
                </a>
                <a id="btnControlEntrega"
                   href="${pageContext.request.contextPath}/controlEntregas?folio=<%= folioInicial %>"
                   class="btn btn-secundario px-4">
                    Gestionar entrega finalizada
                </a>
            </div>
        </div>
        <% } %>

    </main>
</div>

<script>
    const contextPath = '${pageContext.request.contextPath}';

    function seleccionarProceso(fila) {
        document.querySelectorAll('.fila-proceso').forEach(tr => tr.classList.remove('table-active'));
        fila.classList.add('table-active');

        const folio = fila.getAttribute('data-folio');
        const btnReasignar = document.getElementById('btnReasignar');
        const btnControl = document.getElementById('btnControlEntrega');

        btnReasignar.textContent = 'Reasignar ' + folio;
        btnReasignar.href = contextPath + '/admin/solicitudes/detalle-reasignacion?folio=' + encodeURIComponent(folio);
        btnControl.href = contextPath + '/controlEntregas?folio=' + encodeURIComponent(folio);
    }
</script>
</body>
</html>