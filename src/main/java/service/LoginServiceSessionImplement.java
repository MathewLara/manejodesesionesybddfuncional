package service;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import java.util.Optional;

/*
 * autor: Mathew Lara
 * fecha y version: 19/11/2025 version: 1.0
 * descripcion: Implementación del servicio de Login basada en Sesiones HTTP.
 * Recupera el usuario que se haya guardado en la sesión actual.
 */
public class LoginServiceSessionImplement implements LoginService {

    @Override
    public Optional<String> getUsername(HttpServletRequest request) {
        // 1. Obtenemos la sesión actual del request (sin crear una nueva si no existe)
        HttpSession session = request.getSession();

        // 2. Recuperamos el atributo "username" guardado al hacer login
        String username = (String) session.getAttribute("username");

        // 3. Si existe, lo devolvemos envuelto en un Optional
        if (username != null) {
            return Optional.of(username);
        }

        // 4. Si no hay usuario logueado, devolvemos vacío
        return Optional.empty();
    }
}
