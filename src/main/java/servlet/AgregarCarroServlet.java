package servlet;

import jakarta.persistence.Id;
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
import service.ProductoServiceImplement;

import java.io.IOException;
import java.util.Optional;

/*
 * autor: Mathew Lara
 * fecha y version: 12/11/2025 version: 1.0
 * descripcion: Servlet que maneja la acción de "Agregar al carro".
 * Recibe el ID de un producto, lo busca, y lo añade a la sesión del usuario.
 */
@WebServlet("/agregar-carro")
public class AgregarCarroServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 1. Obtener el ID del producto desde la URL (parametro "id")
        Long id = Long.parseLong(req.getParameter("id"));

        // 2. Buscar el producto en la "base de datos" (Servicio)
        ProductoService service = new ProductoServiceImplement();
        Optional<Producto> producto = service.porId(id);

        // 3. Si el producto existe, procedemos a agregarlo
        if (producto.isPresent()) {
            // Creamos el ItemCarro con cantidad inicial de 1
            ItemCarro item = new ItemCarro(1, producto.get());

            // 4. Obtenemos la sesión del usuario
            HttpSession session = req.getSession();
            DetalleCarro detalleCarro;

            // 5. Lógica del Carrito en Sesión:
            // Verificamos si ya existe un carro en la sesión (atributo "carro").
            if(session.getAttribute("carro") == null){
                // Si no existe (es el primer producto), creamos un carro nuevo
                detalleCarro = new DetalleCarro();
                // Guardamos el carro en la sesión para recordarlo después
                session.setAttribute("carro", detalleCarro);
            }else {
                // Si ya existe, recuperamos el carro de la sesión
                detalleCarro = (DetalleCarro) session.getAttribute("carro");
            }
            // 6. Añadimos el ítem al carro (la lógica de sumar cantidad está dentro de esta clase)
            detalleCarro.additemCarro(item);
        }
        // 7. Redirigimos a la página para ver el carro (dará 404 hasta que la crees)
        resp.sendRedirect(req.getContextPath()+"/ver-carro");
    }
}