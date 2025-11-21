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
import java.sql.Connection;
import java.util.List;
import java.util.Optional;

/*
 * autor: Mathew Lara
 * fecha y version: 20/11/2025 version: 3.0
 * descripcion: Controlador principal para el listado de productos.
 * Implementa el patrón MVC:
 * 1. Recibe la petición del usuario.
 * 2. Obtiene los datos (Modelo) usando el Servicio.
 * 3. Envía los datos a la Vista (JSP) para ser renderizados.
 */
@WebServlet({"/productos.html", "/productos"})
public class ProductoXlsServlet extends HttpServlet {

    /*
     * Metodo doGet:
     * Se ejecuta cuando el usuario entra a la página de productos.
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        // 1. Recuperamos la conexión activa del request (inyectada por el Filtro)
        Connection conn = (Connection) req.getAttribute("conn");

        // 2. Instanciamos el servicio con la implementación JDBC
        ProductoService service = new ProductoServiceJdbcImplement(conn);

        // 3. Obtenemos la lista real de productos desde la base de datos
        List<Producto> productos = service.listar();

        // 4. Obtenemos la información del usuario logueado (para mostrar "Hola Admin")
        LoginService auth = new LoginServiceSessionImplement();
        Optional<String> usernameOptional = auth.getUsername(req);

        // --- APLICACIÓN DEL PATRÓN MVC ---

        // 5. Guardamos los datos en el 'request' para enviarlos al JSP
        //    "productos" -> La lista completa traída de la BDD
        //    "username" -> El nombre del usuario (si inició sesión)
        req.setAttribute("productos", productos);
        req.setAttribute("username", usernameOptional);

        // 6. Despachamos (Forward) la petición hacia la vista 'productos.jsp'
        //    El usuario no ve el cambio de archivo, solo recibe el HTML generado.
        getServletContext().getRequestDispatcher("/productos.jsp").forward(req, resp);
    }
}