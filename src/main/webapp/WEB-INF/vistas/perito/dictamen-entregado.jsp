<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Peritaje terminado</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/estilos.css">
</head>
<body class="bg-light" style="overflow-x: hidden;">

<div class="container-fluid p-0 d-flex">
    <!-- Izquierdo -->
    <aside class="menu d-flex flex-column border-end" style="width:250px; height: 100vh; position: sticky; top: 0;">
        <jsp:include page="/WEB-INF/vistas/sidebarPerito.jsp">
            <jsp:param name="seccionActiva" value="dictamenes" />
        </jsp:include>
    </aside>

    <main class="fondo-crema" style="flex: 1;">

        <div class="p-3 bg-white row">
            <div class="col-8">
                <p class="texto-gris mb-0">Gestión y asignación de peritos judiciales</p>
            </div>
            <div class="col-4">
                <p class="texto-verde fw-bold mb-1">Perito/Morelos</p>
            </div>
        </div>

        <div class="px-4 my-4">
            <h2 class="fw-bold texto-verde">Peritaje terminado</h2>
            <p class="texto-dorado"><c:out value="${caso.folio}"/> · Dictamen final recibido.</p>
        </div>

        <div class="px-4 mb-4">
            <div class="alert alerta-verde p-3 shadow" role="status">
                <h5 class="fw-bold mb-1">Entrega bloqueada para edición</h5>
                <p class="mb-0 text-muted" style="font-size: 0.95rem;">Para corregir, solicite autorización al administrador.</p>
            </div>
        </div>

        <div class="px-4 mb-4">
            <div class="card shadow border-0 rounded-3 bg-white">
                <div class="card-body">
                    <span class="badge badge-proceso rounded-pill mb-3"><c:out value="${dictamen.estadoRevision}"/></span>
                    <h5 class="fw-bold texto-verde mb-3" id="nombreDictamen"><c:out value="${dictamen.nombreArchivo}"/></h5>
                    <p class="texto small mb-0">Inicio</p>
                    <p class="fw-semibold texto-gris">${caso.fechaAsignacionTexto}</p>
                    <p class="texto small mb-0">Término</p>
                    <p class="fw-semibold texto-gris" id="terminoDictamen">${dictamen.fechaEntregaTexto}</p>
                    <c:if test="${not empty dictamen.observacionesPerito}">
                        <p class="texto small mb-0">Observaciones</p>
                        <p class="fw-semibold texto-gris"><c:out value="${dictamen.observacionesPerito}"/></p>
                    </c:if>
                    <p class="texto">Registrado al marcar el peritaje como terminado.</p>
                    <div class="d-flex flex-wrap gap-2">
                        <a class="btn btn-secundario" id="btnVerDictamen" href="${pageContext.request.contextPath}/vista-dictamen?id=${dictamen.idDictamen}">Ver dictamen</a>
                        <span title="Solo el administrador puede habilitar una corrección de la entrega">
                            <button class="btn btn-primario" type="button" disabled>Reemplazar PDF</button>
                        </span>
                    </div>
                    <p class="texto mt-3 mb-0">Solo el administrador puede habilitar una corrección de la entrega.</p>
                </div>
            </div>
        </div>

        <div class="px-4 pb-4">
            <a href="${pageContext.request.contextPath}/perito/asignaciones" class="btn btn-secundario">Volver a mis asignaciones</a>
        </div>
    </main>
</div>

</body>
</html>