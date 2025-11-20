package models;

/*
 * autor: Mathew Lara
 * fecha y version: 19/11/2025 version: 1.0
 * descripcion: Clase Modelo que representa la entidad Categoria.
 * Un producto pertenece a una categoría (Relación muchos a uno).
 */
public class Categoria {
    private Long id;
    private String nombre;
    private String descripcion;
    private int estado;

    public Categoria() {
    }

    // Constructor lleno
    public Categoria(Long id, int estado, String descripcion, String nombre) {
        this.id = id;
        this.estado = estado;
        this.descripcion = descripcion;
        this.nombre = nombre;
    }

    // --- Getters y Setters ---

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public int getEstado() { return estado; }
    public void setEstado(int estado) { this.estado = estado; }
}