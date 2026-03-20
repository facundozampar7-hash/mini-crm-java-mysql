package dao;

import config.ConexionDB;
import entities.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ClienteDAO {

    // 🔹 GUARDAR CLIENTE
    public void guardarCliente(Cliente cliente) {
        String sql = "INSERT INTO clientes (nombre, telefono, monto) VALUES (?, ?, ?)";

        Connection conn = ConexionDB.conectar();

        if (conn == null) {
            System.out.println("No se pudo conectar a la base de datos.");
            return;
        }

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, cliente.getNombre());
            stmt.setString(2, cliente.getTelefono());
            stmt.setDouble(3, cliente.getMonto());

            stmt.executeUpdate();

            System.out.println("Cliente guardado correctamente 🔥");

        } catch (SQLException e) {
            System.out.println("Error al guardar cliente: " + e.getMessage());
        }
    }

    // 🔹 LISTAR CLIENTES
    public void listarClientes() {
        String sql = "SELECT * FROM clientes";

        Connection conn = ConexionDB.conectar();

        if (conn == null) {
            System.out.println("No se pudo conectar a la base de datos.");
            return;
        }

        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            System.out.println("\n=== LISTA DE CLIENTES ===");

            while (rs.next()) {
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                String telefono = rs.getString("telefono");
                double monto = rs.getDouble("monto");

                System.out.println("ID: " + id +
                        " | Nombre: " + nombre +
                        " | Telefono: " + telefono +
                        " | Monto: $" + monto);
            }

        } catch (SQLException e) {
            System.out.println("Error al listar clientes: " + e.getMessage());
        }
    }

    // 🔹 BUSCAR CLIENTE POR ID
    public Cliente buscarClientePorId(int idBuscado) {
        String sql = "SELECT * FROM clientes WHERE id = ?";

        Connection conn = ConexionDB.conectar();

        if (conn == null) {
            System.out.println("No se pudo conectar a la base de datos.");
            return null;
        }

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idBuscado);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {
                    int id = rs.getInt("id");
                    String nombre = rs.getString("nombre");
                    String telefono = rs.getString("telefono");
                    double monto = rs.getDouble("monto");

                    return new Cliente(id, nombre, telefono, monto);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar cliente: " + e.getMessage());
        }

        return null;
    }

    // 🔹 ACTUALIZAR CLIENTE
    public void actualizarCliente(Cliente cliente) {
        String sql = "UPDATE clientes SET nombre = ?, telefono = ?, monto = ? WHERE id = ?";

        Connection conn = ConexionDB.conectar();

        if (conn == null) {
            System.out.println("No se pudo conectar a la base de datos.");
            return;
        }

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, cliente.getNombre());
            stmt.setString(2, cliente.getTelefono());
            stmt.setDouble(3, cliente.getMonto());
            stmt.setInt(4, cliente.getId());

            int filas = stmt.executeUpdate();

            if (filas > 0) {
                System.out.println("Cliente actualizado correctamente.");
            } else {
                System.out.println("No se encontró el cliente.");
            }

        } catch (SQLException e) {
            System.out.println("Error al actualizar cliente: " + e.getMessage());
        }
    }

    // 🔹 ELIMINAR CLIENTE
    public void eliminarCliente(int id) {
        String sql = "DELETE FROM clientes WHERE id = ?";

        Connection conn = ConexionDB.conectar();

        if (conn == null) {
            System.out.println("No se pudo conectar a la base de datos.");
            return;
        }

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            int filas = stmt.executeUpdate();

            if (filas > 0) {
                System.out.println("Cliente eliminado correctamente.");
            } else {
                System.out.println("No se encontró el cliente.");
            }

        } catch (SQLException e) {
            System.out.println("Error al eliminar cliente: " + e.getMessage());
        }
    }
}