package repositorio;

import java.sql.SQLException;
import java.util.List;

/*
 * autor: Mathew Lara
 * fecha y version: 19/11/2025 version: 1.0
 * descripcion: Interfaz genérica que define el contrato para el repositorio (Patrón DAO).
 * Define las operaciones CRUD básicas (Crear, Leer, Actualizar, Eliminar)
 * que cualquier entidad (como Producto o Usuario) debe implementar.
 * El parametro <T> indica que puede trabajar con cualquier tipo de objeto.
 */
public interface Repository<T> {

    // Metodo para obtener una lista completa de todos los registros
    List<T> listar() throws SQLException;

    // Metodo para buscar un registro específico por su ID único
    T porId(Long id) throws SQLException;

    // Metodo que maneja tanto la creación (INSERT) como la actualización (UPDATE)
    void guardar(T t) throws SQLException;

    // Metodo para eliminar un registro mediante su ID
    void eliminar(Long id) throws SQLException;
}
