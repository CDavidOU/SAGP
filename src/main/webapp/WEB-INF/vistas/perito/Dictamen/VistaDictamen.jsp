<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Vista del dictamen | SAGP</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/estilos.css">
</head>
<body class="bg-light" style="overflow-x: hidden;">

<div class="container-fluid p-0 d-flex">
    <!-- Izquierdo -->
    <aside class="menu d-flex flex-column border-end" style="width:250px; height: 100vh; position: sticky; top: 0;">
        <jsp:include page="/WEB-INF/vistas/sidebarPerito.jsp">
            <jsp:param name="seccionActiva" value="dictamenes"/>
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

        <c:choose>
            <c:when test="${empty dictamen}">
                <!-- Titulos -->
                <div class="px-4 my-4">
                    <h2 class="fw-bold texto-verde">Dictámenes</h2>
                    <p class="texto-dorado">Aún no has entregado dictámenes.</p>
                </div>
                <div class="px-4 mb-4">
                    <div class="alert alerta-verde p-3 shadow">
                        <h5 class="fw-bold mb-1">Sin dictámenes por mostrar</h5>
                        <p class="mb-0 text-muted" style="font-size: 0.95rem;">Cuando marques un peritaje como terminado, aquí podrás consultar el PDF entregado.</p>
                    </div>
                    <div class="py-2">
                        <a href="${pageContext.request.contextPath}/perito/asignaciones" class="btn btn-secundario">Ir a mis asignaciones</a>
                    </div>
                </div>
            </c:when>
            <c:otherwise>
                <!-- Titulos -->
                <div class="px-4 my-4">
                    <h2 class="fw-bold texto-verde"><c:out value="${dictamen.nombreArchivo}"/></h2>
                    <p class="texto-dorado">PDF · Entregado el ${dictamen.fechaEntregaTexto} · <c:out value="${dictamen.estadoRevision}"/></p>
                </div>

                <!-- Datos del caso -->
                <div class="px-4 mb-4">
                    <div class="card shadow border-0 rounded-3 bg-white">
                        <div class="card-body">
                            <h5 class="fw-bold texto-verde mb-3">Dictamen pericial · <c:out value="${caso.especialidad}"/></h5>
                            <div class="row g-3">
                                <div class="col-md-4">
                                    <p class="texto small mb-0">Folio</p>
                                    <p class="fw-semibold texto-gris mb-0"><c:out value="${caso.folio}"/></p>
                                </div>
                                <div class="col-md-4">
                                    <p class="texto small mb-0">Expediente</p>
                                    <p class="fw-semibold texto-gris mb-0"><c:out value="${caso.numeroExpediente}"/></p>
                                </div>
                                <div class="col-md-4">
                                    <p class="texto small mb-0">Juzgado</p>
                                    <p class="fw-semibold texto-gris mb-0"><c:out value="${caso.juzgadoOrigen}"/></p>
                                </div>
                            </div>
                            <c:if test="${not empty dictamen.comentariosAdmin}">
                                <p class="texto small mt-3 mb-0">Comentarios del administrador</p>
                                <p class="fw-semibold texto-gris mb-0"><c:out value="${dictamen.comentariosAdmin}"/></p>
                            </c:if>
                        </div>
                    </div>
                </div>

                <!-- Previsualizador del PDF real -->
                <div class="px-4 mb-4">
                    <c:choose>
                        <c:when test="${archivoDisponible}">
                            <iframe class="w-100 border rounded-3 shadow-sm bg-white" style="height: 70vh;"
                                    title="Dictamen en PDF"
                                    src="${pageContext.request.contextPath}/perito/dictamen/archivo?id=${dictamen.idDictamen}"></iframe>
                        </c:when>
                        <c:otherwise>
                            <div class="alert alerta-dorada p-3 shadow" role="status">
                                <h5 class="fw-bold mb-1">Archivo no disponible</h5>
                                <p class="mb-0" style="font-size: 0.95rem;">El PDF de este dictamen no está en el servidor (los dictámenes de prueba no tienen archivo).</p>
                            </div>
                        </c:otherwise>
                    </c:choose>
                </div>

                <div class="px-4 pb-4">
                    <a href="${pageContext.request.contextPath}/perito/dictamen-entregado?id=${dictamen.idDictamen}" class="btn btn-secundario">Volver al dictamen</a>
                </div>
            </c:otherwise>
        </c:choose>
    </main>
</div>
</body>
</html>