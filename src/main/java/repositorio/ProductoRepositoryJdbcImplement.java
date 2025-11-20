package repositorio;

import models.Categoria;
import models.Producto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/*
 * autor: Mathew Lara
 * fecha y version: 19/11/2025 version: 1.0
 * descripcion: Implementación concreta del repositorio para la entidad Producto.
 * Utiliza JDBC para comunicarse directamente con la base de datos MySQL.
 * Se encarga de convertir los resultados SQL en objetos Java (Producto) y viceversa.
 */
public class ProductoRepositoryJdbcImplement implements Repository<Producto> {

    // Variable para manejar la conexión a la base de datos
    private Connection conn;

    /*
     * Constructor: Recibe la conexión activa.
     * Esto nos permite usar la misma conexión que se abrió en el Filtro o Servicio.
     */
    public ProductoRepositoryJdbcImplement(Connection conn) {
        this.conn = conn;
    }

    /*
     * Metodo listar:
     * Obtiene todos los productos de la base de datos que estén ACTIVOS.
     * 1. Crea la consulta SQL uniendo la tabla productos con categoria.
     * 2. Filtra solo los que tengan condicion = 1.
     * 3. Convierte cada fila del ResultSet en un objeto Producto y lo agrega a la lista.
     */
    @Override
    public List<Producto> listar() throws SQLException {
        List<Producto> productos = new ArrayList<>();
        try (Statement stmt = conn.createStatement();
             // Ejecutamos la consulta (Query)
             ResultSet rs = stmt.executeQuery("SELECT p.*, c.nombre as categoria FROM productos as p " +
                     "INNER JOIN categoria as c ON (p.id_categoria = c.id) " +
                     "WHERE p.condicion = 1 " +  // Solo traemos productos activos
                     "ORDER BY p.id ASC")) {

            // Recorremos los resultados fila por fila
            while (rs.next()) {
                Producto p = getProducto(rs); // Convertimos fila a objeto
                productos.add(p); // Agregamos a la lista final
            }
        }
        return productos;
    }

    /*
     * Metodo porId:
     * Busca un producto específico.
     * Utiliza PreparedStatement para evitar inyección SQL y asignar el parámetro ID.
     */
    @Override
    public Producto porId(Long id) throws SQLException {
        Producto producto = null;
        try (PreparedStatement stmt = conn.prepareStatement("SELECT p.*, c.nombre as categoria FROM productos as p " +
                "INNER JOIN categoria as c ON (p.id_categoria = c.id) WHERE p.id=?")) {

            stmt.setLong(1, id); // Asignamos el ID al signo de interrogación (?)

            try (ResultSet rs = stmt.executeQuery()) {
                // Si encontramos un resultado, lo convertimos a objeto
                if (rs.next()) {
                    producto = getProducto(rs);
                }
            }
        }
        return producto;
    }

    /*
     * Metodo guardar:
     * Decide inteligentemente si debe crear (INSERT) o actualizar (UPDATE).
     * 1. Si el producto tiene ID, significa que ya existe -> Hacemos UPDATE.
     * 2. Si no tiene ID (es null o 0), es nuevo -> Hacemos INSERT.
     */
    @Override
    public void guardar(Producto producto) throws SQLException {
        String sql;
        // Lógica para decidir entre Actualizar o Insertar
        if (producto.getId() != null && producto.getId() > 0) {
            sql = "UPDATE productos SET nombre=?, stock=?, precio=?, descripcion=?, fechaElaboracion=?, fechaCaducidad=?, id_categoria=?, condicion=?, Categoria=? WHERE id=?";
        } else {
            sql = "INSERT INTO productos (nombre, stock, precio, descripcion, fechaElaboracion, fechaCaducidad, id_categoria, condicion, Categoria) VALUES (?,?,?,?,?,?,?,?,?)";
        }

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            // Asignamos los valores a la consulta SQL paso a paso
            stmt.setString(1, producto.getNombre());
            stmt.setInt(2, producto.getStock());
            stmt.setDouble(3, producto.getPrecio());
            stmt.setString(4, producto.getDescripcion());
            // Convertimos LocalDate de Java a Date de SQL
            stmt.setDate(5, Date.valueOf(producto.getFechaElaboracion()));
            stmt.setDate(6, Date.valueOf(producto.getFechaCaducidad()));
            stmt.setLong(7, producto.getCategoria().getId());
            stmt.setInt(8, producto.getCondicion());

            // Manejo especial para el campo redundante 'Categoria' (texto)
            stmt.setString(9, producto.getCategoria().getNombre() != null ? producto.getCategoria().getNombre() : "General");

            // Si es UPDATE, necesitamos asignar el ID al final (parámetro 10)
            if (producto.getId() != null && producto.getId() > 0) {
                stmt.setLong(10, producto.getId());
            }

            // Ejecutamos la acción (Insert o Update)
            stmt.executeUpdate();
        }
    }

    /*
     * Metodo eliminar:
     * Realiza una BAJA LÓGICA.
     * No borra el registro físicamente de la tabla, sino que cambia su estado
     * (condicion) a 0 para que ya no aparezca en los listados, pero se conserve el historial.
     */
    @Override
    public void eliminar(Long id) throws SQLException {
        String sql = "UPDATE productos SET condicion = 0 WHERE id=?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);
            stmt.executeUpdate();
        }
    }

    /*
     * Metodo auxiliar (Mapper):
     * Se encarga de "mapear" o traducir una fila de la base de datos (ResultSet)
     * a un objeto Java completo (Producto).
     * Ayuda a no repetir este código en listar() y porId().
     */
    private Producto getProducto(ResultSet rs) throws SQLException {
        Producto p = new Producto();
        p.setId(rs.getLong("id"));
        p.setNombre(rs.getString("nombre"));
        p.setStock(rs.getInt("stock"));
        p.setPrecio(rs.getDouble("precio"));
        p.setDescripcion(rs.getString("descripcion"));

        // Conversión de fechas SQL a LocalDate
        p.setFechaElaboracion(rs.getDate("fechaElaboracion").toLocalDate());
        p.setFechaCaducidad(rs.getDate("fechaCaducidad").toLocalDate());

        p.setCondicion(rs.getInt("condicion"));

        // Reconstruimos el objeto Categoria asociado
        Categoria c = new Categoria();
        c.setId(rs.getLong("id_categoria"));
        c.setNombre(rs.getString("categoria"));
        p.setCategoria(c);

        return p;
    }
}