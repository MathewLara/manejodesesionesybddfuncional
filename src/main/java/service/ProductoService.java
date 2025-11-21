package service;

import models.Categoria;
import models.Producto;

import java.util.List;
import java.util.Optional;

/*
 * autor: Mathew Lara
 * fecha y version: 20/11/2025 version: 3.0
 * descripcion: Interfaz que define el contrato de servicios.
 * Se ha actualizado para incluir la gestión de Categorías (listar y buscar),
 * lo cual es necesario para llenar el formulario de productos con el combo de categorías.
 */
public interface ProductoService {

    // --- Métodos para gestionar Productos ---

    /*
     * Obtiene la lista completa de productos.
     */
    List<Producto> listar();

    /*
     * Busca un producto por su ID.
     */
    Optional<Producto> porId(Long id);

    /*
     * Guarda un producto (sirve tanto para crear como para editar).
     */
    void guardar(Producto producto);

    /*
     * Elimina (o desactiva) un producto por su ID.
     */
    void eliminar(Long id);

    // --- Métodos para gestionar Categorías (Nuevos) ---

    /*
     * Obtiene todas las categorías disponibles en la base de datos.
     */
    List<Categoria> listarCategoria();

    /*
     * Busca una categoría específica por su ID.
     */
    Optional<Categoria> porIdCategoria(Long id);
}