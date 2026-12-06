package model;

public class Afiche extends OrdenImpresion{
    private String tamano;
    private String acabado;
    private int TARIFAA3 = 2000;
    private int TARIFAA2 = 3500;
    private int TARIFAMATE = 0;
    private int TARIFABRILLANTE = 500;

    public Afiche(String codigo, String descripcion, int cantidadCopias, String estado, String referenciaAlCliente, String tamano, String acabado) {
        super(codigo, descripcion, cantidadCopias, estado, referenciaAlCliente);
        this.setTamano(tamano);
        this.setAcabado(acabado);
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

        if(tamano != null && (tamano.equalsIgnoreCase("A3") ||
                tamano.equalsIgnoreCase("A2"))){
            this.tamano = tamano;
        }else{
            throw new IllegalArgumentException("El tamaño solo puede ser A3 o A2");
        }
    }

    public String getAcabado() {
        return acabado;
    }

    public void setAcabado(String acabado) {
        if(acabado != null && (acabado.equalsIgnoreCase("Mate") ||
                acabado.equalsIgnoreCase("Brillante"))){
            this.acabado = acabado;
        }else{
            throw new IllegalArgumentException("EL acabo debe ser <mate> o <brillante>");
        }
    }

    @Override
    public int calcularValor() {
        if ("A3".equalsIgnoreCase(this.getTamano())) {
            if ("Mate".equalsIgnoreCase(this.getAcabado())) {
                return this.getCantidadCopias() * (this.TARIFAA3 + this.TARIFAMATE);
            }
            if ("Brillante".equalsIgnoreCase(this.getAcabado())) {
                return this.getCantidadCopias() * (this.TARIFAA3 + this.TARIFABRILLANTE);
            } else {
                System.out.println("El acabado debe ser <Mate> o <Brillante>");
                return 0;
            }
        }
        if ("A2".equalsIgnoreCase(this.getTamano())) {
            if ("Mate".equalsIgnoreCase(this.getAcabado())) {
                return this.getCantidadCopias() * (this.TARIFAA2 + this.TARIFAMATE);
            }
            if ("Brillante".equalsIgnoreCase(this.getAcabado())) {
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


    @Override
    public String obtenerResumen() {
        return "";
    }
}
