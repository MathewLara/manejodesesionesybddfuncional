package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import models.Producto;
import service.LoginService;
import service.LoginServiceSessionImplement;
import service.ProductoService;
import service.ProductoServiceJdbcImplement;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.util.List;
import java.util.Optional;

/*
 * autor: Mathew Lara
 * fecha y version: 19/11/2025 version: 2.0
 * descripcion: Servlet principal para listar productos.
 * Tiene doble funcionalidad dependiendo de la URL:
 * 1. Si termina en .html: Muestra la tabla de productos en la web.
 * 2. Si termina en .xls: Genera un archivo Excel descargable con los mismos datos.
 * Utiliza la conexión inyectada por el Filtro para consultar la base de datos.
 */
@WebServlet({"/productos.xls", "/productos.html", "/productos"})
public class ProductoXlsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        // 1. Recuperar la conexión que el 'ConexionFilter' abrió y guardó en el request
        Connection conn = (Connection) req.getAttribute("conn");

        // 2. Inicializar el servicio pasándole esa conexión activa
        ProductoService service = new ProductoServiceJdbcImplement(conn);
        List<Producto> productos = service.listar(); // Trae los productos de la BDD

        // 3. Verificar si hay un usuario logueado (para mostrar su nombre)
        LoginService auth = new LoginServiceSessionImplement();
        Optional<String> usernameOptional = auth.getUsername(req);

        // 4. Configurar qué tipo de respuesta daremos (HTML o Excel)
        resp.setContentType("text/html;charset=UTF-8");
        String servletPath = req.getServletPath();
        boolean esXls = servletPath.endsWith(".xls");

        // Si la URL termina en .xls, forzamos la descarga del archivo
        if (esXls) {
            resp.setContentType("application/vnd.ms-excel");
            resp.setHeader("Content-Disposition", "attachment; filename=productos.xls");
        }

        try (PrintWriter out = resp.getWriter()) {
            // Solo imprimimos la estructura HTML (head, body) si NO es un Excel
            if (!esXls) {
                out.print("<!DOCTYPE html>");
                out.println("<html>");
                out.println("<head>");
                out.println("<meta charset=\"utf-8\">");
                out.println("<title>Listado de Productos</title>");
                // Vinculamos la hoja de estilos
                out.println("<link rel=\"stylesheet\" type=\"text/css\" href=\"" + req.getContextPath() + "/css/estilos.css\">");
                out.println("</head>");
                out.println("<body>");
                out.println("<div class=\"main-container\">"); // Contenedor del CSS
                out.println("<h1>Listado de productos</h1>");
            }

            // Mostramos el contenido solo si el usuario ha iniciado sesión
            if (usernameOptional.isPresent()) {
                if (!esXls) {
                    out.println("<h1>Hola <span class=\"username\">" + usernameOptional.get() + "</span></h1>");
                    // Botones de exportación
                    out.println("<div class=\"btn-group\">");
                    out.println("<a href=\"" + req.getContextPath() + "/productos.xls\" class=\"btn btn-green\">exportar a excel</a>");
                    out.println("<a href=\"" + req.getContextPath() + "/productojson\" class=\"btn btn-orange\">mostrar json</a>");
                    out.println("</div>");
                }

                // Inicio de la Tabla
                out.println("<table>");
                out.println("<thead><tr>");
                out.println("<th>id</th>");
                out.println("<th>nombre</th>");
                out.println("<th>tipo</th>");
                out.println("<th>precio</th>");
                out.println("<th>stock</th>");
                out.println("<th>fecha</th>");
                out.println("<th>Opciones</th>");
                out.println("</tr></thead>");
                out.println("<tbody>");

                // Recorremos la lista de productos y generamos las filas
                productos.forEach(p -> {
                    out.println("<tr>");
                    out.println("<td>" + p.getId() + "</td>");
                    out.println("<td>" + p.getNombre() + "</td>");

                    // Obtenemos el nombre de la categoría (validando nulos)
                    String nombreCategoria = (p.getCategoria() != null) ? p.getCategoria().getNombre() : "Sin Categoria";
                    out.println("<td>" + nombreCategoria + "</td>");

                    out.println("<td>" + p.getPrecio() + "</td>");
                    out.println("<td>" + p.getStock() + "</td>");
                    out.println("<td>" + p.getFechaElaboracion() + "</td>");

                    // Columna de Opciones (Botones de acción)
                    out.println("<td>");
                    // 1. Agregar al Carrito
                    out.println("<a href=\"" + req.getContextPath() + "/agregar-carro?id=" + p.getId() + "\">Agregar</a>");

                    out.println(" | ");

                    // 2. Eliminar Producto (Con confirmación de JS)
                    out.println("<a href=\"" + req.getContextPath() + "/eliminar?id=" + p.getId() + "\" onclick=\"return confirm('¿Seguro que desea eliminar?');\" style='color: red;'>Eliminar</a>");
                    out.println("</td>");
                    out.println("</tr>");
                });

                out.println("</tbody>");
                out.println("</table>");

            } else {
                // Mensaje alternativo si no hay sesión iniciada
                if(!esXls) {
                    out.println("<p>Por favor <a href='" + req.getContextPath() + "/login'>inicia sesión</a> para ver los productos.</p>");
                }
            }

            // Cierre de etiquetas HTML
            if (!esXls) {
                out.println("</div>");
                out.println("</body>");
                out.println("</html>");
            }
        }
    }
}