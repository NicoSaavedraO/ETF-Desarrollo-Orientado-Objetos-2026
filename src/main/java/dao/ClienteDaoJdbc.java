package dao;

import ConexionDB.ConexionDB;
import model.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ClienteDaoJdbc implements ClienteDAO {

    @Override
    public void guardar(Cliente cliente) throws PersistenciaException {
        String sql = "INSERT INTO cliente (codigo, nombre, correo) VALUES (?, ?, ?)";
        try (Connection conn = ConexionDB.abrir();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, cliente.getCodCliente());
            ps.setString(2, cliente.getNombre());
            ps.setString(3, cliente.getCorreo());

            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new PersistenciaException("No se pudo registrar el cliente en la base de datos.");
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error de base de datos al guardar el cliente: " + e.getMessage(), e);
        }
    }

    @Override
    public Optional<Cliente> buscarPorCodigo(String codigo) throws PersistenciaException {
        String sql = "SELECT codigo, nombre, correo FROM cliente WHERE codigo = ?";
        try (Connection conn = ConexionDB.abrir();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Cliente c = new Cliente(
                            rs.getString("codigo"),
                            rs.getString("nombre"),
                            rs.getString("correo")
                    );
                    return Optional.of(c);
                }
            }
            return Optional.empty();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al buscar el cliente: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Cliente> listarTodos() throws PersistenciaException {
        List<Cliente> clientes = new ArrayList<>();
        String sql = "SELECT codigo, nombre, correo FROM cliente ORDER BY codigo ASC";
        try (Connection conn = ConexionDB.abrir();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                clientes.add(new Cliente(
                        rs.getString("codigo"),
                        rs.getString("nombre"),
                        rs.getString("correo")
                ));
            }
            return clientes;
        } catch (SQLException e) {
            throw new PersistenciaException("Error al listar los clientes: " + e.getMessage(), e);
        }
    }

    @Override
    public boolean existeCodigo(String codigo) throws PersistenciaException {
        return buscarPorCodigo(codigo).isPresent();
    }
}