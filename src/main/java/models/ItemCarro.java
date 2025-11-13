package models;

import java.util.Objects;

/*
 * autor: Mathew Lara
 * fecha y version: 12/11/2025 version: 1.0
 * descripcion: Clase que modela un ítem del carro de compras.
 * Representa la relación entre un producto y la cantidad que lleva el usuario.
 * (Ejemplo: 2 unidades del producto "Laptop").
 */
public class ItemCarro {
    private int cantidad;
    private Producto producto;

    // Constructor: Inicializa el ítem con una cantidad y el producto específico.
    public ItemCarro(int cantidad, Producto producto) {
        this.cantidad = cantidad;
        this.producto = producto;
    }

    // --- Getters y Setters ---

    public int getCantidad() { return cantidad;}

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public Producto getProducto() { return producto;}

    public void setProducto(Producto producto) {this.producto = producto;}

    /*
     * Metodo equals: Fundamental para el funcionamiento del carro.
     * Permite comparar si dos items son "iguales".
     * Consideramos que son iguales si tienen el mismo ID de producto
     * y la misma cantidad. Esto ayuda a saber si el producto ya existe en la lista.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        ItemCarro itemCarro = (ItemCarro) o;
        // Compara los IDs de los productos y las cantidades
        return Objects.equals(producto.getId(), itemCarro.producto.getId())
                && Objects.equals(cantidad, itemCarro.cantidad);
    }

    /*
     * Metodo que calcula el precio total de esta línea.
     * Multiplica la cantidad de productos por el precio unitario.
     */
    public double getSubtotal (){
        return cantidad * producto.getPrecio();
    }
}
