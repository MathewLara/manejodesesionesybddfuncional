package service;

/*
 * autor: Mathew Lara
 * fecha y version: 19/11/2025 version: 1.0
 * descripcion: Excepción base personalizada del proyecto.
 * Extiende de RuntimeException, lo que significa que es una excepción "no chequeada".
 * Esto nos permite lanzar errores en cualquier capa sin obligar a declarar "throws"
 * en cada metodo, manteniendo el código más limpio.
 */
public class Exception extends RuntimeException {

    // Constructor para crear un error solo con un mensaje de texto
    public Exception(String mensaje) {
        super(mensaje);
    }

    // Constructor para crear un error con mensaje y la causa original (otra excepción)
    public Exception(String mensaje, Throwable cause) {
        super(mensaje, cause);
    }
}
