package dao;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class OdenImpresionDaoJava implements OrdenImpresionDAO{


    @Override
    public boolean insertar(OdenImpresionDaoJava orden) throws SQLException {
        return false;
    }

    @Override
    public boolean actualizar(OdenImpresionDaoJava orden) throws SQLException {
        return false;
    }

    @Override
    public boolean eliminar(String codigo) throws SQLException {
        return false;
    }

    @Override
    public Optional<OdenImpresionDaoJava> buscarPorCodigo(String codigo) throws SQLException {
        return Optional.empty();
    }

    @Override
    public List<OdenImpresionDaoJava> listarTodas() throws SQLException {
        return List.of();
    }

    @Override
    public boolean existeCodigo(String codigo) throws SQLException {
        return false;
    }
}
