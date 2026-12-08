package dao;

import model.OrdenImpresion;
import java.util.List;
import java.util.Optional;

public interface OrdenImpresionDAO {
    void guardar(OrdenImpresion orden) throws PersistenciaException;
    void actualizar(OrdenImpresion orden) throws PersistenciaException;
    void eliminar(String codigo) throws PersistenciaException;
    Optional<OrdenImpresion> buscarPorCodigo(String codigo) throws PersistenciaException;
    List<OrdenImpresion> listarTodas() throws PersistenciaException;
    boolean existeCodigo(String codigo) throws PersistenciaException;
}