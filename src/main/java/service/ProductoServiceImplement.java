package service;

import models.Producto;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

/*
 * autor: Mathew Lara
 * fecha y version: 19/11/2025 version: 2.0
 * descripcion: Implementación "Mock" (Simulada) de ProductoService.
 * NO se conecta a la base de datos.
 * Sirve para pruebas rápidas o cuando aún no tenemos la BDD lista.
 * Trabaja con datos fijos en memoria o listas vacías.
 */
public class ProductoServiceImplement implements ProductoService {

    /*
     * Implementación de listar().
     * En este caso devuelve una lista inmutable vacía o fija.
     * Útil para probar la interfaz gráfica sin datos reales.
     */
    @Override
    public List<Producto> listar() {
        return List.of(); // Retorna lista vacía
    }

    /*
     * Implementación de porId().
     * Intenta buscar un producto en la lista simulada usando programación funcional (Streams).
     * 1. Convierte la lista en un flujo (stream).
     * 2. Filtra buscando aquel cuyo ID coincida.
     * 3. Devuelve el primero que encuentre envuelto en un Optional.
     */
    @Override
    public Optional<Producto> porId(Long id) {
        return listar().stream().filter(p -> p.getId().equals(id)).findAny();
    }

    /*
     * Implementación de eliminar().
     * Al ser una simulación, este metodo está vacío porque no hay base de datos
     * real de donde borrar el registro.
     */
    @Override
    public void eliminar(Long id) {
        // Metodo vacío intencionalmente para esta implementación Mock
    }
}