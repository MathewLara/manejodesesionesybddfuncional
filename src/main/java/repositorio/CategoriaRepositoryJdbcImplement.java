package repositorio;

import models.Categoria;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/*
 * autor: Mathew Lara
 * fecha y version: 20/11/2025 version: 1.0
 * descripcion: Implementación JDBC del repositorio para la entidad Categoria.
 * Se encarga de leer las categorías desde la base de datos.
 * Utilizada principalmente para llenar los selectores en los formularios.
 */
public class CategoriaRepositoryJdbcImplement implements Repository<Categoria> {

    private Connection conn;

    public CategoriaRepositoryJdbcImplement(Connection conn) {
        this.conn = conn;
    }

    @Override
    public List<Categoria> listar() throws SQLException {
        List<Categoria> categorias = new ArrayList<>();
        try (Statement stmt = conn.createStatement();
             // Ejecutamos la consulta para traer todas las categorías
             ResultSet rs = stmt.executeQuery("SELECT * FROM categoria")) {
            while (rs.next()) {
                categorias.add(getCategoria(rs));
            }
        }
        return categorias;
    }

    @Override
    public Categoria porId(Long id) throws SQLException {
        Categoria categoria = null;
        try (PreparedStatement stmt = conn.prepareStatement("SELECT * FROM categoria WHERE id = ?")) {
            stmt.setLong(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    categoria = getCategoria(rs);
                }
            }
        }
        return categoria;
    }

    @Override
    public void guardar(Categoria categoria) throws SQLException {
        // No requerido por ahora (solo leemos categorías)
    }

    @Override
    public void eliminar(Long id) throws SQLException {
        // No requerido por ahora
    }

    /*
     * Metodo auxiliar para mapear los datos de la BDD a objetos Java.
     * OJO: Aquí usamos los nombres EXACTOS de las columnas de la base de datos.
     */
    private Categoria getCategoria(ResultSet rs) throws SQLException {
        Categoria c = new Categoria();
        c.setId(rs.getLong("id"));

        // Mapeamos las columnas usando los nombres de la tabla
        c.setNombre(rs.getString("nombre"));
        c.setDescripcion(rs.getString("descripcion")); // Sin la 'r', tal como está en la BDD
        c.setEstado(rs.getInt("estado"));

        return c;
    }
}