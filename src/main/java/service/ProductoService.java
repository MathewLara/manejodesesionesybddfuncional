package service;

import models.Producto;
import java.util.List;
import java.util.Optional;

/*
 * autor: Mathew Lara
 * fecha y version: 19/11/2025 version: 2.0
 * descripcion: Interfaz que define el "contrato" para la lógica de negocio de Productos.
 * Establece qué operaciones están disponibles (Listar, Buscar, Eliminar),
 * sin importar si los datos vienen de una base de datos real o de una lista en memoria.
 */
public interface ProductoService {

    /*
     * Metodo abstracto para obtener el catálogo completo.
     * Debe retornar una Lista de objetos Producto.
     */
    List<Producto> listar();

    /*
     * Metodo abstracto para buscar un producto específico por su ID.
     * Retorna un Optional para evitar errores si el producto no existe (NullPointerException).
     */
    Optional<Producto> porId(Long id);

    /*
     * Metodo abstracto para eliminar un producto del sistema dado su ID.
     */
    void eliminar(Long id);
}