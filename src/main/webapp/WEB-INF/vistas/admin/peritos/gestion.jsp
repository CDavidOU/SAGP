<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Gestión de peritos | SAGP</title>

    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/estilos.css">
</head>

<body class="bg-light" style="overflow-x: hidden;">
<div class="container-fluid p-0 d-flex">

    <!-- Menú lateral existente: se conserva sin cambios. -->
    <aside class="menu d-flex flex-column border-end"
           style="width:250px; height: 100vh; position: sticky; top: 0;">

        <jsp:include page="/WEB-INF/vistas/sidebar.jsp">
            <jsp:param name="seccionActiva" value="peritos"/>
        </jsp:include>

    </aside>

    <!-- Contenido principal. La topbar existente se conserva sin cambios. -->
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
            <div class="texto-verde fw-semibold mb-3">
                ADMINISTRADOR / MORELOS
            </div>

            <h1 class="fw-bold texto mb-2">
                Gestión de peritos
            </h1>

            <p class="texto-dorado mb-0">
                Consulta, registra y actualiza los perfiles del directorio estatal.
            </p>
        </div>

        <div class="px-4 mt-4 pb-4">
            <div class="card bg-white border-0 rounded-3 shadow-sm p-4">

                <c:if test="${not empty error}">
                    <div class="alert alerta-dorada" role="alert">
                        <c:out value="${error}"/>
                    </div>
                </c:if>

                <c:if test="${param.registro eq 'exitoso'}">
                    <div class="alert alerta-verde" role="status">
                        El perito se registró correctamente.
                    </div>
                </c:if>

                <c:if test="${param.actualizado eq 'true'}">
                    <div class="alert alerta-verde" role="status">
                        Los datos del perito se actualizaron correctamente.
                    </div>
                </c:if>

                <div class="d-flex justify-content-between align-items-end gap-3 flex-wrap mb-4">
                    <div class="flex-grow-1" style="max-width: 430px;">
                        <label class="form-label" for="buscar-perito">
                            Buscar perito
                        </label>
                        <input class="form-control"
                               id="buscar-perito"
                               name="buscar"
                               type="search"
                               value="<c:out value='${busqueda}'/>"
                               placeholder="Nombre, correo o especialidad"
                               autocomplete="off"
                               aria-controls="tabla-peritos">
                    </div>

                    <a href="${pageContext.request.contextPath}/admin/peritos/registrar"
                       class="btn btn-primario px-4 py-2">
                        <i class="bi bi-person-plus me-2" aria-hidden="true"></i>
                        Agregar nuevo perito
                    </a>
                </div>

                <div class="table-responsive">
                    <table class="table align-middle mb-2 texto">
                        <caption class="visually-hidden">
                            Directorio de peritos registrados y acciones disponibles.
                        </caption>

                        <thead class="table-light texto-muted">
                        <tr>
                            <th scope="col">ID</th>
                            <th scope="col">NOMBRE COMPLETO</th>
                            <th scope="col">MATERIA / ESPECIALIDAD</th>
                            <th scope="col">ESTADO</th>
                            <th scope="col" class="text-center">ACCIONES</th>
                        </tr>
                        </thead>

                        <tbody id="tabla-peritos">
                        <c:forEach var="perito" items="${peritos}">
                            <c:url var="urlPerfil" value="/admin/peritos/perfil">
                                <c:param name="id" value="${perito.idPerito}"/>
                            </c:url>

                            <tr class="fila-perito">
                                <td data-busqueda>
                                    <c:out value="${perito.idPerito}"/>
                                </td>

                                <td data-busqueda>
                                    <div class="fw-semibold texto-verde">
                                        <c:out value="${perito.nombreCompleto}"/>
                                    </div>
                                    <small class="texto-muted">
                                        <c:out value="${perito.correo}"/>
                                    </small>
                                </td>

                                <td data-busqueda>
                                    <c:choose>
                                        <c:when test="${not empty perito.especialidades}">
                                            <c:forEach var="especialidad"
                                                       items="${perito.especialidades}"
                                                       varStatus="estado">
                                                <c:if test="${not estado.first}"><br></c:if>
                                                <c:out value="${especialidad.materia}"/>
                                                /
                                                <c:out value="${especialidad.especialidad}"/>
                                            </c:forEach>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="texto-muted">Sin especialidades registradas</span>
                                        </c:otherwise>
                                    </c:choose>
                                </td>

                                <td data-busqueda>
                                    <c:choose>
                                        <c:when test="${perito.activo}">
                                            <span class="badge badge-proceso rounded-pill">Cuenta activa</span>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="badge badge-pendiente rounded-pill">Cuenta inactiva</span>
                                        </c:otherwise>
                                    </c:choose>
                                    <div class="mt-2 small">
                                        <c:choose>
                                            <c:when test="${perito.disponible}">
                                                <span class="texto-verde">Disponible para asignaciones</span>
                                            </c:when>
                                            <c:otherwise>
                                                <span class="texto-muted">No disponible para asignaciones</span>
                                            </c:otherwise>
                                        </c:choose>
                                    </div>
                                </td>

                                <td class="text-center">
                                    <div class="d-flex justify-content-center gap-2">
                                        <a href="${urlPerfil}"
                                           class="btn btn-secundario px-3 py-2"
                                           title="Editar perfil"
                                           aria-label="Editar perfil del perito">
                                            <i class="bi bi-pencil-square" aria-hidden="true"></i>
                                        </a>

                                        <a href="${urlPerfil}#estadoPerito"
                                           class="btn btn-secundario px-3 py-2"
                                           title="Administrar estado y disponibilidad"
                                           aria-label="Administrar estado y disponibilidad del perito">
                                            <i class="bi bi-toggles" aria-hidden="true"></i>
                                        </a>
                                    </div>
                                </td>
                            </tr>
                        </c:forEach>

                        <c:if test="${empty peritos}">
                            <tr id="sin-registros">
                                <td colspan="5" class="text-center py-4 texto-muted">
                                    No hay peritos registrados.
                                </td>
                            </tr>
                        </c:if>

                        <tr id="sin-coincidencias" hidden>
                            <td colspan="5" class="text-center py-4 texto-muted">
                                No se encontraron peritos con ese criterio.
                            </td>
                        </tr>
                        </tbody>
                    </table>
                </div>

                <p class="texto-muted small mb-0">
                    Usa el lápiz para editar los datos del perito o el segundo icono para administrar su estado y disponibilidad.
                </p>
                <span id="resultado-busqueda" class="visually-hidden" role="status" aria-live="polite"></span>
            </div>
        </div>

    </main>
</div>

<script>
    document.addEventListener("DOMContentLoaded", function () {
        const buscador = document.getElementById("buscar-perito");
        const tabla = document.getElementById("tabla-peritos");
        const mensaje = document.getElementById("sin-coincidencias");
        const resultado = document.getElementById("resultado-busqueda");

        if (!buscador || !tabla || !mensaje) return;

        function normalizar(texto) {
            return (texto || "")
                .normalize("NFD")
                .replace(/[\u0300-\u036f]/g, "")
                .toLowerCase()
                .replace(/\s+/g, " ")
                .trim();
        }

        const filas = Array.from(tabla.querySelectorAll(".fila-perito"));

        function filtrar() {
            const consulta = normalizar(buscador.value);
            let encontrados = 0;

            filas.forEach(function (fila) {
                const coincide = normalizar(fila.textContent).includes(consulta);
                fila.hidden = !coincide;
                if (coincide) encontrados++;
            });

            mensaje.hidden = filas.length === 0 || encontrados > 0;
            if (resultado) resultado.textContent = encontrados + " peritos encontrados.";
        }

        buscador.addEventListener("input", filtrar);
        filtrar();
    });
</script>

</body>
</html>
