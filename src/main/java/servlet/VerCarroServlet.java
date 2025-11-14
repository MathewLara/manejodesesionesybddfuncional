package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/*
 * autor: Mathew Lara
 * fecha y version: 13/11/2025 version: 1.0
 * descripcion: Servlet simple encargado de la navegación hacia el carrito.
 * Redirige la solicitud HTTP hacia la vista JSP (carro.jsp) donde se muestra la tabla.
 */
@WebServlet("/ver-carro")
public class VerCarroServlet extends HttpServlet {

    /*
     * Metodo doGet:
     * Redirige (forward) la petición al archivo 'carro.jsp' dentro de WEB-INF o raíz.
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 1. Despachar la solicitud al JSP encargado de la visualización
        getServletContext().getRequestDispatcher("/carro.jsp").forward(req, resp);
    }
}
