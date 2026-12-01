package utez.edu.mx.sagp.filter;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.Set;

@WebFilter("/*")
public class FiltroSesion implements Filter {

    // Rutas públicas que no requieren haber iniciado sesión
    private static final Set<String> RUTAS_PUBLICAS = Set.of(
            "/",
            "/index.jsp",
            "/login",
            "/logout",
            "/recuperar",
            "/correo-enviado",
            "/restablecer",
            "/bloqueado",
            "/acceso/enlace-enviado"
    );

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;

        request.setCharacterEncoding("UTF-8");

        String ctx = request.getContextPath();
        String ruta = request.getRequestURI().substring(ctx.length());
        String rutaMin = ruta.toLowerCase();

        // 1. Permitir recursos estáticos (CSS, JS, imágenes, fuentes) y rutas públicas
        boolean esRecursoEstatico = rutaMin.startsWith("/assets/")
                || rutaMin.startsWith("/css/")
                || rutaMin.startsWith("/js/")
                || rutaMin.startsWith("/img/")
                || rutaMin.startsWith("/images/")
                || rutaMin.endsWith(".css")
                || rutaMin.endsWith(".js")
                || rutaMin.endsWith(".png")
                || rutaMin.endsWith(".jpg")
                || rutaMin.endsWith(".jpeg")
                || rutaMin.endsWith(".svg")
                || rutaMin.endsWith(".ico")
                || rutaMin.endsWith(".webp")
                || rutaMin.endsWith(".woff")
                || rutaMin.endsWith(".woff2")
                || rutaMin.endsWith(".ttf");

        if (esRecursoEstatico || RUTAS_PUBLICAS.contains(ruta)) {
            chain.doFilter(req, res);
            return;
        }

        // 2. Verificar si existe una sesión activa con rol asignado
        HttpSession sesion = request.getSession(false);
        String rol = (sesion != null) ? (String) sesion.getAttribute("rol") : null;

        if (rol == null) {
            response.sendRedirect(ctx + "/login");
            return;
        }

        // 3. Validar que el rol tenga permiso para entrar al prefijo de URL solicitado
        if (!tienePermiso(rol, ruta)) {
            response.sendRedirect(ctx + rutaInicioPorRol(rol));
            return;
        }

        // 4. Evitar que el botón "Atrás" del navegador muestre vistas protegidas tras cerrar sesión
        response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
        response.setHeader("Pragma", "no-cache");
        response.setDateHeader("Expires", 0);

        chain.doFilter(req, res);
    }

    private boolean tienePermiso(String rol, String ruta) {
        if (ruta.startsWith("/admin/"))              return "ADMIN_PERITOS".equals(rol);
        if (ruta.startsWith("/perito/"))             return "PERITO".equals(rol);
        if (ruta.startsWith("/oficialia/"))          return "ADMIN_OFICIALIA".equals(rol);
        if (ruta.startsWith("/audiencias/admin"))    return "ADMIN_AUDIENCIAS".equals(rol);
        if (ruta.startsWith("/audiencias/abogado"))  return "ABOGADO_AUDIENCIAS".equals(rol);
        if (ruta.startsWith("/tocas/admin"))         return "ADMIN_TOCAS".equals(rol);
        if (ruta.startsWith("/tocas/magistrado"))    return "MAGISTRADO".equals(rol);
        return true; // Rutas compartidas (ej. /perfil o descarga de archivos autenticada)
    }

    private String rutaInicioPorRol(String rol) {
        return switch (rol) {
            case "ADMIN_PERITOS"      -> "/admin/peritos";
            case "PERITO"             -> "/perito/asignaciones";
            case "ADMIN_OFICIALIA"    -> "/oficialia/inicio";
            case "ADMIN_AUDIENCIAS"   -> "/audiencias/admin";
            case "ABOGADO_AUDIENCIAS" -> "/audiencias/abogado";
            case "ADMIN_TOCAS"        -> "/tocas/admin";
            case "MAGISTRADO"         -> "/tocas/magistrado";
            default                   -> "/login";
        };
    }
}