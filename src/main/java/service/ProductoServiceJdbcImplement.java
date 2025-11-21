package service;

import models.Categoria;
import models.Producto;
import repositorio.CategoriaRepositoryJdbcImplement;
import repositorio.ProductoRepositoryJdbcImplement;
import repositorio.Repository;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

/*
 * autor: Mathew Lara
 * fecha y version: 20/11/2025 version: 3.0
 * descripcion: Implementación del servicio que conecta la lógica de negocio con la BDD.
 * ACTUALIZACIÓN: Ahora gestiona dos repositorios (Producto y Categoria) usando la misma conexión
 * para poder realizar operaciones sobre ambas tablas en la misma petición.
 */
public class ProductoServiceJdbcImplement implements ProductoService {

    // Declaramos los dos repositorios que necesitamos
    private Repository<Producto> repositoryJdbc;
    private Repository<Categoria> repositoryCategoriaJdbc;

    /*
     * Constructor:
     * Recibe la conexión activa (desde el Filtro) e inicializa ambos repositorios.
     * Esto permite que todas las operaciones de esta petición usen la misma transacción.
     */
    public ProductoServiceJdbcImplement(Connection connection) {
        this.repositoryJdbc = new ProductoRepositoryJdbcImplement(connection);
        this.repositoryCategoriaJdbc = new CategoriaRepositoryJdbcImplement(connection);
    }

    // --- MÉTODOS DE PRODUCTOS (Delegan al repositorio de productos) ---

    @Override
    public List<Producto> listar() {
        try {
            // Llama al repositorio para obtener la lista
            return repositoryJdbc.listar();
        } catch (SQLException throwables) {
            // Si falla, envuelve el error en nuestra excepción personalizada
            throw new ServiceJdbcException(throwables.getMessage(), throwables.getCause());
        }
    }

    @Override
    public Optional<Producto> porId(Long id) {
        try {
            return Optional.ofNullable(repositoryJdbc.porId(id));
        } catch (SQLException throwables) {
            throw new ServiceJdbcException(throwables.getMessage(), throwables.getCause());
        }
    }

    @Override
    public void guardar(Producto producto) {
        try {
            repositoryJdbc.guardar(producto);
        } catch (SQLException throwables) {
            throw new ServiceJdbcException(throwables.getMessage(), throwables.getCause());
        }
    }

    @Override
    public void eliminar(Long id) {
        try {
            repositoryJdbc.eliminar(id);
        } catch (SQLException throwables) {
            throw new ServiceJdbcException(throwables.getMessage(), throwables.getCause());
        }
    }

    // --- MÉTODOS DE CATEGORÍAS (Delegan al repositorio de categorías) ---

    /*
     * Obtiene la lista de categorías disponibles.
     * Útil para llenar listas desplegables (Select/Combobox) en los formularios.
     */
    @Override
    public List<Categoria> listarCategoria() {
        try {
            return repositoryCategoriaJdbc.listar();
        } catch (SQLException throwables) {
            throw new ServiceJdbcException(throwables.getMessage(), throwables.getCause());
        }
    }

    /*
     * Busca una categoría específica por su ID.
     */
    @Override
    public Optional<Categoria> porIdCategoria(Long id) {
        try {
            return Optional.ofNullable(repositoryCategoriaJdbc.porId(id));
        } catch (SQLException throwables) {
            throw new ServiceJdbcException(throwables.getMessage(), throwables.getCause());
        }
    }
}