package cl.duoc.evaluaciontransversalmaira.controller;

import cl.duoc.evaluaciontransversalmaira.dao.OracleUsuarioDAO;
import cl.duoc.evaluaciontransversalmaira.dao.PersistenciaException;
import cl.duoc.evaluaciontransversalmaira.dao.UsuarioDAO;
import cl.duoc.evaluaciontransversalmaira.model.Usuario;
import cl.duoc.evaluaciontransversalmaira.model.ValidacionException;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;


public class UserController {

    //importar DAO user
    private final UsuarioDAO usuarioDAO = new OracleUsuarioDAO();

    @FXML private Label lblTitulo;
    @FXML private TextField txtRun;
    @FXML private TextField txtNombre;
    @FXML private TextField txtApellido;
    @FXML private TextField txtCorreo;
    @FXML private Label lblErrores;

    private Usuario usuarioCreado;

    public Usuario getUsuarioCreado() {
        return usuarioCreado;
    }

    //Acciones
    @FXML
    private void onGuardar() {
        lblErrores.setText("");

        try {
            Usuario nuevo = new Usuario(
                    txtRun.getText(),
                    txtNombre.getText(),
                    txtApellido.getText(),
                    txtCorreo.getText()
            );

            usuarioDAO.insertar(nuevo);
            this.usuarioCreado = nuevo;
            cerrarVentana();

        } catch (ValidacionException | IllegalArgumentException e) {
            lblErrores.setText(e.getMessage());

        } catch (PersistenciaException e) {
            lblErrores.setText("Error en la Base de Datos: " + e.getMessage());
        }
    }

    @FXML
    private void onCancelar() {
        this.usuarioCreado = null;
        cerrarVentana();
    }

    private void cerrarVentana() {
        Stage stage = (Stage) txtRun.getScene().getWindow();
        stage.close();
    }
}
