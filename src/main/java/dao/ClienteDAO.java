package dao;

import model.Cliente;
import java.util.List;
import java.util.Optional;

public interface ClienteDAO {
    void guardar(Cliente cliente) throws PersistenciaException;
    Optional<Cliente> buscarPorCodigo(String codigo) throws PersistenciaException;
    List<Cliente> listarTodos() throws PersistenciaException;
    boolean existeCodigo(String codigo) throws PersistenciaException;
}