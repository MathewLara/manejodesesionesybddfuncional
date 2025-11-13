package service;

import models.Producto;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

/*
 * autor: Mathew Lara
 * fecha y version: 12/11/2025 version: 2.0
 * descripcion: Implementacion concreta de la interfaz ProductoService.
 * Esta clase simula la obtencion de datos (como si fuera una
 * base de datos) y provee una lista fija de productos.
 */
public class ProductoServiceImplement implements ProductoService {

    /*
     * Implementacion del metodo abstracto listar().
     * Devuelve una lista fija de productos
     * usando el metodo Arrays.asList().
     */
    @Override
    public List<Producto> listar() {
        // Se retorna la lista de productos creada al momento
        return Arrays.asList(new Producto(1L, "laptop", "computacion", 523.21),
                new Producto(2L, "Mouse", "inalambrico", 15.25),
                new Producto(3L, "Impresora", "tinta continua", 256.25));
    }

    /*
     * Implementacion del metodo porId().
     * Busca un producto específico en la lista usando Streams.
     * - filter: filtra por el ID que coincida.
     * - findAny: devuelve el primero que encuentre (envuelto en Optional).
     */
    @Override
    public Optional<Producto> porId(Long id) {
        return listar().stream().filter(p -> p.getId().equals(id)).findAny();
    }
}