package service;

import models.Producto;
import repositorio.ProductoRepositoryJdbcImplement;
import repositorio.Repository;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

/*
 * autor: Mathew Lara
 * fecha y version: 19/11/2025 version: 1.0
 * descripcion: Servicio que conecta la lógica de negocio con el repositorio JDBC.
 * Recibe la conexión (que viene del Filtro) y se la pasa al repositorio.
 * También convierte las excepciones SQL (técnicas) en excepciones de Servicio (lógicas).
 */
public class ProductoServiceJdbcImplement implements ProductoService {

    private Repository<Producto> repositoryJdbc;

    // Constructor: Inyecta la conexión al repositorio
    public ProductoServiceJdbcImplement(Connection connection) {
        this.repositoryJdbc = new ProductoRepositoryJdbcImplement(connection);
    }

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
            // Busca por ID y envuelve el resultado en un Optional (puede ser nulo)
            return Optional.ofNullable(repositoryJdbc.porId(id));
        } catch (SQLException throwables) {
            throw new ServiceJdbcException(throwables.getMessage(), throwables.getCause());
        }
    }

    @Override
    public void eliminar(Long id) {
        try {
            // Llama al repositorio para eliminar (lógicamente)
            repositoryJdbc.eliminar(id);
        } catch (SQLException throwables) {
            throw new ServiceJdbcException(throwables.getMessage(), throwables.getCause());
        }
    }
}