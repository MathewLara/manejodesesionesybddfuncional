package service;

import models.Producto;
import java.util.List;
import java.util.Optional;

/*
 * autor: Mathew Lara
 * fecha y version: 12/11/2025 version: 2.0
 * descripcion: Interfaz que define el contrato para los servicios
 * relacionados con Producto. Establece los metodos que
 * cualquier clase de servicio de productos debe implementar.
 */
public interface ProductoService {
    /*
     * Metodo abstracto para listar todos los productos.
     * Retorna una Lista (List<Producto>) de objetos Producto.
     */
    List<Producto> listar();

    /*
     * Metodo abstracto para buscar un producto por su ID.
     * Retorna un Optional<Producto> para manejar de forma segura
     * si el producto se encuentra o no.
     */
    Optional<Producto> porId(Long id);
}