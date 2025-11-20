package models;
import java.time.LocalDate;

/*
 * autor: Mathew Lara
 * fecha y version: 19/11/2025 version: 1.0
 * descripcion: Clase Modelo que representa la entidad Producto.
 * Mapea las columnas de la tabla 'productos' de la base de datos a atributos de Java.
 * Incluye relaciones como 'Categoria' y manejo de fechas con LocalDate.
 */
public class Producto {
    private Long id;
    private String nombre;
    private Categoria categoria;
    private double precio;
    private int stock;
    private String descripcion;
    private LocalDate fechaElaboracion;
    private LocalDate fechaCaducidad;
    private int condicion; // 1 para activo, 0 para eliminado

    // Constructor vacío necesario para frameworks y creación simple
    public Producto() {
    }

    // Constructor completo para inicializar todos los datos de golpe
    public Producto(Long id, int condicion, LocalDate fechaCaducidad, LocalDate fechaElaboracion, String descripcion, int stock, double precio, String nombre, String tipo) {
        this.id = id;
        this.condicion = condicion;
        this.categoria = new Categoria();
        this.categoria.setNombre(tipo); // Seteamos el nombre de categoría directamente
        this.fechaCaducidad = fechaCaducidad;
        this.fechaElaboracion = fechaElaboracion;
        this.descripcion = descripcion;
        this.stock = stock;
        this.precio = precio;
        this.nombre = nombre;
    }

    // --- Getters y Setters estándar para acceder a los datos ---

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    // ... (resto de getters y setters igual)
    public int getCondicion() { return condicion; }
    public void setCondicion(int condicion) { this.condicion = condicion; }
    public LocalDate getFechaCaducidad() { return fechaCaducidad; }
    public void setFechaCaducidad(LocalDate fechaCaducidad) { this.fechaCaducidad = fechaCaducidad; }
    public LocalDate getFechaElaboracion() { return fechaElaboracion; }
    public void setFechaElaboracion(LocalDate fechaElaboracion) { this.fechaElaboracion = fechaElaboracion; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
    public Categoria getCategoria() { return categoria; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
}