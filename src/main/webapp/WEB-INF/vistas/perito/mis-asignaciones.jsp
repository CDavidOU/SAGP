<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Mis asignaciones | SAGP</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/estilos.css">
</head>
<body class="bg-light" style="overflow-x: hidden;">

<div class="container-fluid p-0 d-flex">
    <!-- Izquierdo -->
    <aside class="menu d-flex flex-column border-end" style="width:250px; height: 100vh; position: sticky; top: 0;">
        <jsp:include page="/WEB-INF/vistas/sidebarPerito.jsp">
            <jsp:param name="seccionActiva" value="asignaciones"/>
        </jsp:include>
    </aside>

    <!-- Derecha -->
    <main class="fondo-crema" style="flex: 1;">

        <div class="p-3 bg-white row">
            <div class="col-8">
                <p class="texto-gris mb-0">Gestión y asignación de peritos judiciales</p>
            </div>
            <div class="col-4">
                <p class="texto-verde fw-bold mb-1">Perito/Morelos</p>
            </div>
        </div>

        <!-- Titulos -->
        <div class="px-4 my-4">
            <h2 class="fw-bold texto-verde">Mis asignaciones</h2>
            <p class="texto-dorado">Buen día, <c:out value="${perfil.nombre}"/>. Consulta tus asignaciones y entrega los dictámenes finales.</p>
        </div>

        <!-- Tarjetas -->
        <div class="px-4 mb-4">
            <div class="row g-3">
                <div class="col-md-3">
                    <div class="card shadow border-0 rounded-3 h-100 bg-white">
                        <div class="card-body">
                            <p class="texto mb-2">Peritajes en proceso</p>
                            <h1 class="texto-verde fw-bold" style="font-size: 3rem;">${enProceso}</h1>
                            <small class="text-muted">Pendientes de entregar dictamen</small>
                        </div>
                    </div>
                </div>
                <div class="col-md-3">
                    <div class="card shadow border-0 rounded-3 h-100 bg-white">
                        <div class="card-body">
                            <p class="texto mb-2">Dictámenes entregados</p>
                            <h1 class="texto-verde fw-bold" style="font-size: 3rem;">${entregados}</h1>
                            <small class="text-muted">Peritajes terminados</small>
                        </div>
                    </div>
                </div>
                <div class="col-md-3">
                    <div class="card shadow border-0 rounded-3 h-100 bg-white">
                        <div class="card-body">
                            <p class="texto mb-2">Tu cobertura</p>
                            <h1 class="texto-verde fw-bold" style="font-size: 2rem;">Todo Morelos</h1>
                            <small class="text-muted">Todos los municipios</small>
                        </div>
                    </div>
                </div>

                <div class="px-3 mt-4">
                    <div class="alert alerta-verde p-3 shadow">
                        <h5 class="fw-bold mb-1">Cada entrega cierra un peritaje</h5>
                        <p class="mb-0 text-muted" style="font-size: 0.95rem;">Selecciona una asignación para ver su detalle. Carga el dictamen final en PDF; la fecha y hora de término se registran al completar la entrega.</p>
                    </div>
                </div>

                <!-- Tabla con TODAS las asignaciones del perito -->
                <div class="px-3 mt-4">
                    <div class="border rounded bg-white overflow-hidden shadow-sm">
                        <table class="table mb-0 align-middle">
                            <thead class="table-light">
                            <tr>
                                <th scope="col" class="text-muted" style="font-size: 0.85rem; letter-spacing: 0.5px;">FOLIO / EXPEDIENTE</th>
                                <th scope="col" class="text-muted" style="font-size: 0.85rem; letter-spacing: 0.5px;">JUZGADO</th>
                                <th scope="col" class="text-muted" style="font-size: 0.85rem; letter-spacing: 0.5px;">CLASIFICACIÓN</th>
                                <th scope="col" class="text-muted" style="font-size: 0.85rem; letter-spacing: 0.5px;">INICIO</th>
                                <th scope="col" class="text-muted" style="font-size: 0.85rem; letter-spacing: 0.5px;">ESTADO</th>
                                <th scope="col" class="text-muted" style="font-size: 0.85rem; letter-spacing: 0.5px;">ACCIÓN</th>
                            </tr>
                            </thead>
                            <tbody>
                            <c:forEach var="a" items="${asignaciones}">
                                <tr>
                                    <td class="texto-gris">
                                        <span class="d-block"><c:out value="${a.folio}"/></span>
                                        <small class="text-muted"><c:out value="${a.numeroExpediente}"/></small>
                                    </td>
                                    <td class="texto-gris"><c:out value="${a.materia}"/> · <c:out value="${a.municipio}"/></td>
                                    <td class="texto-gris"><c:out value="${a.materia}"/> / <c:out value="${a.especialidad}"/></td>
                                    <td class="texto-gris">${a.fechaAsignacionDia}<br><small class="text-muted">${a.fechaAsignacionHora}</small></td>
                                    <td>
                                        <c:choose>
                                            <c:when test="${a.entregado}">
                                                <span class="badge badge-pendiente">Entregado</span>
                                            </c:when>
                                            <c:otherwise>
                                                <span class="badge badge-proceso">En proceso</span>
                                            </c:otherwise>
                                        </c:choose>
                                    </td>
                                    <td>
                                        <a class="btn btn-secundario btn-sm"
                                           href="${pageContext.request.contextPath}/perito/detalle-caso?id=${a.idSolicitud}">Ver detalle</a>
                                    </td>
                                </tr>
                            </c:forEach>
                            <c:if test="${empty asignaciones}">
                                <tr>
                                    <td colspan="6" class="text-center text-muted py-4">Todavía no tienes asignaciones.</td>
                                </tr>
                            </c:if>
                            </tbody>
                        </table>
                    </div>
                </div>
            </div>
        </div>
    </main>
</div>
</body>
</html>