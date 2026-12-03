package dao;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface ClienteDAO {
    boolean insertar(ClienteDaoJava cliente) throws SQLException;
    Optional<ClienteDaoJava> buscarPorCodigo(String codigo) throws SQLException;
    List<ClienteDaoJava> listarTodos() throws SQLException;
    boolean existeCodigo(String codigo) throws SQLException;
}
