<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Registrar perito | SAGP</title>

    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/estilos.css">
</head>

<body class="bg-light" style="overflow-x: hidden;">

<div class="container-fluid p-0 d-flex">

    <!-- SIDEBAR -->
    <aside class="menu d-flex flex-column border-end"
           style="width:250px; height:100vh; position:sticky; top:0;">

        <jsp:include page="/WEB-INF/vistas/sidebar.jsp">
            <jsp:param name="seccionActiva" value="peritos"/>
        </jsp:include>

    </aside>

    <!-- CONTENIDO -->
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
        <div class="px-4 my-4">

            <div class="texto-verde fw-semibold mb-3">
                PERITOS / NUEVO REGISTRO
            </div>

            <h1 class="fw-bold texto mb-2">
                Registrar perito
            </h1>

            <!-- ÚNICO SUBTÍTULO EN DORADO -->
            <p class="texto-dorado mb-0">
                Los campos marcados con * son obligatorios.
            </p>

        </div>

        <!-- FORMULARIO -->
        <form class="px-4 pb-4"
              id="formRegistrarPerito"
              action="${pageContext.request.contextPath}/admin/peritos/registrar"
              method="POST">

            <c:if test="${not empty error}">
                <div class="alert alerta-dorada" role="alert">
                    <c:out value="${error}"/>
                </div>
            </c:if>

            <!-- INFORMACIÓN PERSONAL -->
            <section class="card bg-white border-0 rounded-3 shadow-sm p-4 mb-4">

                <h2 class="h4 texto-verde mb-4">
                    Información del perito
                </h2>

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
                               value="<c:out value='${valoresFormulario.nombre}'/>"
                               placeholder="Nombre(s) del perito"
                               autocomplete="given-name"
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
                               value="<c:out value='${valoresFormulario.apellidos}'/>"
                               placeholder="Apellidos del perito"
                               autocomplete="family-name"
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
                               value="<c:out value='${valoresFormulario.correo}'/>"
                               placeholder="nombre@ejemplo.mx"
                               autocomplete="email"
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
                               maxlength="20"
                               pattern="[0-9]{10}"
                               value="<c:out value='${valoresFormulario.telefono}'/>"
                               placeholder="10 dígitos"
                               autocomplete="tel">

                        <small class="texto-muted">
                            Captura 10 dígitos, sin espacios ni guiones.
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
                               value="<c:out value='${valoresFormulario.numeroCedula}'/>"
                               placeholder="Número de cédula profesional"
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
                                        <c:if test="${municipio.idMunicipio eq valoresFormulario.idMunicipio}">
                                            selected
                                        </c:if>>

                                    <c:out value="${municipio.nombre}"/>

                                </option>
                            </c:forEach>

                        </select>
                    </div>

                    <div class="col-12 col-lg-6">
                        <label class="form-label" for="disponible">
                            Disponibilidad inicial *
                        </label>

                        <select class="form-select"
                                id="disponible"
                                name="disponible"
                                required>

                            <option value="true"
                                    <c:if test="${empty valoresFormulario or valoresFormulario.disponible eq 'true'}">
                                        selected
                                    </c:if>>
                                Disponible para asignaciones
                            </option>

                            <option value="false"
                                    <c:if test="${valoresFormulario.disponible eq 'false'}">
                                        selected
                                    </c:if>>
                                No disponible para asignaciones
                            </option>

                        </select>
                    </div>

                </div>
            </section>

            <!-- MATERIAS Y ESPECIALIDADES -->
            <section class="card bg-white border-0 rounded-3 shadow-sm p-4 mb-4">

                <h2 class="h4 texto-verde mb-2">
                    Materias y especialidades
                </h2>

                <p class="texto-muted mb-4">
                    Agrega todas las combinaciones de materia y especialidad
                    que puede atender el perito.
                </p>

                <div class="row g-3">

                    <div class="col-12 col-lg-6">
                        <label class="form-label" for="selectorMateria">
                            Materia *
                        </label>

                        <select class="form-select" id="selectorMateria">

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

                    <div class="col-12 col-lg-6">
                        <label class="form-label" for="selectorEspecialidad">
                            Especialidad *
                        </label>

                        <select class="form-select" id="selectorEspecialidad">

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

                </div>

                <!-- COMBINACIONES AGREGADAS -->
                <div class="d-flex flex-wrap gap-2 mt-4"
                     id="listaEspecialidades"
                     aria-label="Combinaciones agregadas">

                    <c:forEach var="combinacion" items="${combinacionesSeleccionadas}">

                        <span class="badge badge-proceso rounded-pill d-inline-flex align-items-center gap-2"
                              data-combinacion
                              data-materia-id="<c:out value='${combinacion.idMateria}'/>"
                              data-especialidad-id="<c:out value='${combinacion.idEspecialidad}'/>"
                              data-etiqueta="<c:out value='${combinacion.materia}'/> / <c:out value='${combinacion.especialidad}'/>">

                            <c:out value="${combinacion.materia}"/>
                            /
                            <c:out value="${combinacion.especialidad}"/>

                            <button type="button"
                                    class="btn-close"
                                    data-quitar-combinacion
                                    aria-label="Quitar combinación">
                            </button>

                        </span>

                    </c:forEach>

                </div>

                <!-- CAMPOS QUE RECIBE EL SERVLET -->
                <div id="camposCombinaciones">

                    <c:forEach var="combinacion" items="${combinacionesSeleccionadas}">

                        <input type="hidden"
                               name="idMaterias"
                               value="<c:out value='${combinacion.idMateria}'/>">

                        <input type="hidden"
                               name="idEspecialidades"
                               value="<c:out value='${combinacion.idEspecialidad}'/>">

                    </c:forEach>

                </div>

                <div class="mt-3">

                    <button class="btn btn-secundario"
                            type="button"
                            id="btnAgregarEspecialidad"
                            <c:if test="${empty materias or empty especialidades}">
                                disabled
                            </c:if>>

                        <i class="bi bi-plus-lg me-2" aria-hidden="true"></i>
                        Agregar combinación

                    </button>

                </div>

                <div id="errorCombinaciones"
                     class="alert alerta-dorada mt-3 mb-0"
                     role="alert"
                     hidden>

                    Agrega al menos una combinación de materia y especialidad.

                </div>

                <c:if test="${empty materias or empty especialidades}">
                    <p class="texto-muted small mt-3 mb-0">
                        No se pudieron cargar los catálogos de materias
                        y especialidades.
                    </p>
                </c:if>

            </section>

            <!-- BOTONES -->
            <div class="d-flex flex-wrap gap-3">

                <button class="btn btn-primario px-4" type="submit">

                    <i class="bi bi-floppy me-2" aria-hidden="true"></i>
                    Guardar perito

                </button>

                <a class="btn btn-secundario px-4"
                   href="${pageContext.request.contextPath}/admin/peritos">

                    Cancelar

                </a>

            </div>

        </form>

    </main>
</div>

<!-- JAVASCRIPT -->
<script>
    document.addEventListener("DOMContentLoaded", function () {

        const formulario = document.getElementById("formRegistrarPerito");
        const materia = document.getElementById("selectorMateria");
        const especialidad = document.getElementById("selectorEspecialidad");
        const lista = document.getElementById("listaEspecialidades");
        const campos = document.getElementById("camposCombinaciones");
        const error = document.getElementById("errorCombinaciones");
        const botonAgregar = document.getElementById("btnAgregarEspecialidad");

        if (!formulario || !materia || !especialidad || !lista || !campos) {
            return;
        }

        let combinaciones = Array.from(
            lista.querySelectorAll("[data-combinacion]")
        ).map(function (elemento) {

            return {
                idMateria: elemento.dataset.materiaId,
                idEspecialidad: elemento.dataset.especialidadId,
                etiqueta: elemento.dataset.etiqueta
            };

        });

        // FILTRAR ESPECIALIDADES SEGÚN LA MATERIA
        function filtrarEspecialidades() {

            const idMateria = materia.value;

            Array.from(especialidad.options).forEach(function (opcion) {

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

            especialidad.value = "";
        }

        materia.addEventListener("change", filtrarEspecialidades);

        filtrarEspecialidades();

        // DIBUJAR COMBINACIONES
        function renderizarCombinaciones() {

            lista.replaceChildren();
            campos.replaceChildren();

            combinaciones.forEach(function (item, indice) {

                const etiqueta = document.createElement("span");

                etiqueta.className =
                    "badge badge-proceso rounded-pill d-inline-flex align-items-center gap-2";

                const texto = document.createElement("span");

                texto.textContent = item.etiqueta;

                etiqueta.appendChild(texto);

                const quitar = document.createElement("button");

                quitar.type = "button";
                quitar.className = "btn-close";

                quitar.setAttribute(
                    "aria-label",
                    "Quitar " + item.etiqueta
                );

                quitar.addEventListener("click", function () {

                    combinaciones.splice(indice, 1);

                    renderizarCombinaciones();

                });

                etiqueta.appendChild(quitar);

                lista.appendChild(etiqueta);

                // ID DE MATERIA
                const campoMateria = document.createElement("input");

                campoMateria.type = "hidden";
                campoMateria.name = "idMaterias";
                campoMateria.value = item.idMateria;

                campos.appendChild(campoMateria);

                // ID DE ESPECIALIDAD
                const campoEspecialidad = document.createElement("input");

                campoEspecialidad.type = "hidden";
                campoEspecialidad.name = "idEspecialidades";
                campoEspecialidad.value = item.idEspecialidad;

                campos.appendChild(campoEspecialidad);

            });

            error.hidden = true;
        }

        // AGREGAR COMBINACIÓN
        if (botonAgregar) {

            botonAgregar.addEventListener("click", function () {

                const idMateria = materia.value;
                const idEspecialidad = especialidad.value;

                if (!idMateria || !idEspecialidad) {

                    error.textContent =
                        "Selecciona una materia y una especialidad.";

                    error.hidden = false;

                    return;
                }

                const repetida = combinaciones.some(function (item) {

                    return item.idMateria === idMateria &&
                        item.idEspecialidad === idEspecialidad;

                });

                if (repetida) {

                    error.textContent =
                        "Esa combinación ya fue agregada.";

                    error.hidden = false;

                    return;
                }

                combinaciones.push({

                    idMateria: idMateria,

                    idEspecialidad: idEspecialidad,

                    etiqueta:
                        materia.options[materia.selectedIndex].text +
                        " / " +
                        especialidad.options[especialidad.selectedIndex].text

                });

                renderizarCombinaciones();

                especialidad.value = "";

            });

        }

        // VALIDAR ANTES DE ENVIAR
        formulario.addEventListener("submit", function (evento) {

            if (combinaciones.length === 0) {

                evento.preventDefault();

                error.textContent =
                    "Agrega al menos una combinación de materia y especialidad.";

                error.hidden = false;

                error.scrollIntoView({
                    behavior: "smooth",
                    block: "center"
                });

            }

        });

        renderizarCombinaciones();

    });
</script>

</body>
</html>
