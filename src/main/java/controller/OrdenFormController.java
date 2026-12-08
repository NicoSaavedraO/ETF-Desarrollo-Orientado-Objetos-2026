package controller;

import dao.PersistenciaException;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import model.Afiche;
import model.Cliente;
import model.Documento;
import model.OrdenImpresion;
import repository.EcoPrintRepository;

public class OrdenFormController {

    @FXML private Label lblTituloForm;

    @FXML private TextField txtCodigo;
    @FXML private ComboBox<String> cmbTipo;
    @FXML private TextField txtDescripcion;
    @FXML private TextField txtCopias;

    @FXML private CheckBox chkNuevoCliente;
    @FXML private ComboBox<Cliente> cmbClientes;
    @FXML private TextField txtCodCliente;
    @FXML private TextField txtNomCliente;
    @FXML private TextField txtCorreoCliente;

    @FXML private TextField txtPaginas;
    @FXML private ComboBox<String> cmbModalidad;

    @FXML private ComboBox<String> cmbTamano;
    @FXML private ComboBox<String> cmbAcabado;

    private EcoPrintRepository repository;
    private OrdenImpresion ordenParaEditar;

    @FXML
    public void initialize() {
        cmbTipo.setItems(FXCollections.observableArrayList("Documento", "Afiche"));
        cmbModalidad.setItems(FXCollections.observableArrayList("Blanco y negro", "Color"));
        cmbTamano.setItems(FXCollections.observableArrayList("A3", "A2"));
        cmbAcabado.setItems(FXCollections.observableArrayList("Mate", "Brillante"));

        cmbTipo.valueProperty().addListener((obs, anterior, tipoSeleccionado) -> {
            actualizarCamposPorTipo(tipoSeleccionado);
        });

        chkNuevoCliente.selectedProperty().addListener((obs, anterior, esNuevo) -> {
            alternarCamposCliente(esNuevo);
        });

        cmbTipo.setValue("Documento");
        actualizarCamposPorTipo("Documento");
        chkNuevoCliente.setSelected(false);
        alternarCamposCliente(false);
    }

    public void inicializarDatos(EcoPrintRepository repository, OrdenImpresion orden) {
        this.repository = repository;
        this.ordenParaEditar = orden;

        cargarComboClientes();

        if (orden != null) {
            lblTituloForm.setText("Editar Orden de Impresión");
            txtCodigo.setText(orden.getCodigo());
            txtCodigo.setDisable(true);
            txtDescripcion.setText(orden.getDescripcion());
            txtCopias.setText(String.valueOf(orden.getCantidadCopias()));
            cmbClientes.setValue(orden.getCliente());
            cmbTipo.setDisable(true);

            if (orden instanceof Documento) {
                Documento doc = (Documento) orden;
                cmbTipo.setValue("Documento");
                txtPaginas.setText(String.valueOf(doc.getNumeroPaginas()));
                cmbModalidad.setValue(doc.getModalidad());
            } else if (orden instanceof Afiche) {
                Afiche afiche = (Afiche) orden;
                cmbTipo.setValue("Afiche");
                cmbTamano.setValue(afiche.getTamano());
                cmbAcabado.setValue(afiche.getAcabado());
            }
        }
    }

    @FXML
    private void onGuardar() {
        try {
            Cliente cliente;
            if (chkNuevoCliente.isSelected()) {
                cliente = new Cliente(
                        txtCodCliente.getText(),
                        txtNomCliente.getText(),
                        txtCorreoCliente.getText()
                );
                repository.registrarCliente(cliente);
            } else {
                cliente = cmbClientes.getValue();
                if (cliente == null) {
                    throw new IllegalArgumentException("Debe seleccionar un cliente existente o registrar uno nuevo.");
                }
            }

            String codigo = txtCodigo.getText();
            String descripcion = txtDescripcion.getText();
            int copias = Integer.parseInt(txtCopias.getText());
            String estado = (ordenParaEditar != null) ? ordenParaEditar.getEstado() : "Pendiente";

            OrdenImpresion orden;
            if ("Documento".equals(cmbTipo.getValue())) {
                int paginas = Integer.parseInt(txtPaginas.getText());
                String modalidad = cmbModalidad.getValue();
                orden = new Documento(codigo, descripcion, copias, estado, cliente, paginas, modalidad);
            } else {
                String tamano = cmbTamano.getValue();
                String acabado = cmbAcabado.getValue();
                orden = new Afiche(codigo, descripcion, copias, estado, cliente, tamano, acabado);
            }

            if (ordenParaEditar == null) {
                repository.registrarOrden(orden);
            } else {
                repository.actualizarOrden(orden);
            }

            cerrarVentana();

        } catch (NumberFormatException e) {
            mostrarAlerta("Error de formato", "Las copias y las páginas deben ser números enteros.");
        } catch (IllegalArgumentException e) {
            mostrarAlerta("Datos inválidos", e.getMessage());
        } catch (PersistenciaException e) {
            mostrarAlerta("Error de Base de Datos", e.getMessage());
        }
    }

    @FXML
    private void onCancelar() {
        cerrarVentana();
    }

    private void cargarComboClientes() {
        try {
            cmbClientes.setItems(FXCollections.observableArrayList(repository.obtenerClientes()));
        } catch (PersistenciaException e) {
            mostrarAlerta("Error al cargar clientes", e.getMessage());
        }
    }

    private void actualizarCamposPorTipo(String tipo) {
        boolean esDocumento = "Documento".equals(tipo);
        boolean esAfiche = "Afiche".equals(tipo);

        txtPaginas.setDisable(!esDocumento);
        cmbModalidad.setDisable(!esDocumento);

        cmbTamano.setDisable(!esAfiche);
        cmbAcabado.setDisable(!esAfiche);
    }

    private void alternarCamposCliente(boolean esNuevo) {
        cmbClientes.setDisable(esNuevo);
        txtCodCliente.setDisable(!esNuevo);
        txtNomCliente.setDisable(!esNuevo);
        txtCorreoCliente.setDisable(!esNuevo);
    }

    private void cerrarVentana() {
        Stage stage = (Stage) txtCodigo.getScene().getWindow();
        stage.close();
    }

    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
