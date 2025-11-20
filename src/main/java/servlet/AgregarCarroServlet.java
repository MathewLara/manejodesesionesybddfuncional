package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import models.DetalleCarro;
import models.ItemCarro;
import models.Producto;
import service.ProductoService;
import service.ProductoServiceJdbcImplement;

import java.io.IOException;
import java.sql.Connection;
import java.util.Optional;

/*
 * autor: Mathew Lara
 * fecha y version: 19/11/2025 version: 1.0
 * descripcion: Controlador encargado de agregar productos al carrito de compras.
 * 1. Recibe el ID del producto.
 * 2. Busca el producto en la BDD.
 * 3. Lo agrega al objeto 'Carro' guardado en la Sesión del usuario.
 */
@WebServlet("/agregar-carro")
public class AgregarCarroServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 1. Obtener el ID del producto desde la URL
        Long id = Long.parseLong(req.getParameter("id"));

        // 2. Obtener conexión y buscar el producto en la base de datos
        Connection conn = (Connection) req.getAttribute("conn");
        ProductoService service = new ProductoServiceJdbcImplement(conn);
        Optional<Producto> producto = service.porId(id);

        // 3. Si el producto existe, procedemos a agregarlo
        if (producto.isPresent()) {
            // Creamos un ítem con cantidad 1
            ItemCarro item = new ItemCarro(1, producto.get());

            // Obtenemos la sesión actual
            HttpSession session = req.getSession();
            DetalleCarro detalleCarro;

            // 4. Verificamos si ya existe un carrito en la sesión
            if (session.getAttribute("carro") == null) {
                // Si no existe, creamos uno nuevo
                detalleCarro = new DetalleCarro();
                session.setAttribute("carro", detalleCarro);
            } else {
                // Si ya existe, lo recuperamos
                detalleCarro = (DetalleCarro) session.getAttribute("carro");
            }

            // 5. Agregamos el ítem al carrito (la lógica de sumar cantidad está dentro de additemCarro)
            detalleCarro.additemCarro(item);
        }

        // 6. Redirigimos al usuario a la vista del carrito
        resp.sendRedirect(req.getContextPath() + "/ver-carro");
    }
}