package utez.edu.mx.sagp.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(urlPatterns = {
        "/oficialia/inicio",
        "/oficialia/nueva-solicitud" // Si luego agregas más vistas de ese sector
})
public class OficialiaController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String ruta = request.getServletPath();

        String vista = switch (ruta) {
            case "/oficialia/nueva-solicitud" -> "/WEB-INF/vistas/oficialia/nueva-solicitud.jsp";
            default -> "/WEB-INF/vistas/oficialia/inicio.jsp";
        };

        request.getRequestDispatcher(vista).forward(request, response);
    }
}