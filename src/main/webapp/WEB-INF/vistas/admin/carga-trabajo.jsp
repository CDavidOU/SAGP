<%@ page contentType="text/html;charset=UTF-8" language="java" %>
  <%@ page import="java.util.List" %>
  <%@ page import="utez.edu.mx.sagp.model.admin.CargaTrabajo" %>
  <%@ page import="utez.edu.mx.sagp.model.perito.Perito" %>
  <!DOCTYPE html>
  <html lang="es">
  <head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Carga de trabajo | SAGP</title>

    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/estilos.css">
  </head>

  <body class="bg-light" style="overflow-x: hidden;">
  <%
    CargaTrabajo ct = (CargaTrabajo) request.getAttribute("cargaTrabajo");
    String materiaSel = (ct != null) ? ct.getMateria() : "Familiar";
    String especialidadSel = (ct != null) ? ct.getEspecialidad() : "Psicología";
    List<Perito> peritos = (ct != null) ? ct.getPeritosFiltrados() : null;
    Perito candidato = (ct != null) ? ct.getPeritoMenorCarga() : null;
    int escalaMax = (ct != null && ct.getCargaMaxima() > 0) ? ct.getCargaMaxima() : 5;
  %>
  <div class="container-fluid p-0 d-flex">

    <aside class="menu d-flex flex-column border-end" style="width:250px; height: 100vh; position: sticky; top: 0;">
      <jsp:include page="/WEB-INF/vistas/sidebar.jsp">
        <jsp:param name="seccionActiva" value="carga"/>
      </jsp:include>
    </aside>

    <main class="fondo-crema" style="flex: 1;">
      <div class="p-3 bg-white row">
        <div class="col-8">
          <p class="texto mb-0">Gestión y asignación de peritos judiciales</p>
        </div>
        <div class="col-4">
          <p class="texto-verde fw-bold mb-1">Administrador/Morelos</p>
        </div>
      </div>

      <div class="p-5 flex-grow-1">
        <small class="texto-verde fw-bold" style="font-size: 0.75rem;">DISTRIBUCIÓN ESTATAL</small>

        <h2 class="texto">Carga de trabajo</h2>

        <p class="texto-dorado">
          La asignación compara peritos activos con la materia y especialidad requeridas.
        </p>

        <!-- Formulario de filtros conectado por GET a CargaTrabajoServlet -->
        <section class="card bg-white border-0 rounded-3 shadow-sm p-4 mb-4"
                 aria-label="Filtros de carga de trabajo">
          <h2 class="h5 texto-verde mb-4">Filtros de búsqueda</h2>

          <form action="${pageContext.request.contextPath}/admin/carga-trabajo" method="get">
            <div class="row g-3 align-items-end">
              <div class="col-12 col-lg-5">
                <label class="form-label fw-semibold" for="materia">Materia</label>
                <select class="form-select" id="materia" name="materia">
                  <option value="Familiar" <%= "Familiar".equals(materiaSel) ? "selected" : "" %>>Familiar</option>
                  <option value="Civil" <%= "Civil".equals(materiaSel) ? "selected" : "" %>>Civil</option>
                  <option value="Penal" <%= "Penal".equals(materiaSel) ? "selected" : "" %>>Penal</option>
                  <option value="Laboral" <%= "Laboral".equals(materiaSel) ? "selected" : "" %>>Laboral</option>
                </select>
              </div>

              <div class="col-12 col-lg-5">
                <label class="form-label fw-semibold" for="especialidad">
                  Especialidad
                </label>
                <select class="form-select" id="especialidad" name="especialidad">
                  <option value="Psicología" <%= "Psicología".equals(especialidadSel) ? "selected" : "" %>>Psicología</option>
                  <option value="Grafoscopía" <%= "Grafoscopía".equals(especialidadSel) ? "selected" : "" %>>Grafoscopía</option>
                  <option value="Valuación" <%= "Valuación".equals(especialidadSel) ? "selected" : "" %>>Valuación</option>
                  <option value="Criminalística" <%= "Criminalística".equals(especialidadSel) ? "selected" : "" %>>Criminalística</option>
                </select>
              </div>

              <div class="col-12 col-lg-2">
                <button class="btn btn-primario w-100" type="submit">
                  Consultar
                </button>
              </div>
            </div>
          </form>
        </section>

        <!-- Barras de carga dinámicas -->
        <section class="card bg-white border-0 rounded-3 shadow-sm p-4 mb-4"
                 aria-label="Peritajes en proceso">
          <h2 class="h5 texto-verde mb-4">
            Peritajes en proceso · <%= materiaSel %> / <%= especialidadSel %>
          </h2>

          <%
            if (peritos != null && !peritos.isEmpty()) {
              for (int i = 0; i < peritos.size(); i++) {
                Perito p = peritos.get(i);
                int porcentaje = Math.min(100, (int) Math.round((p.getCargaActiva() * 100.0) / escalaMax));
                String margenInferior = (i < peritos.size() - 1) ? "mb-4" : "";
          %>
          <div class="row align-items-center g-3 <%= margenInferior %>">
            <div class="col-12 col-md-3 texto"><%= p.getNombreCompleto() %></div>
            <div class="col-9 col-md-7">
              <div class="progress" role="img"
                   aria-label="<%= p.getCargaActiva() %> peritajes en proceso" style="height: 12px;">
                <div class="progress-bar"
                     style="width: <%= porcentaje %>%; background-color: #4A5D45;"></div>
              </div>
            </div>
            <div class="col-3 col-md-2 text-end texto-muted">
              <strong class="texto-verde"><%= p.getCargaActiva() %></strong> en proceso
            </div>
          </div>
          <%
              }
            } else {
          %>
          <p class="texto-muted mb-0">
            No hay peritos activos registrados para <strong><%= materiaSel %> / <%= especialidadSel %></strong>.
          </p>
          <%
            }
          %>
        </section>

        <!-- Tarjeta de candidato con menor carga -->
        <% if (candidato != null) { %>
        <section class="alerta-verde rounded-3 p-3 shadow-sm mb-4"
                 aria-label="Resultado de asignación">
          <h2 class="h5 fw-bold mb-1">
            <%= candidato.getNombreCompleto() %> tiene la menor carga (<%= candidato.getCargaActiva() %> en proceso)
          </h2>
          <p class="texto-muted mb-0">
            Es candidato(a) para una nueva solicitud de <%= materiaSel %> / <%= especialidadSel %>,
            mientras permanezca activo(a).
          </p>
        </section>
        <% } %>

        <p class="texto-muted small mb-4">
          Desempate: entre peritos con la misma carga mínima, se elige por
          nombre y después apellidos, de A a Z.
        </p>

        <a class="btn btn-primario"
           href="${pageContext.request.contextPath}/admin/peritos">
          <i class="bi bi-people me-2" aria-hidden="true"></i>
          Ver directorio
        </a>
      </div>
    </main>
  </div>
  </body>
  </html>