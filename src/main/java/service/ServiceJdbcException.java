package service;

/*
 * autor: Mathew Lara
 * fecha y version: 19/11/2025 version: 1.0
 * descripcion: Excepción personalizada para errores de base de datos en la capa de Servicio.
 * Nos permite envolver errores SQL técnicos en errores de tiempo de ejecución (RuntimeException)
 * para no ensuciar el código con try-catch obligatorios en todas partes.
 */
public class ServiceJdbcException extends RuntimeException {

    // Constructor con mensaje simple
    public ServiceJdbcException(String mensaje) {
        super(mensaje);
    }

    // Constructor con mensaje y la causa original (el error SQL)
    public ServiceJdbcException(String mensaje, Throwable cause) {
        super(mensaje, cause);
    }
}