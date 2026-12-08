package controller;
import dao.PersistenciaException;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;
import model.OrdenImpresion;
import repository.EcoPrintRepository;

import java.util.Optional;

public class MainController {
    @FXML private TextField txtBuscar;
    @FXML private TableView<OrdenImpresion> tblOrdenes;
    @FXML private TableColumn<OrdenImpresion, String> colCodigo;
    @FXML private TableColumn<OrdenImpresion, String> colTipo;
    @FXML private TableColumn<OrdenImpresion, String> colCliente;
    @FXML private TableColumn<OrdenImpresion, String> colDescripcion;
    @FXML private TableColumn<OrdenImpresion, String> colEstado;
    @FXML private TableColumn<OrdenImpresion, Number> colValor;
    @FXML private TextArea txtResumen;

    private EcoPrintRepository repository;
    private final ObservableList<OrdenImpresion> listaOrdenes = FXCollections.observableArrayList();

    public void setRepository(EcoPrintRepository repository){
        this.repository = repository;
        recargarTabla();
    }
    @FXML
    public void initialize() {
        colCodigo.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getCodigo()));
        colTipo.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getClass().getSimpleName()));
        colCliente.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getCliente().getNombre()));
        colDescripcion.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getDescripcion()));
        colEstado.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getEstado()));
        colValor.setCellValueFactory(cell -> new SimpleIntegerProperty(cell.getValue().calcularValor()));

        FilteredList<OrdenImpresion> listaFiltrada = new FilteredList<>(listaOrdenes, p -> true);
        txtBuscar.textProperty().addListener((obs, anterior, nuevoTexto) -> {
            listaFiltrada.setPredicate(orden -> {
                if (nuevoTexto == null || nuevoTexto.isBlank()) {
                    return true;
                }
                String filtro = nuevoTexto.toLowerCase();
                return orden.getCodigo().toLowerCase().contains(filtro)
                        || orden.getCliente().getNombre().toLowerCase().contains(filtro);
            });
        });
        tblOrdenes.setItems(listaFiltrada);

        tblOrdenes.getSelectionModel().selectedItemProperty().addListener((obs, anterior, seleccionada) -> {
            if (txtResumen != null) {
                txtResumen.setText(seleccionada != null ? seleccionada.obtenerResumen() : "");
            }
        });
    }

    public void recargarTabla() {
        try {
            listaOrdenes.setAll(repository.obtenerOrdenes());
        } catch (PersistenciaException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de Base de Datos", e.getMessage());
        }
    }

    @FXML
    private void onLimpiarBusqueda() {
        txtBuscar.clear();
    }

    @FXML
    private void onNuevaOrden() {
        abrirFormulario(null);
    }

    @FXML
    private void onEditarOrden() {
        OrdenImpresion seleccionada = tblOrdenes.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Atención", "Seleccione una orden de la tabla.");
            return;
        }
        if ("Finalizada".equalsIgnoreCase(seleccionada.getEstado())) {
            mostrarAlerta(Alert.AlertType.WARNING, "Acción bloqueada", "Una orden finalizada no puede editarse.");
            return;
        }
        abrirFormulario(seleccionada);
    }

    @FXML
    private void onAvanzarEstado() {
        OrdenImpresion seleccionada = tblOrdenes.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Atención", "Seleccione una orden de la tabla.");
            return;
        }
        try {
            String siguienteEstado = "Pendiente".equalsIgnoreCase(seleccionada.getEstado())
                    ? "En proceso"
                    : "Finalizada";

            seleccionada.setEstado(siguienteEstado);
            repository.actualizarOrden(seleccionada);

            tblOrdenes.refresh();
            if (txtResumen != null) {
                txtResumen.setText(seleccionada.obtenerResumen());
            }
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error al cambiar estado", e.getMessage());
            recargarTabla();
        }
    }

    @FXML
    private void onEliminarOrden() {
        OrdenImpresion seleccionada = tblOrdenes.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Atención", "Seleccione una orden de la tabla.");
            return;
        }
        if ("Finalizada".equalsIgnoreCase(seleccionada.getEstado())) {
            mostrarAlerta(Alert.AlertType.WARNING, "Acción bloqueada", "Una orden finalizada no puede eliminarse.");
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText(null);
        confirmacion.setContentText("¿Está seguro de eliminar la orden " + seleccionada.getCodigo() + "?");

        Optional<ButtonType> respuesta = confirmacion.showAndWait();
        if (respuesta.isPresent() && respuesta.get() == ButtonType.OK) {
            try {
                repository.eliminarOrden(seleccionada.getCodigo());
                listaOrdenes.remove(seleccionada);
                if (txtResumen != null) {
                    txtResumen.clear();
                }
            } catch (PersistenciaException | IllegalArgumentException e) {
                mostrarAlerta(Alert.AlertType.ERROR, "Error al eliminar", e.getMessage());
            }
        }
    }

    private void abrirFormulario(OrdenImpresion ordenParaEditar) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/OrdenFormView.fxml"));
            Scene scene = new Scene(loader.load());
            scene.getStylesheets().add(getClass().getResource("/css/EcoPrint.css").toExternalForm());

            OrdenFormController formController = loader.getController();
            formController.inicializarDatos(repository, ordenParaEditar);

            Stage modal = new Stage();
            modal.initModality(Modality.APPLICATION_MODAL);
            modal.setTitle(ordenParaEditar == null ? "Registrar Nueva Orden" : "Editar Orden");
            modal.setScene(scene);
            modal.showAndWait();

            recargarTabla();
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de interfaz", "No se pudo abrir el formulario: " + e.getMessage());
        }
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
