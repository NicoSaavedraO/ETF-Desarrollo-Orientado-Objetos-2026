package dao;

import ConexionDB.ConexionDB;
import model.Afiche;
import model.Cliente;
import model.Documento;
import model.OrdenImpresion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class OrdenImpresionDaoJdbc implements OrdenImpresionDAO {

    @Override
    public void guardar(OrdenImpresion orden) throws PersistenciaException {
        String sql = """
            INSERT INTO orden_impresion 
            (codigo, descripcion, cantidad_copias, estado, codigo_cliente, tipo_orden, 
             numero_paginas, modalidad, tamano, acabado)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;

        try (Connection conn = ConexionDB.abrir();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, orden.getCodigo());
            ps.setString(2, orden.getDescripcion());
            ps.setInt(3, orden.getCantidadCopias());
            ps.setString(4, orden.getEstado());
            ps.setString(5, orden.getCliente().getCodCliente());

            if (orden instanceof Documento doc) {
                ps.setString(6, "DOCUMENTO");
                ps.setInt(7, doc.getNumeroPaginas());
                ps.setString(8, doc.getModalidad());
                ps.setNull(9, Types.VARCHAR);
                ps.setNull(10, Types.VARCHAR);
            } else if (orden instanceof Afiche afiche) {
                ps.setString(6, "AFICHE");
                ps.setNull(7, Types.INTEGER);
                ps.setNull(8, Types.VARCHAR);
                ps.setString(9, afiche.getTamano());
                ps.setString(10, afiche.getAcabado());
            } else {
                throw new PersistenciaException("Tipo de orden de impresión no soportado.");
            }

            if (ps.executeUpdate() == 0) {
                throw new PersistenciaException("No se pudo guardar la orden de impresión.");
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al guardar la orden en MySQL: " + e.getMessage(), e);
        }
    }

    @Override
    public void actualizar(OrdenImpresion orden) throws PersistenciaException {
        String sql = """
            UPDATE orden_impresion 
            SET descripcion = ?, cantidad_copias = ?, estado = ?, codigo_cliente = ?,
                tipo_orden = ?, numero_paginas = ?, modalidad = ?, tamano = ?, acabado = ?
            WHERE codigo = ?
            """;

        try (Connection conn = ConexionDB.abrir();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, orden.getDescripcion());
            ps.setInt(2, orden.getCantidadCopias());
            ps.setString(3, orden.getEstado());
            ps.setString(4, orden.getCliente().getCodCliente());

            if (orden instanceof Documento doc) {
                ps.setString(5, "DOCUMENTO");
                ps.setInt(6, doc.getNumeroPaginas());
                ps.setString(7, doc.getModalidad());
                ps.setNull(8, Types.VARCHAR);
                ps.setNull(9, Types.VARCHAR);
            } else if (orden instanceof Afiche afiche) {
                ps.setString(5, "AFICHE");
                ps.setNull(6, Types.INTEGER);
                ps.setNull(7, Types.VARCHAR);
                ps.setString(8, afiche.getTamano());
                ps.setString(9, afiche.getAcabado());
            }

            ps.setString(10, orden.getCodigo());

            if (ps.executeUpdate() == 0) {
                throw new PersistenciaException("No se encontró la orden " + orden.getCodigo() + " para actualizar.");
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar la orden: " + e.getMessage(), e);
        }
    }

    @Override
    public void eliminar(String codigo) throws PersistenciaException {
        String sql = "DELETE FROM orden_impresion WHERE codigo = ?";
        try (Connection conn = ConexionDB.abrir();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, codigo);
            if (ps.executeUpdate() == 0) {
                throw new PersistenciaException("No se encontró la orden " + codigo + " para eliminar.");
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar la orden: " + e.getMessage(), e);
        }
    }

    @Override
    public Optional<OrdenImpresion> buscarPorCodigo(String codigo) throws PersistenciaException {
        String sql = """
            SELECT o.*, c.nombre AS nombre_cliente, c.correo AS correo_cliente
            FROM orden_impresion o
            INNER JOIN cliente c ON o.codigo_cliente = c.codigo
            WHERE o.codigo = ?
            """;

        try (Connection conn = ConexionDB.abrir();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapearOrden(rs));
                }
            }
            return Optional.empty();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al buscar la orden: " + e.getMessage(), e);
        }
    }

    @Override
    public List<OrdenImpresion> listarTodas() throws PersistenciaException {
        List<OrdenImpresion> lista = new ArrayList<>();
        String sql = """
            SELECT o.*, c.nombre AS nombre_cliente, c.correo AS correo_cliente
            FROM orden_impresion o
            INNER JOIN cliente c ON o.codigo_cliente = c.codigo
            ORDER BY o.codigo ASC
            """;

        try (Connection conn = ConexionDB.abrir();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearOrden(rs));
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenciaException("Error al listar las órdenes: " + e.getMessage(), e);
        }
    }

    @Override
    public boolean existeCodigo(String codigo) throws PersistenciaException {
        return buscarPorCodigo(codigo).isPresent();
    }

    private OrdenImpresion mapearOrden(ResultSet rs) throws SQLException {
        Cliente cliente = new Cliente(
                rs.getString("codigo_cliente"),
                rs.getString("nombre_cliente"),
                rs.getString("correo_cliente")
        );

        String codigo = rs.getString("codigo");
        String descripcion = rs.getString("descripcion");
        int copias = rs.getInt("cantidad_copias");
        String estado = rs.getString("estado");
        String tipo = rs.getString("tipo_orden");

        if ("DOCUMENTO".equalsIgnoreCase(tipo)) {
            return new Documento(
                    codigo, descripcion, copias, estado, cliente,
                    rs.getInt("numero_paginas"),
                    rs.getString("modalidad")
            );
        } else {
            return new Afiche(
                    codigo, descripcion, copias, estado, cliente,
                    rs.getString("tamano"),
                    rs.getString("acabado")
            );
        }
    }
}