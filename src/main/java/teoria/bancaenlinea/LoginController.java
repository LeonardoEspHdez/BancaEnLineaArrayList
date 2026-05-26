package teoria.bancaenlinea;

import java.io.IOException;
import javafx.application.Platform;

import javafx.scene.control.Button;

import javafx.scene.control.Label;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.PasswordField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;

/**
 * Controlador de la ventana de inicio de sesión.
 *
 * Esta clase se encarga de validar los datos ingresados por el usuario,
 * autenticar la cuenta mediante la clase Banco y redirigir al usuario a la
 * ventana correspondiente según su tipo de cuenta.
 *
 * @author Leonardo
 */
public class LoginController {

    /**
     * Campo de texto donde el usuario ingresa su nombre de usuario.
     */
    @FXML
    private TextField txtUsuario;

    /**
     * Campo de contraseña donde el usuario ingresa su clave de acceso.
     */
    @FXML
    private PasswordField txtPassword;

    /**
     * Etiqueta utilizada para mostrar mensajes de error o validación.
     */
    @FXML
    private Label lblMensaje;

    /**
     * Botón utilizado para iniciar sesión.
     */
    @FXML
    private Button btnLogin;

    /**
     * Contenedor principal de la vista de inicio de sesión.
     */
    @FXML
    private Pane loginRoot;

    /**
     * Método que se ejecuta automáticamente al cargar la ventana.
     *
     * Inicializa el mensaje de error como oculto, limpia su contenido y agrega
     * eventos a los campos de usuario y contraseña para ocultar el mensaje
     * cuando el usuario vuelve a escribir.
     */
    @FXML
    public void initialize() {
        lblMensaje.setVisible(false);
        lblMensaje.setText("");

        txtUsuario.textProperty().addListener((obs, oldText, newText) -> {
            lblMensaje.setVisible(false);
            lblMensaje.setText("");
        });

        txtPassword.textProperty().addListener((obs, oldText, newText) -> {
            lblMensaje.setVisible(false);
            lblMensaje.setText("");
        });

        Platform.runLater(() -> {
            loginRoot.requestFocus();
        });
    }

    /**
     * Valida los datos ingresados y realiza el inicio de sesión.
     *
     * Primero verifica que los campos no estén vacíos. Después autentica la
     * cuenta ingresada y, si los datos son correctos, abre la vista de
     * administrador o la vista principal del cliente según el tipo de usuario.
     */
    @FXML
    private void onLoginButtonClick() {
        String usuario = txtUsuario.getText().trim();
        String password = txtPassword.getText().trim();

        if (usuario.isEmpty()) {
            lblMensaje.setVisible(true);
            lblMensaje.setText("Ingresa el usuario");
            return;
        }

        if (password.isEmpty()) {
            lblMensaje.setVisible(true);
            lblMensaje.setText("Ingresa la contraseña");
            return;
        }

        Cuenta cuenta = Banco.autenticar(usuario, password);

        if (cuenta != null) {

            try {

                if (cuenta.getTipo().equals("ADMIN")) {

                    App.setRoot("admin-view");

                } else {

                    App.setRoot("principal-view");
                }

                App.maximizar();

            } catch (IOException e) {

                e.printStackTrace();
            }
        } else {

            lblMensaje.setVisible(true);
            lblMensaje.setText("Usuario o contraseña incorrectos");
        }
    }
}
