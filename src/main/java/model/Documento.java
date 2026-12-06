package model;

public class Documento extends OrdenImpresion{
    private int numeroPaginas;
    private String modalidad;
    private int TARIFABYN = 50;
    private int TARIFACOLOR = 150;


    public Documento(int codigo, String descripcion, int cantidadCopias, String estado, String referenciaAlCliente, int numeroPaginas, String modalidad) {
        super(codigo, descripcion, cantidadCopias, estado, referenciaAlCliente);
        this.numeroPaginas = numeroPaginas;
        this.modalidad = modalidad;
    }

    public Documento() {
        super();
        this.numeroPaginas = 0;
        this.modalidad = null;
    }

    @Override
    public int calcularValor() {
        if(this.getModalidad().equalsIgnoreCase("Blanco y negro")){
            return this.getNumeroPaginas() * this.getCantidadCopias() * TARIFABYN;
        }if(this.getModalidad().equalsIgnoreCase("Color")){
            return this.getNumeroPaginas() * this.getCantidadCopias() * TARIFACOLOR;
        }else{
            System.out.println("La modalidad de ser <Blanco y negro> o <Color>");
            return 0;
        }
    }

    public int getNumeroPaginas() {
        return numeroPaginas;
    }

    public void setNumeroPaginas(int numeroPaginas) {
        this.numeroPaginas = numeroPaginas;
    }

    public String getModalidad() {
        return modalidad;
    }

    public void setModalidad(String modalidad) {
        this.modalidad = modalidad;
    }
}
