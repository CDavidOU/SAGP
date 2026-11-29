<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Control de entregas | SAGP</title>

    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/estilos.css">
</head>

<body class="bg-light" style="overflow-x: hidden;">
<div class="container-fluid p-0 d-flex">

    <!--Izquierdo-->
    <aside class="menu d-flex flex-column border-end" style="width:250px; height: 100vh; position: sticky; top: 0;">
        <jsp:include page="/WEB-INF/vistas/sidebar.jsp">
            <jsp:param name="seccionActiva" value="solicitudes"/>
        </jsp:include>
    </aside>

    <!--Derecha-->
    <main class="fondo-crema" style="flex: 1">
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

        <div class="px-4 mt-4">
            <h3 class="texto">Control de entregas</h3>
            <p class="texto-dorado">Acceso exclusivo del administrador: ${solicitud.folio}</p>
        </div>

        <form action="${pageContext.request.contextPath}/correccionAceptada" method="post">
            <input type="hidden" name="folio" value="${solicitud.folio}">

            <div class="px-4 mt-4">
                <div class="shadow border rounded bg-white overflow-hidden p-4">
                    <h4 class="texto">Entrega Finalizada</h4>
                    <h2 class="texto-verde">${solicitud.nombrePeritoAsignado} · ${solicitud.materiaEspecialidad}</h2>
                    <small class="texto-muted d-block mb-3">
                        ${solicitud.rutaArchivoPdf != null ? solicitud.rutaArchivoPdf : 'Dictamen_pendiente.pdf'} <br>
                        Fecha y hora de término: ${solicitud.fechaEntregaFormateada != null ? solicitud.fechaEntregaFormateada : 'Pendiente de entrega'}
                    </small>
                    <label class="form-label texto" for="motivoDesbloqueo">Motivo de desbloqueo</label>
                    <input type="text" id="motivoDesbloqueo" name="motivoDesbloqueo" class="form-control" required
                           placeholder="Describa la corrección requerida...">
                </div>
            </div>

            <div class="px-4 mt-4">
                <div class="alerta-dorada p-3 rounded">
                    <h5 class="texto-dorado mb-1">Conservar trazabilidad</h5>
                    <p class="texto-dorado mb-0">Las autorizaciones y las versiones del PDF quedan en el historial de la entrega.</p>
                </div>
            </div>

            <div class="px-4 my-4">
                <div class="d-flex flex-wrap gap-3">
                    <button type="submit" class="btn btn-primario px-4">Autorizar corrección</button>
                    <a href="${pageContext.request.contextPath}/solicitudProceso" class="btn btn-secundario px-4">Volver a las solicitudes</a>
                </div>
            </div>
        </form>

    </main>

</div>
</body>
</html>