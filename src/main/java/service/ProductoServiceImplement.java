package service;

import models.Categoria;
import models.Producto;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

/*
 * autor: Mathew Lara
 * fecha y version: 20/11/2025 version: 2.0
 * descripcion: Implementación "Mock" (Simulada) de ProductoService.
 * NO se conecta a la base de datos.
 * Sirve para pruebas rápidas o cuando aún no tenemos la BDD lista.
 * Retorna listas vacías o datos en memoria.
 */
public class ProductoServiceImplement implements ProductoService {

    /*
     * Implementación de listar().
     * En este caso devuelve una lista inmutable vacía.
     */
    @Override
    public List<Producto> listar() {
        return List.of(); // Retorna lista vacía
    }

    /*
     * Implementación de porId().
     * Intenta buscar un producto en la lista simulada usando streams.
     */
    @Override
    public Optional<Producto> porId(Long id) {
        return listar().stream().filter(p -> p.getId().equals(id)).findAny();
    }

    @Override
    public void guardar(Producto producto) {
        // Metodo vacío: No guarda nada porque no hay base de datos conectada
    }

    /*
     * Implementación de eliminar().
     * Metodo vacío intencionalmente para esta implementación Mock.
     */
    @Override
    public void eliminar(Long id) {
        // No hace nada
    }

    // --- Métodos Mock para Categoría ---

    @Override
    public List<Categoria> listarCategoria() {
        return List.of(); // Retorna lista vacía
    }

    @Override
    public Optional<Categoria> porIdCategoria(Long id) {
        return Optional.empty(); // Retorna vacío
    }
}