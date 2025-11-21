package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import models.Categoria;
import models.Producto;
import service.ProductoService;
import service.ProductoServiceJdbcImplement;

import java.io.IOException;
import java.sql.Connection;
import java.time.LocalDate;
import java.util.Optional;

/*
 * autor: Mathew Lara
 * fecha y version: 20/11/2025 version: 2.0
 * descripcion: Controlador encargado de gestionar el formulario de productos.
 * Tiene dos responsabilidades principales:
 * 1. doGet: Prepara los datos (producto vacío o existente + lista de categorías) y muestra el JSP.
 * 2. doPost: Recibe los datos enviados por el usuario, los procesa y guarda en la BDD.
 */
@WebServlet("/productos/form")
public class ProductoFormServlet extends HttpServlet {

    /*
     * Metodo doGet: Muestra el formulario.
     * Se encarga de decidir si es un formulario para CREAR (nuevo) o EDITAR (existente)
     * basándose en si llega un ID en la URL.
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        // 1. Obtener la conexión a la BDD (inyectada previamente por el Filtro)
        Connection conn = (Connection) req.getAttribute("conn");

        // 2. Instanciar el servicio con la conexión activa
        ProductoService service = new ProductoServiceJdbcImplement(conn);

        long id;
        try {
            // Intentamos leer el parámetro "id" de la URL (ej: /form?id=5)
            id = Long.parseLong(req.getParameter("id"));
        } catch (NumberFormatException e) {
            id = 0L; // Si no hay ID o es inválido, asumimos que es un producto nuevo (0)
        }

        Producto producto = new Producto();
        // Inicializamos la categoría vacía para evitar errores (NullPointerException) en el JSP
        producto.setCategoria(new Categoria());

        // 3. Si recibimos un ID válido (>0), buscamos el producto en la BDD para editarlo
        if (id > 0) {
            Optional<Producto> o = service.porId(id);
            if (o.isPresent()) {
                producto = o.get(); // Rellenamos el objeto con los datos reales
            }
        }

        // 4. Preparamos los datos que necesita la vista (JSP)
        // "categorias": Lista completa para llenar el desplegable (Select)
        req.setAttribute("categorias", service.listarCategoria());

        // "producto": El objeto a editar (lleno) o crear (vacío)
        req.setAttribute("producto", producto);

        // 5. Enviamos todo al archivo visual 'form.jsp'
        getServletContext().getRequestDispatcher("/form.jsp").forward(req, resp);
    }

    /*
     * Metodo doPost: Procesa el envío del formulario.
     * Recibe los datos escritos por el usuario, crea el objeto Producto y lo guarda.
     */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        // 1. Obtener conexión y servicio
        Connection conn = (Connection) req.getAttribute("conn");
        ProductoService service = new ProductoServiceJdbcImplement(conn);

        // 2. Recibir los datos crudos del formulario HTML (Strings)
        String nombre = req.getParameter("nombre");

        // Parseo de números (Precio y Stock) con manejo básico de errores
        Double precio;
        try { precio = Double.valueOf(req.getParameter("precio")); } catch (NumberFormatException e) { precio = 0.0; }

        Integer stock;
        try { stock = Integer.valueOf(req.getParameter("stock")); } catch (NumberFormatException e) { stock = 0; }

        String descripcion = req.getParameter("descripcion");

        // El formulario envía el ID de la categoría seleccionada
        Long idCategoria = Long.valueOf(req.getParameter("categoria"));

        // 3. Parseo de Fechas (HTML envía formato yyyy-MM-dd que LocalDate entiende directo)
        LocalDate fechaElab = LocalDate.parse(req.getParameter("fecha_elaboracion"));
        LocalDate fechaCad = LocalDate.parse(req.getParameter("fecha_caducidad"));

        // 4. Verificar si es edición o creación (por el ID oculto en el form)
        long id;
        try { id = Long.parseLong(req.getParameter("id")); } catch (NumberFormatException e) { id = 0L; }

        // 5. Llenamos el objeto Producto con todos los datos
        Producto producto = new Producto();
        producto.setId(id);
        producto.setNombre(nombre);
        producto.setPrecio(precio);
        producto.setStock(stock);
        producto.setDescripcion(descripcion);
        producto.setFechaElaboracion(fechaElab);
        producto.setFechaCaducidad(fechaCad);
        producto.setCondicion(1); // Por defecto activo (1)

        // Asignamos la categoría elegida
        Categoria c = new Categoria();
        c.setId(idCategoria);
        producto.setCategoria(c);

        // 6. Guardamos en la base de datos (el servicio decide si es INSERT o UPDATE)
        service.guardar(producto);

        // 7. Redirigimos a la lista principal para ver los cambios
        resp.sendRedirect(req.getContextPath() + "/productos.html");
    }
}