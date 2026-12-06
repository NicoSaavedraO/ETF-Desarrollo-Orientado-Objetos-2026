package model;

public class Afiche extends OrdenImpresion{
    private String tamano;
    private String acabado;
    private int TARIFAA3 = 2000;
    private int TARIFAA2 = 3500;
    private int TARIFAMATE = 0;
    private int TARIFABRILLANTE = 500;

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

    @Override
    public int calcularValor() {
        if (this.getTamano().equalsIgnoreCase("A3")) {
            if (this.getAcabado().equalsIgnoreCase("Mate")) {
                return this.getCantidadCopias() * (this.TARIFAA3 + this.TARIFAMATE);
            }
            if (this.getAcabado().equalsIgnoreCase("Brillante")) {
                return this.getCantidadCopias() * (this.TARIFAA3 + this.TARIFABRILLANTE);
            } else {
                System.out.println("El acabado debe ser <Mate> o <Brillante>");
                return 0;
            }
        }
        if (this.getTamano().equalsIgnoreCase("A2")) {
            if (this.getAcabado().equalsIgnoreCase("Mate")) {
                return this.getCantidadCopias() * (this.TARIFAA2 + this.TARIFAMATE);
            }
            if (this.getAcabado().equalsIgnoreCase("Brillante")) {
                return this.getCantidadCopias() * (this.TARIFAA2 + this.TARIFABRILLANTE);
            } else {
                System.out.println("El acabado debe ser <Mate> o <Brillante>");
                return 0;
            }
        } else {
            System.out.println("El tamaño debe ser A3 o A2");
            return 0;
        }

    }
}
