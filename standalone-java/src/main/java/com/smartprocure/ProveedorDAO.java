package com.smartprocure;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * Acceso a datos (CRUD) para la tabla proveedor usando PreparedStatement.
 */
public class ProveedorDAO {

    /**
     * Inserta un nuevo proveedor y asigna el ID generado al objeto recibido.
     *
     * @param proveedor datos del proveedor a registrar
     * @return true si el registro fue insertado correctamente
     * @throws SQLException si ocurre un error SQL (por ejemplo, NIT duplicado)
     */
    public boolean crear(Proveedor proveedor) throws SQLException {
        String sql = "INSERT INTO proveedor (razon_social, nit, estado) VALUES (?, ?, ?)";
        try (Connection conexion = Conexion.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            sentencia.setString(1, proveedor.getRazonSocial());
            sentencia.setString(2, proveedor.getNit());
            sentencia.setString(3, proveedor.getEstado());

            int filasAfectadas = sentencia.executeUpdate();
            if (filasAfectadas > 0) {
                try (ResultSet llavesGeneradas = sentencia.getGeneratedKeys()) {
                    if (llavesGeneradas.next()) {
                        proveedor.setId(llavesGeneradas.getInt(1));
                    }
                }
                return true;
            }
            return false;
        }
    }

    /**
     * Obtiene todos los proveedores ordenados por ID ascendente.
     *
     * @return lista de proveedores registrados
     * @throws SQLException si falla la consulta en MySQL
     */
    public List<Proveedor> listar() throws SQLException {
        String sql = "SELECT id, razon_social, nit, estado FROM proveedor ORDER BY id ASC";
        List<Proveedor> proveedores = new ArrayList<>();

        try (Connection conexion = Conexion.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {
                proveedores.add(mapearProveedor(resultado));
            }
        }
        return proveedores;
    }

    /**
     * Busca un proveedor por su número de NIT exacto.
     *
     * @param nit NIT del proveedor a consultar
     * @return el proveedor encontrado o null si no existe
     * @throws SQLException si falla la consulta en MySQL
     */
    public Proveedor buscarPorNit(String nit) throws SQLException {
        String sql = "SELECT id, razon_social, nit, estado FROM proveedor WHERE nit = ?";

        try (Connection conexion = Conexion.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, nit);
            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    return mapearProveedor(resultado);
                }
            }
        }
        return null;
    }

    /**
     * Actualiza la razón social, el NIT y el estado de un proveedor existente por ID.
     *
     * @param proveedor proveedor con el ID objetivo y los nuevos valores
     * @return true si se actualizó al menos un registro
     * @throws SQLException si ocurre un error SQL al actualizar
     */
    public boolean actualizar(Proveedor proveedor) throws SQLException {
        String sql = "UPDATE proveedor SET razon_social = ?, nit = ?, estado = ? WHERE id = ?";

        try (Connection conexion = Conexion.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, proveedor.getRazonSocial());
            sentencia.setString(2, proveedor.getNit());
            sentencia.setString(3, proveedor.getEstado());
            sentencia.setInt(4, proveedor.getId());

            return sentencia.executeUpdate() > 0;
        }
    }

    /**
     * Elimina un proveedor según su ID.
     *
     * @param id identificador del proveedor a eliminar
     * @return true si el registro fue eliminado
     * @throws SQLException si ocurre un error SQL al eliminar
     */
    public boolean eliminar(int id) throws SQLException {
        String sql = "DELETE FROM proveedor WHERE id = ?";

        try (Connection conexion = Conexion.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, id);
            return sentencia.executeUpdate() > 0;
        }
    }

    // Mapea una fila del ResultSet a una instancia de Proveedor
    private Proveedor mapearProveedor(ResultSet resultado) throws SQLException {
        return new Proveedor(
                resultado.getInt("id"),
                resultado.getString("razon_social"),
                resultado.getString("nit"),
                resultado.getString("estado")
        );
    }
}
