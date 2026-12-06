package model;

public class Cliente {
    private final String codCliente;
    private String nombre;
    private String correo;

    public Cliente(String codCliente, String nombre, String correo) {
        if(codCliente != null &&
                codCliente.matches("CLI-\\d{4}")){
            this.codCliente = codCliente;
        }else{
            throw new IllegalArgumentException("El código del cliente debe tener formato <CLI-0001>");
        }
        this.setNombre(nombre);
        this.setCorreo(correo);
    }

    public Cliente() {
        this.codCliente = null;
        this.nombre = null;
        this.correo = null;
    }

    public String getCodCliente() {
        return codCliente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if(nombre == null || nombre.isBlank()){
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        if(correo == null || correo.isBlank()  ||
                !correo.matches("[a-z0-9]+(\\.?[a-z0-9]*)+@(([a-z]+)\\.([a-z]+))")) {
            throw new IllegalArgumentException("El correo debe tener formato válido.");
        }
        this.correo = correo;

    }
}
