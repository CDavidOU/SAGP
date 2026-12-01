<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Perfil del perito | SAGP</title>

    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">

    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/estilos.css">
</head>

<body class="bg-light" style="overflow-x:hidden;">

<div class="container-fluid p-0 d-flex">

    <!-- SIDEBAR -->
    <aside class="menu d-flex flex-column border-end"
           style="width:250px; height:100vh; position:sticky; top:0;">

        <jsp:include page="/WEB-INF/vistas/sidebar.jsp">
            <jsp:param name="seccionActiva" value="peritos"/>
        </jsp:include>

    </aside>

    <!-- CONTENIDO PRINCIPAL -->
    <main class="fondo-crema" style="flex:1;">

        <!-- TOPBAR -->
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

        <!-- ENCABEZADO -->
        <div class="px-4 my-4 pb-4">

            <div class="texto-verde fw-semibold mb-3">
                ADMINISTRADOR / MORELOS
            </div>

            <div class="d-flex justify-content-between align-items-start flex-wrap gap-3 mb-4">

                <div>

                    <h1 class="texto-verde fw-bold mb-2">
                        <c:out value="${perito.nombreCompleto}"/>
                    </h1>

                    <p class="texto-dorado mb-0">
                        ID de perito:
                        <c:out value="${perito.idPerito}"/>
                        · Datos personales, especialidades y seguimiento de casos.
                    </p>

                </div>

                <a class="btn btn-secundario"
                   href="${pageContext.request.contextPath}/admin/peritos">

                    <i class="bi bi-arrow-left me-2" aria-hidden="true"></i>
                    Volver al directorio

                </a>

            </div>

            <!-- MENSAJES -->
            <c:if test="${not empty error}">
                <div class="alert alerta-dorada mb-4" role="alert">
                    <c:out value="${error}"/>
                </div>
            </c:if>

            <c:if test="${param.actualizado eq 'true'}">
                <div class="alert alerta-verde mb-4" role="status">
                    Los datos del perito se actualizaron correctamente.
                </div>
            </c:if>

            <c:if test="${param.estadoActualizado eq 'true'}">
                <div class="alert alerta-verde mb-4" role="status">
                    El estado del perito se actualizó correctamente.
                </div>
            </c:if>

            <!-- ====================================== -->
            <!-- DATOS PERSONALES -->
            <!-- ====================================== -->

            <section class="card bg-white border-0 rounded-3 shadow-sm p-4 mb-4">

                <h2 class="h4 texto-verde mb-4">
                    Datos del perito
                </h2>

                <form action="${pageContext.request.contextPath}/admin/peritos/perfil"
                      method="POST"
                      id="formActualizarPerito">

                    <input type="hidden"
                           name="id"
                           value="<c:out value='${perito.idPerito}'/>">

                    <input type="hidden"
                           name="accion"
                           value="actualizar">

                    <div class="row g-3">

                        <div class="col-12 col-lg-6">

                            <label class="form-label" for="nombre">
                                Nombre(s) *
                            </label>

                            <input class="form-control"
                                   id="nombre"
                                   name="nombre"
                                   type="text"
                                   maxlength="100"
                                   value="<c:out value='${perito.nombre}'/>"
                                   required>

                        </div>

                        <div class="col-12 col-lg-6">

                            <label class="form-label" for="apellidos">
                                Apellidos *
                            </label>

                            <input class="form-control"
                                   id="apellidos"
                                   name="apellidos"
                                   type="text"
                                   maxlength="150"
                                   value="<c:out value='${perito.apellidos}'/>"
                                   required>

                        </div>

                        <div class="col-12 col-lg-6">

                            <label class="form-label" for="correo">
                                Correo electrónico *
                            </label>

                            <input class="form-control"
                                   id="correo"
                                   name="correo"
                                   type="email"
                                   maxlength="320"
                                   value="<c:out value='${perito.correo}'/>"
                                   required>

                        </div>

                        <div class="col-12 col-lg-6">

                            <label class="form-label" for="telefono">
                                Teléfono
                            </label>

                            <input class="form-control"
                                   id="telefono"
                                   name="telefono"
                                   type="tel"
                                   maxlength="10"
                                   pattern="[0-9]{10}"
                                   value="<c:out value='${perito.telefono}'/>">

                            <small class="texto-muted">
                                10 dígitos, sin espacios ni guiones.
                            </small>

                        </div>

                        <div class="col-12 col-lg-6">

                            <label class="form-label" for="numeroCedula">
                                Cédula profesional *
                            </label>

                            <input class="form-control"
                                   id="numeroCedula"
                                   name="numeroCedula"
                                   type="text"
                                   maxlength="40"
                                   value="<c:out value='${perito.numeroCedula}'/>"
                                   required>

                        </div>

                        <div class="col-12 col-lg-6">

                            <label class="form-label" for="idMunicipio">
                                Municipio *
                            </label>

                            <select class="form-select"
                                    id="idMunicipio"
                                    name="idMunicipio"
                                    required>

                                <option value="">
                                    Selecciona un municipio
                                </option>

                                <c:forEach var="municipio" items="${municipios}">

                                    <option value="<c:out value='${municipio.idMunicipio}'/>"
                                            <c:if test="${municipio.idMunicipio eq perito.idMunicipio}">
                                                selected
                                            </c:if>>

                                        <c:out value="${municipio.nombre}"/>

                                    </option>

                                </c:forEach>

                            </select>

                        </div>

                    </div>

                    <hr class="my-4">

                    <!-- ====================================== -->
                    <!-- ESPECIALIDADES -->
                    <!-- ====================================== -->

                    <div class="d-flex justify-content-between align-items-start flex-wrap gap-2 mb-3">

                        <div>

                            <h3 class="h5 texto-verde mb-1">
                                Materias y especialidades
                            </h3>

                            <p class="texto-muted small mb-0">
                                Administra las combinaciones que el perito puede atender.
                            </p>

                        </div>

                        <button type="button"
                                class="btn btn-secundario"
                                id="btnAgregarEspecialidad">

                            <i class="bi bi-plus-lg me-2" aria-hidden="true"></i>
                            Agregar combinación

                        </button>

                    </div>

                    <!-- COMBINACIONES ACTUALES -->
                    <div id="contenedor-especialidades">

                        <c:forEach var="esp" items="${perito.especialidades}">

                            <div class="row g-2 align-items-end mb-3 fila-especialidad">

                                <div class="col-12 col-lg-5">

                                    <label class="form-label">
                                        Materia *
                                    </label>

                                    <select class="form-select selector-materia"
                                            name="idMaterias"
                                            required>

                                        <option value="">
                                            Selecciona una materia
                                        </option>

                                        <c:forEach var="materia" items="${materias}">

                                            <option value="<c:out value='${materia.idMateria}'/>"
                                                    <c:if test="${materia.idMateria eq esp.idMateria}">
                                                        selected
                                                    </c:if>>

                                                <c:out value="${materia.nombre}"/>

                                            </option>

                                        </c:forEach>

                                    </select>

                                </div>

                                <div class="col-12 col-lg-5">

                                    <label class="form-label">
                                        Especialidad *
                                    </label>

                                    <select class="form-select selector-especialidad"
                                            name="idEspecialidades"
                                            required>

                                        <option value="">
                                            Selecciona una especialidad
                                        </option>

                                        <c:forEach var="especialidad" items="${especialidades}">

                                            <option value="<c:out value='${especialidad.idEspecialidad}'/>"
                                                    data-materia-id="<c:out value='${especialidad.idMateria}'/>"
                                                    <c:if test="${especialidad.idEspecialidad eq esp.idEspecialidad}">
                                                        selected
                                                    </c:if>>

                                                <c:out value="${especialidad.nombre}"/>

                                            </option>

                                        </c:forEach>

                                    </select>

                                </div>

                                <div class="col-12 col-lg-2">

                                    <button type="button"
                                            class="btn btn-secundario w-100"
                                            data-quitar-especialidad
                                            title="Eliminar combinación"
                                            aria-label="Eliminar combinación">

                                        <i class="bi bi-trash" aria-hidden="true"></i>

                                    </button>

                                </div>

                            </div>

                        </c:forEach>

                    </div>

                    <!-- PLANTILLA PARA AGREGAR COMBINACIONES -->
                    <template id="plantilla-especialidad">

                        <div class="row g-2 align-items-end mb-3 fila-especialidad">

                            <div class="col-12 col-lg-5">

                                <label class="form-label">
                                    Materia *
                                </label>

                                <select class="form-select selector-materia"
                                        name="idMaterias"
                                        required>

                                    <option value="">
                                        Selecciona una materia
                                    </option>

                                    <c:forEach var="materia" items="${materias}">

                                        <option value="<c:out value='${materia.idMateria}'/>">
                                            <c:out value="${materia.nombre}"/>
                                        </option>

                                    </c:forEach>

                                </select>

                            </div>

                            <div class="col-12 col-lg-5">

                                <label class="form-label">
                                    Especialidad *
                                </label>

                                <select class="form-select selector-especialidad"
                                        name="idEspecialidades"
                                        required>

                                    <option value="">
                                        Selecciona una especialidad
                                    </option>

                                    <c:forEach var="especialidad" items="${especialidades}">

                                        <option value="<c:out value='${especialidad.idEspecialidad}'/>"
                                                data-materia-id="<c:out value='${especialidad.idMateria}'/>">

                                            <c:out value="${especialidad.nombre}"/>

                                        </option>

                                    </c:forEach>

                                </select>

                            </div>

                            <div class="col-12 col-lg-2">

                                <button type="button"
                                        class="btn btn-secundario w-100"
                                        data-quitar-especialidad
                                        title="Eliminar combinación"
                                        aria-label="Eliminar combinación">

                                    <i class="bi bi-trash" aria-hidden="true"></i>

                                </button>

                            </div>

                        </div>

                    </template>

                    <div id="errorEspecialidades"
                         class="alert alerta-dorada mt-3 mb-0"
                         role="alert"
                         hidden>

                    </div>

                    <div class="d-flex flex-wrap gap-2 mt-4">

                        <button class="btn btn-primario px-4" type="submit">

                            <i class="bi bi-floppy me-2" aria-hidden="true"></i>
                            Guardar cambios

                        </button>

                    </div>

                </form>

            </section>

            <!-- ====================================== -->
            <!-- ESTADO DE LA CUENTA -->
            <!-- ====================================== -->

            <section class="card bg-white border-0 rounded-3 shadow-sm p-4 mb-4">

                <h2 class="h5 texto-verde mb-3">
                    Estado de la cuenta
                </h2>

                <div class="row align-items-center g-3">

                    <div class="col-12 col-lg-8">

                        <p class="texto mb-1">
                            Controla si el perito puede iniciar sesión en el sistema.
                        </p>

                        <small class="texto-muted">
                            Al desactivar la cuenta, el perito dejará de recibir nuevas asignaciones.
                        </small>

                    </div>

                    <div class="col-12 col-lg-4">

                        <form action="${pageContext.request.contextPath}/admin/peritos/perfil"
                              method="POST"
                              class="d-flex align-items-center gap-3">

                            <input type="hidden"
                                   name="id"
                                   value="<c:out value='${perito.idPerito}'/>">

                            <input type="hidden"
                                   name="accion"
                                   value="actualizarEstadoCuenta">

                            <div class="form-check form-switch mb-0">

                                <input class="form-check-input"
                                       type="checkbox"
                                       role="switch"
                                       id="estadoCuenta"
                                       name="activo"
                                       value="true"
                                <c:if test="${perito.activo}">
                                       checked
                                </c:if>
                                       onchange="this.form.requestSubmit()">

                                <label class="form-check-label texto-verde fw-semibold"
                                       for="estadoCuenta">

                                    <c:choose>

                                        <c:when test="${perito.activo}">
                                            Cuenta activa
                                        </c:when>

                                        <c:otherwise>
                                            Cuenta inactiva
                                        </c:otherwise>

                                    </c:choose>

                                </label>

                            </div>

                        </form>

                    </div>

                </div>

                <c:if test="${not empty perito.fechaBaja}">

                    <p class="texto-muted small mt-3 mb-0">
                        Fecha de baja:
                        <c:out value="${perito.fechaBaja}"/>
                    </p>

                </c:if>

            </section>

            <!-- ====================================== -->
            <!-- DISPONIBILIDAD -->
            <!-- ====================================== -->

            <section class="card bg-white border-0 rounded-3 shadow-sm p-4 mb-4"
                     id="estadoPerito">

                <h2 class="h5 texto-verde mb-3">
                    Disponibilidad para asignaciones
                </h2>

                <div class="row align-items-center g-3">

                    <div class="col-12 col-lg-8">

                        <p class="texto mb-1">
                            Indica si el perito puede recibir nuevas solicitudes.
                        </p>

                        <small class="texto-muted">
                            La carga activa se consulta desde las asignaciones registradas.
                        </small>

                    </div>

                    <div class="col-12 col-lg-4">

                        <form action="${pageContext.request.contextPath}/admin/peritos/perfil"
                              method="POST"
                              class="d-flex align-items-center gap-3">

                            <input type="hidden"
                                   name="id"
                                   value="<c:out value='${perito.idPerito}'/>">

                            <input type="hidden"
                                   name="accion"
                                   value="actualizarDisponibilidad">

                            <div class="form-check form-switch mb-0">

                                <input class="form-check-input"
                                       type="checkbox"
                                       role="switch"
                                       id="disponibilidadPerito"
                                       name="disponible"
                                       value="true"
                                <c:if test="${perito.disponible}">
                                       checked
                                </c:if>
                                <c:if test="${not perito.activo}">
                                       disabled
                                </c:if>
                                       onchange="this.form.requestSubmit()">

                                <label class="form-check-label texto-verde fw-semibold"
                                       for="disponibilidadPerito">

                                    <c:choose>

                                        <c:when test="${perito.disponible}">
                                            Disponible
                                        </c:when>

                                        <c:otherwise>
                                            No disponible
                                        </c:otherwise>

                                    </c:choose>

                                </label>

                            </div>

                        </form>

                    </div>

                </div>

            </section>

            <!-- ====================================== -->
            <!-- HISTORIAL DE ASIGNACIONES -->
            <!-- ====================================== -->

            <section aria-labelledby="titulo-casos">

                <h2 class="h4 texto-verde mb-4" id="titulo-casos">
                    Casos / Peritajes históricos y activos
                </h2>

                <div class="table-responsive bg-white border rounded-3 shadow-sm">

                    <table class="table align-middle mb-0 texto">

                        <caption class="visually-hidden">
                            Historial de asignaciones del perito.
                        </caption>

                        <thead class="table-light texto-muted">

                        <tr>

                            <th scope="col">
                                FOLIO / EXPEDIENTE
                            </th>

                            <th scope="col">
                                JUZGADO
                            </th>

                            <th scope="col">
                                ESTADO DE SOLICITUD
                            </th>

                            <th scope="col">
                                FECHA DE ASIGNACIÓN
                            </th>

                            <th scope="col">
                                ASIGNACIÓN
                            </th>

                        </tr>

                        </thead>

                        <tbody>

                        <c:forEach var="asignacion" items="${historialAsignaciones}">

                            <tr>

                                <td>

                                    <strong>
                                        <c:out value="${asignacion.folio}"/>
                                    </strong>

                                    <br>

                                    <small class="texto-muted">
                                        <c:out value="${asignacion.numeroExpediente}"/>
                                    </small>

                                </td>

                                <td>
                                    <c:out value="${asignacion.juzgadoOrigen}"/>
                                </td>

                                <td>
                                    <c:out value="${asignacion.estadoSolicitud}"/>
                                </td>

                                <td>
                                    <c:out value="${asignacion.fechaAsignacion}"/>
                                </td>

                                <td>

                                    <c:choose>

                                        <c:when test="${asignacion.activa}">

                                            <span class="badge badge-proceso rounded-pill">
                                                Activa
                                            </span>

                                        </c:when>

                                        <c:otherwise>

                                            <span class="badge badge-pendiente rounded-pill">
                                                Histórica
                                            </span>

                                        </c:otherwise>

                                    </c:choose>

                                </td>

                            </tr>

                        </c:forEach>

                        <c:if test="${empty historialAsignaciones}">

                            <tr>

                                <td colspan="5"
                                    class="text-center py-4 texto-muted">

                                    No hay información de asignaciones disponible para este perito.

                                </td>

                            </tr>

                        </c:if>

                        </tbody>

                    </table>

                </div>

            </section>

        </div>

    </main>

</div>

<!-- ====================================== -->
<!-- JAVASCRIPT -->
<!-- ====================================== -->

<script>

    document.addEventListener("DOMContentLoaded", function () {

        const contenedor = document.getElementById("contenedor-especialidades");
        const plantilla = document.getElementById("plantilla-especialidad");
        const botonAgregar = document.getElementById("btnAgregarEspecialidad");
        const formulario = document.getElementById("formActualizarPerito");
        const error = document.getElementById("errorEspecialidades");

        if (!contenedor || !plantilla || !botonAgregar || !formulario) {
            return;
        }

        // FILTRAR ESPECIALIDADES POR MATERIA
        function configurarFila(fila) {

            const selectorMateria = fila.querySelector(".selector-materia");
            const selectorEspecialidad = fila.querySelector(".selector-especialidad");

            if (!selectorMateria || !selectorEspecialidad) {
                return;
            }

            function filtrarEspecialidades() {

                const idMateria = selectorMateria.value;
                const seleccionActual = selectorEspecialidad.value;

                Array.from(selectorEspecialidad.options).forEach(function (opcion) {

                    if (opcion.value === "") {
                        opcion.hidden = false;
                        opcion.disabled = false;
                        return;
                    }

                    const coincide =
                        idMateria !== "" &&
                        opcion.dataset.materiaId === idMateria;

                    opcion.hidden = !coincide;
                    opcion.disabled = !coincide;

                });

                const opcionSeleccionada =
                    selectorEspecialidad.options[selectorEspecialidad.selectedIndex];

                if (seleccionActual &&
                    (!opcionSeleccionada ||
                        opcionSeleccionada.dataset.materiaId !== idMateria)) {

                    selectorEspecialidad.value = "";

                }

            }

            selectorMateria.addEventListener("change", function () {

                selectorEspecialidad.value = "";

                filtrarEspecialidades();

            });

            filtrarEspecialidades();

        }

        // CONFIGURAR FILAS EXISTENTES
        function configurarFilasExistentes() {

            const filas = contenedor.querySelectorAll(".fila-especialidad");

            filas.forEach(function (fila) {

                configurarFila(fila);

            });

        }

        configurarFilasExistentes();

        // AGREGAR UNA COMBINACIÓN
        function agregarEspecialidad() {

            const nuevaFila = plantilla.content.cloneNode(true);

            const fila = nuevaFila.querySelector(".fila-especialidad");

            contenedor.appendChild(nuevaFila);

            configurarFila(fila);

            if (error) {
                error.hidden = true;
            }

        }

        botonAgregar.addEventListener("click", agregarEspecialidad);

        // ELIMINAR UNA COMBINACIÓN
        contenedor.addEventListener("click", function (evento) {

            const boton = evento.target.closest("[data-quitar-especialidad]");

            if (!boton) {
                return;
            }

            const filas = contenedor.querySelectorAll(".fila-especialidad");

            if (filas.length <= 1) {

                error.textContent =
                    "El perito debe conservar al menos una combinación de materia y especialidad.";

                error.hidden = false;

                return;
            }

            boton.closest(".fila-especialidad").remove();

            error.hidden = true;

        });

        // SI NO HAY ESPECIALIDADES, CREAR UNA FILA VACÍA
        if (contenedor.querySelectorAll(".fila-especialidad").length === 0) {

            agregarEspecialidad();

        }

        // VALIDAR FORMULARIO
        formulario.addEventListener("submit", function (evento) {

            const filas = contenedor.querySelectorAll(".fila-especialidad");

            const combinaciones = new Set();

            if (filas.length === 0) {

                evento.preventDefault();

                error.textContent =
                    "Agrega al menos una combinación de materia y especialidad.";

                error.hidden = false;

                return;
            }

            let combinacionDuplicada = false;

            filas.forEach(function (fila) {

                const materia = fila.querySelector(".selector-materia");
                const especialidad = fila.querySelector(".selector-especialidad");

                if (!materia || !especialidad ||
                    !materia.value || !especialidad.value) {

                    return;
                }

                const clave = materia.value + "-" + especialidad.value;

                if (combinaciones.has(clave)) {

                    combinacionDuplicada = true;

                }

                combinaciones.add(clave);

            });

            if (combinacionDuplicada) {

                evento.preventDefault();

                error.textContent =
                    "No puedes registrar dos veces la misma combinación.";

                error.hidden = false;

                error.scrollIntoView({
                    behavior: "smooth",
                    block: "center"
                });

            }

        });

    });

</script>

</body>
</html>
