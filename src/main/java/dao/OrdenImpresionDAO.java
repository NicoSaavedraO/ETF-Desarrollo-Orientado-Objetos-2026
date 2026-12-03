package dao;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface OrdenImpresionDAO {
    boolean insertar(OdenImpresionDaoJava orden) throws SQLException;
    boolean actualizar(OdenImpresionDaoJava orden) throws SQLException;
    boolean eliminar(String codigo) throws SQLException;
    Optional<OdenImpresionDaoJava> buscarPorCodigo(String codigo) throws SQLException;
    List<OdenImpresionDaoJava> listarTodas() throws SQLException;
    boolean existeCodigo(String codigo) throws SQLException;
}
