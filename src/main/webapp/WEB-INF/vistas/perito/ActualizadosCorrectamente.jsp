<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Datos actualizados | SAGP</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/estilos.css">
</head>
<body class="bg-light" style="overflow-x: hidden;">

<div class="container-fluid p-0 d-flex">
    <!-- Izquierdo -->
    <aside class="menu d-flex flex-column border-end" style="width:250px; height: 100vh; position: sticky; top: 0;">
        <jsp:include page="/WEB-INF/vistas/sidebarPerito.jsp">
            <jsp:param name="seccionActiva" value="perfil"/>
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
            <h2 class="fw-bold texto-verde">Datos de contacto actualizados</h2>
            <p class="texto-dorado">El teléfono y el correo electrónico se guardaron correctamente.</p>
        </div>

        <div class="px-4 mb-4">
            <div class="alert alerta-verde p-3 shadow" role="status">
                <h5 class="fw-bold mb-1">Cambios guardados</h5>
                <p class="mb-0 text-muted" style="font-size: 0.95rem;">Tus nuevos datos de contacto ya aparecen en tu perfil.</p>
            </div>
            <div class="py-2">
                <a href="${pageContext.request.contextPath}/perfil" class="btn btn-primario">Volver a mi perfil</a>
            </div>
        </div>
    </main>
</div>
</body>
</html>
