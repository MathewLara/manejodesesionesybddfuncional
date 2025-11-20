package filter;

import Util.ConexionBDD;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletResponse;
import service.ServiceJdbcException;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

/*
 * autor: Mathew Lara
 * fecha y version: 19/11/2025 version: 1.0
 * descripcion: Filtro principal de la aplicación.
 * Se encarga de abrir una conexión a la base de datos para CADA petición HTTP.
 * Maneja la transacción: Si tod sale bien, guarda los cambios (commit).
 * Si algo falla, deshace los cambios (rollback) para evitar datos corruptos.
 */
@WebFilter("/*")
public class ConexionFilter implements Filter {

    /*
     * Metodo doFilter:
     * Se ejecuta antes y después de cada Servlet.
     * 1. Obtiene la conexión.
     * 2. Desactiva el auto-guardado (AutoCommit false) para controlar la transacción manualmente.
     * 3. Pasa la conexión al Servlet mediante request.setAttribute.
     * 4. Si el Servlet termina bien, hace commit(). Si falla, hace rollback().
     */
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {

        // Usamos try-with-resources para asegurar que la conexión se cierre al final
        try (Connection connection = ConexionBDD.getConnection()) {

            // Desactivamos el guardado automático para manejar transacciones
            if (connection.getAutoCommit()) {
                connection.setAutoCommit(false);
            }

            try {
                // Pasamos la conexión activa al Servlet que la necesite
                request.setAttribute("conn", connection);

                // Dejamos que la petición continúe hacia el Servlet destino
                chain.doFilter(request, response);

                // Si llegamos aquí, el Servlet terminó bien -> Guardamos cambios
                connection.commit();
            } catch (SQLException | ServiceJdbcException e) {
                // Si hubo un error en el camino -> Deshacemos cualquier cambio
                connection.rollback();
                // Enviamos un error 500 al navegador
                ((HttpServletResponse) response).sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, e.getMessage());
                e.printStackTrace();
            }

        } catch (SQLException throwables) {
            throwables.printStackTrace();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
