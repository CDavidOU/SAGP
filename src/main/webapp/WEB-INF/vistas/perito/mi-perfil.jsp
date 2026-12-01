<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Mi perfil | SAGP</title>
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
            <h2 class="fw-bold texto-verde">Mi perfil</h2>
            <p class="texto-dorado">Actualice los datos de contacto y proteja el acceso a su cuenta.</p>
        </div>

        <!-- Datos de contacto -->
        <div class="px-4 mb-4">
            <div class="card shadow border-0 rounded-3 bg-white">
                <div class="card-body">
                    <h5 class="fw-bold texto-verde mb-1"><c:out value="${perfil.nombreCompleto}"/></h5>
                    <p class="texto mb-3"><c:out value="${perfil.materia}"/> / <c:out value="${perfil.especialidad}"/></p>

                    <c:if test="${not empty error}">
                        <div class="alert alert-danger py-2" role="alert"><c:out value="${error}"/></div>
                    </c:if>

                    <form id="formContacto" method="post" action="${pageContext.request.contextPath}/perfil">
                        <div class="row g-3">
                            <div class="col-md-6">
                                <label class="form-label texto small" for="correo">Correo electrónico</label>
                                <input class="form-control" type="email" id="correo" name="correo" maxlength="100" required
                                       value="<c:out value="${empty correoEscrito ? perfil.correo : correoEscrito}"/>">
                            </div>
                            <div class="col-md-6">
                                <label class="form-label texto small" for="telefono">Teléfono</label>
                                <input class="form-control" type="tel" id="telefono" name="telefono" pattern="[0-9 +()\-]{7,20}" required
                                       value="<c:out value="${empty telefonoEscrito ? perfil.telefono : telefonoEscrito}"/>">
                            </div>
                        </div>
                        <button class="btn btn-primario mt-3" type="submit">Guardar datos de contacto</button>
                    </form>
                </div>
            </div>
        </div>

        <!-- Cambiar contraseña: botón que abre el cuadro de abajo -->
        <div class="px-4 mb-4">
            <div class="card shadow border-0 rounded-3 bg-white">
                <div class="card-body">
                    <h5 class="fw-bold texto-verde mb-1">Cambiar contraseña</h5>
                    <p class="texto mb-3">Actualice su contraseña de acceso al sistema.</p>
                    <button class="btn btn-secundario" type="button" id="btnMostrarContrasena"
                            aria-controls="cuadroContrasena" aria-expanded="${mostrarContrasena ? 'true' : 'false'}">
                        Cambiar contraseña
                    </button>
                </div>
            </div>
        </div>

        <!-- Cuadro de contraseña (oculto hasta dar clic en "Cambiar contraseña") -->
        <div class="px-4 mb-4 ${mostrarContrasena ? '' : 'd-none'}" id="cuadroContrasena">
            <div class="card shadow border-0 rounded-3 bg-white">
                <div class="card-body">
                    <h5 class="fw-bold texto-verde mb-1">Seguridad de la cuenta</h5>
                    <p class="texto mb-3">Ingresa tu contraseña actual y confirma la nueva.</p>

                    <c:if test="${not empty errorContrasena}">
                        <div class="alert alert-danger py-2" role="alert"><c:out value="${errorContrasena}"/></div>
                    </c:if>

                    <form id="formContrasena" method="post" action="${pageContext.request.contextPath}/cambiarcontrasena">
                        <div class="row g-3">
                            <div class="col-md-4">
                                <label class="form-label texto small" for="actual">Contraseña actual</label>
                                <input type="password" class="form-control" id="actual" name="actual" required autocomplete="current-password">
                            </div>
                            <div class="col-md-4">
                                <label class="form-label texto small" for="nueva">Nueva contraseña</label>
                                <input type="password" class="form-control" id="nueva" name="nueva" required minlength="8" autocomplete="new-password">
                            </div>
                            <div class="col-md-4">
                                <label class="form-label texto small" for="confirmaNueva">Confirmar nueva contraseña</label>
                                <input type="password" class="form-control" id="confirmaNueva" name="confirmaNueva" required minlength="8" autocomplete="new-password">
                            </div>
                        </div>
                        <small class="text-muted d-block mt-2">Use una contraseña distinta a la actual, de al menos 8 caracteres con letras y números.</small>
                        <div class="mt-3">
                            <button type="submit" class="btn btn-primario">Actualizar contraseña</button>
                            <button type="button" class="btn btn-secundario ms-2" id="btnCancelarContrasena">Cancelar</button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </main>
</div>

<script src="${pageContext.request.contextPath}/assets/js/mi-perfil.js"></script>
</body>
</html>