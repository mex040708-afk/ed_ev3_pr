package com.erp.gestor;

import com.erp.modelo.Cliente;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GestorDatosBD extends GestorDatos implements IBD {

    private static final String URL = "jdbc:sqlite:clientes.db";
    private Connection conexion;

    public GestorDatosBD() {
        conectar();
        crearTablasSiNoExisten();
    }

    @Override
    public void conectar() {
        try {
            conexion = DriverManager.getConnection(URL);
            System.out.println("  Conexión a SQLite establecida.");
        } catch (SQLException e) {
            System.out.println("  Error al conectar con la BD: " + e.getMessage());
        }
    }

    @Override
    public void cerrarConexion() {
        try {
            if (conexion != null && !conexion.isClosed()) {
                conexion.close();
                System.out.println("  Conexión cerrada.");
            }
        } catch (SQLException e) {
            System.out.println("  Error al cerrar la conexión: " + e.getMessage());
        }
    }

    private void crearTablasSiNoExisten() {
        String sql = """
                CREATE TABLE IF NOT EXISTS clientes (
                    id        INTEGER PRIMARY KEY,
                    nombre    TEXT    NOT NULL,
                    direccion TEXT    NOT NULL
                )
                """;
        try (Statement stmt = conexion.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println("  Error al crear tabla: " + e.getMessage());
        }
    }

    @Override
    public void insertar(Cliente cliente) {
        String sql = "INSERT INTO clientes (id, nombre, direccion) VALUES (?, ?, ?)";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, cliente.getId());
            ps.setString(2, cliente.getNombre());
            ps.setString(3, cliente.getDireccion());
            ps.executeUpdate();
            System.out.println("  Cliente guardado en la base de datos.");
        } catch (SQLException e) {
            System.out.println("  Error al insertar: " + e.getMessage());
        }
    }

    @Override
    public void actualizar(Cliente cliente) {
        String sql = "UPDATE clientes SET nombre = ?, direccion = ? WHERE id = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getDireccion());
            ps.setInt(3, cliente.getId());
            int filas = ps.executeUpdate();
            if (filas > 0) {
                System.out.println("  Cliente actualizado en la base de datos.");
            } else {
                System.out.println("  Error: cliente no encontrado.");
            }
        } catch (SQLException e) {
            System.out.println("  Error al actualizar: " + e.getMessage());
        }
    }

    @Override
    public void borrar(int id) {
        String sql = "DELETE FROM clientes WHERE id = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, id);
            int filas = ps.executeUpdate();
            if (filas > 0) {
                System.out.println("  Cliente eliminado de la base de datos.");
            } else {
                System.out.println("  Error: cliente no encontrado.");
            }
        } catch (SQLException e) {
            System.out.println("  Error al borrar: " + e.getMessage());
        }
    }

    @Override
    public Cliente buscar(int id) {
        String sql = "SELECT * FROM clientes WHERE id = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Cliente(rs.getInt("id"), rs.getString("nombre"), rs.getString("direccion"));
            }
        } catch (SQLException e) {
            System.out.println("  Error al buscar: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<Cliente> listarTodos() {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM clientes ORDER BY id";
        try (Statement stmt = conexion.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Cliente(rs.getInt("id"), rs.getString("nombre"), rs.getString("direccion")));
            }
        } catch (SQLException e) {
            System.out.println("  Error al listar: " + e.getMessage());
        }
        return lista;
    }
}
