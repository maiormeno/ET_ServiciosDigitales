package cl.duoc.evaluaciontransversalmaira.controller;

import cl.duoc.evaluaciontransversalmaira.dao.ComponenteDAO;
import cl.duoc.evaluaciontransversalmaira.dao.OracleComponenteDAO;
import cl.duoc.evaluaciontransversalmaira.dao.PersistenciaException;
import cl.duoc.evaluaciontransversalmaira.model.Componente;
import cl.duoc.evaluaciontransversalmaira.model.Computador;
import cl.duoc.evaluaciontransversalmaira.model.Periferico;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;


public class MainController {

    //Agregar el DAO
    private final ComponenteDAO dao = new OracleComponenteDAO();

    //Componente
    @FXML private ComboBox<String> cbTipo;
    @FXML private TextField txtNombre;
    @FXML private TextField txtMarca;
    @FXML private TextField txtDuracionHoras;
    @FXML private CheckBox chkDispoInmediata;

    //Computador
    @FXML private TextField txtCodigo;
    @FXML private CheckBox chkPresentaImagen;
    @FXML private CheckBox chkInventariable;

    //Periferico
    @FXML private CheckBox chkEstado;

    //Botones
    @FXML private Button btnSolicitar;
    @FXML private Button btnCancelar;

    //Tabla
    @FXML private TableView<Componente> tabla;
    @FXML private TableColumn<Componente, Integer> colId;
    @FXML private TableColumn<Componente, String> colTipo;
    @FXML private TableColumn<Componente, String> colNombre;
    @FXML private TableColumn<Componente, String> colMarca;
    @FXML private TableColumn<Componente, Double> colDuracionHoras;

    //Alerta - mensaje
    @FXML private Label lblMensaje;

    //Cuando componente está en edición - null cuando registra una nueva
    private Componente componenteEnEdicion;

    //Inicializar
    @FXML
    private void initialize() {
        cbTipo.setItems(FXCollections.observableArrayList(Computador.TIPO, Periferico.TIPO));
        cbTipo.valueProperty().addListener((observableValue, anterior, actual) -> actualizarCamposPorTipo());
        colId.setCellValueFactory(componenteIntegerCellDataFeatures -> new SimpleObjectProperty<>(componenteIntegerCellDataFeatures.getValue().getId()));
        colTipo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTipo()));
        colNombre.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNombre()));
        colMarca.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getMarca()));
        colDuracionHoras.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getDuracionHoras()));
        tabla.setPlaceholder(new Label("No hay componentes para mostrar."));

        limpiarRegistro();
        cargarTabla();
    }

    //Acciones FXML

    //Solicitar
    @FXML
    private void onRegistrar() {
        if(!hayDao()) {
            return;
        }
        Componente componente;

        try {
            componente = crearComponenteDesdeRegistro();
        } catch (IllegalArgumentException e) {
            mostrarError(e.getMessage());
            return;
        }

        try {
            if(componenteEnEdicion == null) {
                dao.insertar(componente);
                cargarTabla();
                limpiarRegistro();
                mostrarExito(describir(componente) + " se ha registrado con éxito.");
            } else {
                componente.setId(componenteEnEdicion.getId());
                dao.actualizar(componente);
                cargarTabla();
                limpiarRegistro();
                mostrarExito(describir(componente) + " se ha actualizado con éxito.");
            }
        } catch (PersistenciaException e) {
            mostrarError(e.getMessage());
        }

    }

    //Editar
    @FXML
    private void onEditar() {
        Componente seleccionado = tabla.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarError("Selecciona un componente de la tabla para editar.");
            return;
        }

        componenteEnEdicion = seleccionado;
        cbTipo.setValue(seleccionado.getTipo());
        cbTipo.setDisable(true);
        txtNombre.setText(seleccionado.getNombre());
        txtMarca.setText(seleccionado.getMarca());
        txtDuracionHoras.setText(String.valueOf(seleccionado.getDuracionHoras()));
        chkDispoInmediata.setSelected(seleccionado.isDispoInmediata());

        if (seleccionado instanceof Computador computador) {
            txtCodigo.setText(computador.getCodigo());
            chkPresentaImagen.setSelected(computador.isPresentaImagen());
            chkInventariable.setSelected(computador.isEsInventariable());

        } else if (seleccionado instanceof Periferico periferico) {
            chkEstado.setSelected(periferico.isBuenEstado());
        }

        btnSolicitar.setText("Guardar cambios");
        btnCancelar.setDisable(false);
        txtNombre.requestFocus();

        mostrarInfo("Editando " + describir(seleccionado) + "Modifica sus datos y guarda cambios.");


    }

    //Cancelar edición
    @FXML
    private void onCancelar() {
        limpiarRegistro();
        mostrarInfo("Edición cancelada.");
    }

    //Eliminar
    @FXML
    private void onEliminar() {
        if (!hayDao()) {
            return;
        }

        Componente seleccionado = tabla.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarError("Selecciona el componente de la tabla a eliminar.");
            return;
        }

        try {
            dao.eliminar(seleccionado.getId());

            if (componenteEnEdicion != null && componenteEnEdicion.getId() == seleccionado.getId()) {
                limpiarRegistro();
            }

            cargarTabla();
            mostrarExito(describir(seleccionado) + " se ha eliminado correctamente.");
        } catch (PersistenciaException e) {
            mostrarError(e.getMessage());
        }

    }


    //Aparte - complemento

    //Carga - lectura
    private void cargarTabla() {
        if(!hayDao()) {
            tabla.getItems().clear();
            return;
        }
        try {
            tabla.setItems(FXCollections.observableArrayList(dao.obtenerTodos()));

        } catch (PersistenciaException e) {
            tabla.getItems().clear();
            mostrarError("Error en la lectura de la información: " + e.getMessage());
        }
    }

    //Verificar si está correctamente implementado el DAO
    private boolean hayDao() {
        if(dao == null) {
            mostrarError("No está implementado el DAO en el MainController");
            return false;
        }
        return true;
    }

    //Creacion complemento desde el registro
    private Componente crearComponenteDesdeRegistro() {
        String tipo = cbTipo.getValue();

        if(tipo == null) {
            throw new IllegalArgumentException("Selecciona el tipo de componente.");
        }

        String nombre = txtNombre.getText();
        String marca = txtMarca.getText();
        double duracionHoras = leerDecimal(txtDuracionHoras.getText());
        boolean dispoInmediata = chkDispoInmediata.isSelected();

        if(Computador.TIPO.equals(tipo)) {
            return new Computador(nombre, marca, duracionHoras, dispoInmediata, txtCodigo.getText(), chkPresentaImagen.isSelected(), chkInventariable.isSelected());
        }
        return new Periferico(nombre, marca, duracionHoras, dispoInmediata, chkEstado.isSelected());
    }

    //Para corregir los decimales
    private double leerDecimal(String texto) {
        try {
            return Double.parseDouble(texto.trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("La duración debe ser un número");
        }
    }

    //Actualizar los campos por tipo
    private void actualizarCamposPorTipo() {
        //Variables nuevas
        boolean esComputador = Computador.TIPO.equals(cbTipo.getValue());
        boolean esPeriferico = Periferico.TIPO.equals(cbTipo.getValue());

        //Computador
        txtCodigo.setDisable(!esComputador);
        chkPresentaImagen.setDisable(!esComputador);
        chkInventariable.setDisable(!esComputador);

        //Periferico
        chkEstado.setDisable(!esPeriferico);
    }

    //Limpiar
    private void limpiarRegistro() {
        componenteEnEdicion = null;
        cbTipo.setDisable(false);
        cbTipo.setValue(null);
        txtNombre.clear();
        txtMarca.clear();
        txtDuracionHoras.clear();
        chkDispoInmediata.setSelected(false);
        txtCodigo.clear();
        chkPresentaImagen.setSelected(false);
        chkInventariable.setSelected(false);
        chkEstado.setSelected(false);
        btnSolicitar.setText("Solicitar");
        btnCancelar.setDisable(true);
        actualizarCamposPorTipo();
        tabla.getSelectionModel().clearSelection();
    }


    //Definir alertas - mensajes
    private String describir(Componente componente) {
        return componente.getNombre() + " " + componente.getTipo() + " ";
    }

    private void mostrarExito(String mensaje) {
        mostrarMensaje(mensaje);
    }

    private void mostrarError(String mensaje) {
        mostrarMensaje(mensaje);
    }

    private void mostrarInfo(String mensaje) {
        mostrarMensaje(mensaje);
    }

    private void mostrarMensaje(String mensaje) {}


}
