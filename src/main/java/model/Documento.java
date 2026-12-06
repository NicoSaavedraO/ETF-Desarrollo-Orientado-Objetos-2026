package model;

public class Documento extends OrdenImpresion{
    private int numeroPaginas;
    private String modalidad;
    private int TARIFABYN = 50;
    private int TARIFACOLOR = 150;


    public Documento(String codigo, String descripcion, int cantidadCopias, String estado, Cliente cliente, int numeroPaginas, String modalidad) {
        super(codigo, descripcion, cantidadCopias, estado, cliente);
        this.setNumeroPaginas(numeroPaginas);
        this.setModalidad(modalidad);
    }

    public Documento() {
        super();
        this.numeroPaginas = 0;
        this.modalidad = null;
    }

    @Override
    public int calcularValor() {
        if("Blanco y negro".equalsIgnoreCase(this.getModalidad())){
            return this.getNumeroPaginas() * this.getCantidadCopias() * TARIFABYN;
        }if("Color".equalsIgnoreCase(this.getModalidad())){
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
        if(numeroPaginas >= 1 && numeroPaginas <=500){
            this.numeroPaginas = numeroPaginas;
        }else{
            throw new IllegalArgumentException("El número de páginas debe estar entre 1 y 500.");
        }
    }

    public String getModalidad() {
        return modalidad;
    }

    public void setModalidad(String modalidad) {
        if(modalidad != null && (modalidad.equalsIgnoreCase("Blanco y negro") ||
                modalidad.equalsIgnoreCase("Color"))){
            this.modalidad = modalidad;
        }else{
            throw new IllegalArgumentException("La modalidad solo " +
                    "puede ser <Blanco y negro> o <Color>");
        }
    }

    @Override
    public String obtenerResumen() {
        int tarifaModalidad = 0;
        if("Blanco y negro".equalsIgnoreCase(this.getModalidad())){
            tarifaModalidad = TARIFABYN;
        }else if("Color".equalsIgnoreCase(this.getModalidad())){
            tarifaModalidad = TARIFACOLOR;
        }
        return "Documento\n" +
                "Código: "+this.getCodigo()+"\n"+
                "Descripción: "+this.getDescripcion()+"\n"+
                "Número de páginas: "+this.getNumeroPaginas()+"\n"+
                "Modalidad: "+this.getModalidad()+"\n"+
                "Tarifa modalidad: "+"$"+tarifaModalidad+"\n"+
                "Copias: "+this.getCantidadCopias()+"\n"+
                "Estado: "+this.getEstado()+"\n"+
                "Total: "+"$"+this.calcularValor();
    }
}
