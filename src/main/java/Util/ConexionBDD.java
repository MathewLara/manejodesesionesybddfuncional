package Util;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException; //

/*
 * autor: Mathew Lara
 * fecha y version: 16/11/2025 version: 1
 * descripcion: Clase de utilidad para la conexión a la BDD MySQL.
 * Esta clase cumple dos funciones
 * 1. Es un @WebListener: Se ejecuta automáticamente al arrancar Tomcat
 * para probar la conexión (metodo contextInitialized).
 * 2. Es una clase de utilidad: Provee el metodo estático getConnection()
 * para que los Servlets puedan pedir conexiones.
 */
@WebListener
public class ConexionBDD implements ServletContextListener {

    // --- Datos de Conexión ---
    // URL de conexión JDBC para MySQL
    private static String url = "jdbc:mysql://localhost:3306/ventas?serverTimezone=UTC";
    // Usuario de la BDD
    private static String username = "root";
    // Contraseña que se configuró en MySQL Server
    private static String password = "1234";

    /*
     * Metodo estático que usarán los Servlets para obtener una conexión a la BDD.
     * Retorna una conexión (Connection) activa a la base de datos.
     * Lanza una Excepción (Exception) si falla el registro del driver o la autenticación.
     */
    public static Connection getConnection() throws Exception {
        // 1. Registrar el driver de MySQL en el sistema
        Class.forName("com.mysql.cj.jdbc.Driver");

        // 2. Intentar la conexión y retornarla si es exitosa
        return DriverManager.getConnection(url, username, password);
    }

    // --- Métodos del Listener---

    /*
     * Metodo que se ejecuta cuando Tomcat arranca la aplicación.
     * Su única función es llamar a getConnection() para verificar que la BDD esté viva.
     * El parametro sce es el Evento de contexto del Servlet (enviado por Tomcat).
     */
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        try {
            // 1. Intentamos obtener una conexión de prueba
            Connection con = ConexionBDD.getConnection();

            // 2. Si la línea anterior no explotó (no lanzó error), cerramos la conexión de prueba
            if (con != null) {
                con.close();
            }

            // 3. Imprimimos el mensaje de éxito en la consola
            System.out.println("Conexion Exitosa");

        } catch (Exception e) {
            // 4. Si algo falló (driver, contraseña, BDD apagada, etc.)
            // Imprimimos el mensaje de fallo
            System.err.println("Conexion Fallida");
            // Imprimimos el error real (la "explosión") en la consola
            e.printStackTrace();
        }
    }

    /*
     * Metodo que se ejecuta al apagar el servidor Tomcat.
     * No necesitamos hacer nada aquí.
     * El parametro sce es el Evento de contexto del Servlet (enviado por Tomcat).
     */
    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        // No necesitamos nada aquí
    }
}