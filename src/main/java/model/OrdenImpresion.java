package model;

public abstract class OrdenImpresion implements Resumible {
    private String codigo;
    private String descripcion;
    private int cantidadCopias;
    private String estado;
    private Cliente cliente;


    public OrdenImpresion(String codigo, String descripcion, int cantidadCopias, String estado, Cliente cliente) {
        if(codigo != null && codigo.matches("IMP-\\d{4}")){
            this.codigo = codigo;
        }else{
            throw new IllegalArgumentException("El código debe tener formato <IMP-0001>");
        }
        this.setDescripcion(descripcion);
        this.setCantidadCopias(cantidadCopias);
        this.estado = "Pendiente";
        this.setCliente(cliente);

    }

    public OrdenImpresion() {
        this.codigo = null;
        this.descripcion = null;
        this.cantidadCopias = 0;
        this.estado = "Pendiente";
        this.cliente = null;
    }

    public String getCodigo() {
        return codigo;
    }



    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        if(descripcion == null || descripcion.isBlank()) {
            throw new IllegalArgumentException("La descripción no puede estar vacía.");
        }else{
            this.descripcion = descripcion;
        }

    }

    public int getCantidadCopias() {
        return cantidadCopias;
    }

    public void setCantidadCopias(int cantidadCopias) {
        if(cantidadCopias >=1 && cantidadCopias <= 100){
            this.cantidadCopias = cantidadCopias;
        }else{
            throw new IllegalArgumentException("La cantidad de copias debe estar entre 1 y 100");
        }
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if(estado != null && (estado.equalsIgnoreCase("Pendiente")
                || estado.equalsIgnoreCase("En proceso")
                || estado.equalsIgnoreCase("Finalizada"))){
            this.estado = estado;
        }else{
            throw new IllegalArgumentException("El estado solo puede ser <Pendiente>, " +
                    "<En proceso>  o <Finalizada>");
        }
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        if(cliente == null){
            throw new IllegalArgumentException("La referencia al cliente no puede estar vacía.");
        }else{
            this.cliente = cliente;
        }
    }


    public abstract int calcularValor();

}
