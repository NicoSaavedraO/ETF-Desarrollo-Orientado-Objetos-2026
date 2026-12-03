package model;

public abstract class OrdenImpresion {
    private int codigo;
    private String descripcion;
    private int cantidadCopias;
    private String estado;
    private String referenciaAlCliente;

    public OrdenImpresion(int codigo, String descripcion, int cantidadCopias, String estado, String referenciaAlCliente) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.cantidadCopias = cantidadCopias;
        this.estado = estado;
        this.referenciaAlCliente = referenciaAlCliente;

    }

    public OrdenImpresion() {
        this.codigo = 0;
        this.descripcion = null;
        this.cantidadCopias = 0;
        this.estado = null;
        this.referenciaAlCliente = null;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getCantidadCopias() {
        return cantidadCopias;
    }

    public void setCantidadCopias(int cantidadCopias) {
        this.cantidadCopias = cantidadCopias;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getReferenciaAlCliente() {
        return referenciaAlCliente;
    }

    public void setReferenciaAlCliente(String referenciaAlCliente) {
        this.referenciaAlCliente = referenciaAlCliente;
    }
    public abstract int calcularValor();
}
