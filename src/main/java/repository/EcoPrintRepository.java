package repository;

import dao.ClienteDAO;
import dao.OrdenImpresionDAO;
import dao.PersistenciaException;
import model.Cliente;
import model.OrdenImpresion;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EcoPrintRepository {
    private final ClienteDAO clienteDAO;
    private final OrdenImpresionDAO ordenImpresionDAO;

    public EcoPrintRepository(ClienteDAO clienteDAO, OrdenImpresionDAO ordenImpresionDAO) {
        this.clienteDAO = clienteDAO;
        this.ordenImpresionDAO = ordenImpresionDAO;
    }
    public void registrarCliente(Cliente cliente) throws PersistenciaException {
        if(clienteDAO.existeCodigo(cliente.getCodCliente())){
            throw new IllegalArgumentException("Ya existe un cliente con este código.");
        }
        clienteDAO.guardar(cliente);
    }
    public List<Cliente> obtenerClientes() throws PersistenciaException{
        return clienteDAO.listarTodos();
    }
    public Optional<Cliente> buscarCliente(String codCliente) throws PersistenciaException{
        return clienteDAO.buscarPorCodigo(codCliente);
    }
    public void registrarOrden(OrdenImpresion orden) throws PersistenciaException{
        if(ordenImpresionDAO.existeCodigo(orden.getCodigo())){
            throw new IllegalArgumentException("Ya existe una orden de impresión con código "+orden.getCodigo());
        }ordenImpresionDAO.guardar(orden);
    }
    public void actualizarOrden(OrdenImpresion orden) throws PersistenciaException{
        Optional<OrdenImpresion> opt = ordenImpresionDAO.buscarPorCodigo(orden.getCodigo());
        if(opt.isEmpty()){
            throw new IllegalArgumentException("No existe una orden con código "+orden.getCodigo());
        }
        OrdenImpresion actual = opt.get();
        if("Finalizada".equalsIgnoreCase(actual.getEstado())){
            throw new IllegalArgumentException("Una orden finalizada no se puede modificar.");
        }
        ordenImpresionDAO.actualizar(orden);
    }

    public void eliminarOrden(String orden) throws PersistenciaException{
        Optional<OrdenImpresion> opt = ordenImpresionDAO.buscarPorCodigo(orden);
        if(opt.isEmpty()){
            throw new IllegalArgumentException("No existe la orden con código "+orden);

        }
        OrdenImpresion actual = opt.get();
        if("Finalizada".equalsIgnoreCase(actual.getEstado())){
            throw new IllegalArgumentException("Una orden finalizada no se puede eliminar.");
        }
        ordenImpresionDAO.eliminar(orden);
    }

    public List<OrdenImpresion> obtenerOrdenes() throws PersistenciaException{
        return ordenImpresionDAO.listarTodas();
    }

    public OrdenImpresion buscarOrden(String codigo) throws PersistenciaException{
        Optional<OrdenImpresion> opt = ordenImpresionDAO.buscarPorCodigo(codigo);
        if(opt.isEmpty()){
            return null;
        }
        return opt.get();
    }
    public List<OrdenImpresion> buscarOrden(Cliente cliente) throws PersistenciaException {
        List<OrdenImpresion> resultado = new ArrayList<>();
        for (OrdenImpresion busca : ordenImpresionDAO.listarTodas()) {
            if (busca.getCliente().getCodCliente().equalsIgnoreCase(cliente.getCodCliente())) {
                resultado.add(busca);
            }
        }
        return resultado;
    }



}
