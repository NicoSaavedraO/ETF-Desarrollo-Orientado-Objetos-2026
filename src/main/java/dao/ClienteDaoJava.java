package dao;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class ClienteDaoJava implements ClienteDAO {


    @Override
    public boolean insertar(ClienteDaoJava cliente) throws SQLException {
        return false;
    }

    @Override
    public Optional<ClienteDaoJava> buscarPorCodigo(String codigo) throws SQLException {
        return Optional.empty();
    }

    @Override
    public List<ClienteDaoJava> listarTodos() throws SQLException {
        return List.of();
    }

    @Override
    public boolean existeCodigo(String codigo) throws SQLException {
        return false;
    }
}
