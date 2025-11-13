package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import models.Producto;
import service.LoginService;
import service.LoginServiceImplement;
import service.ProductoService;
import service.ProductoServiceImplement;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import java.util.Optional;

/*
 * autor: Mathew Lara
 * fecha y version: 12/11/2025 version: 4.0 (Agregar Carro)
 * descripcion: Servlet que muestra la lista de productos.
 * - Muestra enlaces para "Agregar al carro" si el usuario tiene sesión.
 * - Corrección del enlace para enviar el ID y evitar el Error 500.
 */
@WebServlet({"/productos.xls", "/productos.html"})
public class ProductoXlsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        // 1. Obtener servicios y productos
        ProductoService service = new ProductoServiceImplement();
        List<Producto> productos = service.listar();

        // 2. Verificar sesión
        LoginService auth = new LoginServiceImplement();
        Optional<String> usernameOptional = auth.getUsername(req);

        // 3. Configuración de respuesta
        resp.setContentType("text/html;charset=UTF-8");
        String servletPath = req.getServletPath();
        boolean esXls = servletPath.endsWith(".xls");

        if (esXls) {
            resp.setContentType("application/vnd.ms-excel");
            resp.setHeader("Content-Disposition", "attachment; filename=productos.xls");
        }

        try (PrintWriter out = resp.getWriter()) {
            if (!esXls) {
                out.print("<!DOCTYPE html>");
                out.println("<html>");
                out.println("<head>");
                out.println("<meta charset=\"utf-8\">");
                out.println("<title>Listado de Productos</title>");
                out.println("<link rel=\"stylesheet\" type=\"text/css\" href=\"" + req.getContextPath() + "/css/estilos.css\">");
                out.println("</head>");
                out.println("<body>");
                out.println("<h1>Listado de productos</h1>");
            }

            // 4. Lógica de visualización (Solo si hay sesión)
            if (usernameOptional.isPresent()) {
                if (!esXls) {
                    out.println("<h1>Hola <span class=\"username\">" + usernameOptional.get() + "</span></h1>");
                    out.println("<p><a href=\"" + req.getContextPath() + "/productos.xls" + "\">exportar a excel</a></p>");
                    out.println("<p><a href=\"" + req.getContextPath() + "/productojson" + "\">mostrar json</a></p>");
                }

                out.println("<table>");
                out.println("<tr>");
                out.println("<th>id</th>");
                out.println("<th>nombre</th>");
                out.println("<th>tipo</th>");
                // Mostramos columnas extra si hay sesión
                if (usernameOptional.isPresent()) {
                    out.println("<th>precio</th>");
                    out.println("<th>Opciones</th>");
                }
                out.println("</tr>");

                // 5. Recorrer productos
                productos.forEach(p -> {
                    out.println("<tr>");
                    out.println("<td>" + p.getId() + "</td>");
                    out.println("<td>" + p.getNombre() + "</td>");
                    out.println("<td>" + p.getTipo() + "</td>");

                    if (usernameOptional.isPresent()) {
                        out.println("<td>" + p.getPrecio() + "</td>");
                    }

                    // correccion error 500 ---
                    // Imprimía solo texto, por eso no enviaba el ID y daba error 500.
                    // Creamos un enlace HTML real <a>.
                    // Importante: Agregamos "?id=" + p.getId() al final de la URL.
                    // Esto permite que AgregarCarroServlet reciba el número y no falle.
                    // Al hacer clic llevará a una página blanca (Error 404) porque "/ver-carro" no existe aún.
                    out.println("<td><a href=\"" + req.getContextPath() + "/agregar-carro?id=" + p.getId() + "\">Agregar al carro</a></td>");

                    out.println("</tr>");
                });

                out.println("</table>");
            }

            if (!esXls) {
                out.println("</body>");
                out.println("</html>");
            }
        }
    }
}