package models;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/*
 * autor: Mathew Lara
 * fecha y version: 13/11/2025 version: 2.0
 * descripcion: Clase que representa el carrito de compras (la sesión de compra).
 * Contiene una lista de ItemCarro y la lógica para añadir productos
 * o incrementar la cantidad si ya existen.
 */
public class DetalleCarro {
    // Lista que almacenará los items (productos + cantidad) del carro
    private List<ItemCarro> items;

    // Constructor: Inicializa la lista vacía
    public DetalleCarro() {
        this.items = new ArrayList<ItemCarro>();
    }

    /*
     * Metodo para agregar un producto al carro.
     * Lógica importante:
     * 1. Verifica si el producto ya existe en la lista.
     * 2. Si existe: Busca el ítem y le suma +1 a la cantidad.
     * 3. Si no existe: Lo añade como un nuevo ítem a la lista.
     */
    public void additemCarro(ItemCarro itemCarro) {
        // Verificamos si la lista ya contiene este ítem
        if (items.contains(itemCarro)) {
            // Usamos Streams para encontrar el ítem específico dentro de la lista
            Optional<ItemCarro> optionalItemCarro = items.stream()
                    .filter(i -> i.equals(itemCarro)) // Filtramos por igualdad
                    .findAny(); // Tomamos el que encuentre

            // Si lo encontró, aumentamos la cantidad
            if (optionalItemCarro.isPresent()) {
                ItemCarro i = optionalItemCarro.get();
                i.setCantidad(i.getCantidad() + 1);
            }
        } else {
            // Si no existe, lo añadimos tal cual
            this.items.add(itemCarro);
        }
    }

    // Retorna la lista completa de ítems
    public List<ItemCarro> getItems() {
        return items;
    }

    /*
     * Metodo para calcular el subtotal global del carro.
     * Suma los valores acumulados de los ítems.
     */
    public double getSubtotal() {
        return items.stream().mapToDouble(ItemCarro::getSubtotal).sum(); //.sum();
    }


    /*
     * Metodo para calcular el IVA.
     * Se calcula el 15% sobre el subtotal global.
     */
    public double getIva() {
        return getSubtotal() * 0.15;
    }

    /*
     * Metodo para calcular el Total Final a pagar.
     * Suma el Subtotal más el valor del IVA calculado.
     */
    public double getTotal() {
        return getSubtotal() + getIva();
    }
}