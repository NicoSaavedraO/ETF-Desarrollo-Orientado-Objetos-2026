package model;

public class Afiche extends OrdenImpresion{
    private String tamano;
    private String acabado;

    public Afiche(int codigo, String descripcion, int cantidadCopias, String estado, String referenciaAlCliente, String tamano, String acabado) {
        super(codigo, descripcion, cantidadCopias, estado, referenciaAlCliente);
        this.tamano = tamano;
        this.acabado = acabado;
    }

    public Afiche() {
        super();
        this.tamano = null;
        this.acabado = null;
    }

    @Override
    public int calcularValor() {
        return 0;
    }

    public String getTamano() {
        return tamano;
    }

    public void setTamano(String tamano) {
        this.tamano = tamano;
    }

    public String getAcabado() {
        return acabado;
    }

    public void setAcabado(String acabado) {
        this.acabado = acabado;
    }
}
