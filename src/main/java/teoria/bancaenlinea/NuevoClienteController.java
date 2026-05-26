package teoria.bancaenlinea;

import java.io.File;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

/**
 * Controlador de la ventana para registrar un nuevo cliente.
 *
 * Esta clase permite capturar los datos de un cliente, validar la información
 * ingresada, seleccionar una fotografía y agregar la nueva cuenta a la lista
 * general del sistema bancario.
 *
 * @author Leonardo
 */
public class NuevoClienteController {

    /**
     * Campo de texto donde se escribe el nombre completo del cliente.
     */
    @FXML
    private TextField txtNombre;

    /**
     * Campo de texto donde se escribe el número de cuenta del cliente.
     */
    @FXML
    private TextField txtCuenta;

    /**
     * Campo de texto donde se escribe el teléfono del cliente.
     */
    @FXML
    private TextField txtTelefono;

    /**
     * Campo de texto donde se escribe el correo electrónico del cliente.
     */
    @FXML
    private TextField txtEmail;

    /**
     * Campo de texto donde se escribe el nombre de usuario del cliente.
     */
    @FXML
    private TextField txtUsuario;

    /**
     * Campo donde se escribe la contraseña del cliente.
     */
    @FXML
    private PasswordField txtPassword;

    /**
     * Campo donde se repite la contraseña para confirmar que coincida.
     */
    @FXML
    private PasswordField txtRepetirPassword;

    /**
     * Etiqueta utilizada para mostrar mensajes de error o validación.
     */
    @FXML
    private Label lblMensaje;

    /**
     * Botón utilizado para cancelar el registro del cliente.
     */
    @FXML
    private Button btnCancelar;

    /**
     * Botón utilizado para guardar el nuevo cliente.
     */
    @FXML
    private Button btnGuardar;

    /**
     * Imagen donde se muestra la fotografía seleccionada o la imagen
     * predeterminada del cliente.
     */
    @FXML
    private ImageView imgFoto;

    /**
     * Ruta de la fotografía del cliente.
     *
     * Al iniciar, se asigna la imagen predeterminada del sistema.
     */
    private String rutaFoto = "/teoria/bancaenlinea/fotos/default.png";

    /**
     * Método que se ejecuta automáticamente al cargar la ventana.
     *
     * Inicializa la imagen predeterminada, oculta el mensaje de error, limita
     * los caracteres permitidos en teléfono y número de cuenta, y configura los
     * campos para ocultar el mensaje cuando el usuario vuelve a escribir.
     */
    @FXML
    public void initialize() {

        lblMensaje.setVisible(false);

        Image imagenDefault = new Image(
                getClass().getResourceAsStream("/teoria/bancaenlinea/fotos/default.png"));

        imgFoto.setImage(imagenDefault);

        txtTelefono.textProperty().addListener((observable, oldValue, newValue) -> {

            if (!newValue.matches("[0-9+ ]*")) {

                txtTelefono.setText(oldValue);

            }

        });

        txtCuenta.textProperty().addListener((observable, oldValue, newValue) -> {

            if (!newValue.matches("\\d*")) {

                txtCuenta.setText(oldValue);

            }

        });

        // OCULTAR MENSAJE AL ESCRIBIR
        ocultarMensajeAlEscribir(txtUsuario);

        ocultarMensajeAlEscribir(txtNombre);

        ocultarMensajeAlEscribir(txtTelefono);

        ocultarMensajeAlEscribir(txtEmail);

        ocultarMensajeAlEscribir(txtCuenta);

        ocultarMensajePassword(txtPassword);

        ocultarMensajePassword(txtRepetirPassword);

    }

    /**
     * Cierra la ventana de registro sin guardar ningún dato.
     */
    @FXML
    private void onCancelarClick() {

        Stage stage = (Stage) btnCancelar.getScene().getWindow();
        stage.close();

    }

    /**
     * Valida la información ingresada y registra un nuevo cliente.
     *
     * Primero obtiene los datos de los campos, después verifica que no existan
     * campos vacíos, valida teléfono, número de cuenta, correo electrónico,
     * contraseña y usuario repetido. Si todo es correcto, crea la cuenta y la
     * agrega a la lista general del banco.
     */
    @FXML
    private void onGuardarClick() {

        String usuario = txtUsuario.getText().trim();
        String nombre = txtNombre.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String email = txtEmail.getText().trim();
        String cuenta = txtCuenta.getText().trim();
        String password = txtPassword.getText();
        String repetirPassword = txtRepetirPassword.getText();

        // VALIDAR CAMPOS VACÍOS
        if (usuario.isEmpty()
                || nombre.isEmpty()
                || telefono.isEmpty()
                || email.isEmpty()
                || cuenta.isEmpty()
                || password.isEmpty()
                || repetirPassword.isEmpty()) {

            mostrarMensaje("Todos los campos son obligatorios");
            return;
        }

        // VALIDAR TELÉFONO
        if (!telefono.matches("[0-9+ ]+")) {
            mostrarMensaje("El teléfono solo debe contener números, espacios o +");
            txtTelefono.requestFocus();
            txtTelefono.selectAll();
            return;
        }

// VALIDAR NÚMERO DE CUENTA
        if (!cuenta.matches("\\d+")) {
            mostrarMensaje("El número de cuenta solo debe contener números");
            txtCuenta.requestFocus();
            txtCuenta.selectAll();
            return;
        }

        // VALIDAR EMAIL
        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            mostrarMensaje("Email inválido");
            txtEmail.requestFocus();
            txtEmail.selectAll();
            return;
        }

        // VALIDAR PASSWORDS
        if (!password.equals(repetirPassword)) {

            mostrarMensaje("Las contraseñas no coinciden");
            txtPassword.requestFocus();
            txtPassword.selectAll();
            return;
        }

        // VALIDAR USUARIO REPETIDO
        for (Cuenta c : Banco.getCuentas()) {

            if (c.getLogin().equalsIgnoreCase(usuario)) {

                mostrarMensaje("Ese usuario ya existe");
                txtUsuario.requestFocus();
                txtUsuario.selectAll();
                return;
            }
        }

        // CREAR CLIENTE
        Cuenta nuevoCliente = new Cuenta(
                nombre,
                cuenta,
                telefono,
                email,
                usuario,
                password,
                0.0,
                rutaFoto,
                "CLIENTE"
        );

        // AGREGAR AL ARRAYLIST
        Banco.getCuentas().add(nuevoCliente);

        // CERRAR MODAL
        Stage stage = (Stage) btnGuardar.getScene().getWindow();
        stage.close();
    }

    /**
     * Muestra un mensaje de error o validación en la ventana.
     *
     * @param mensaje mensaje que se mostrará al usuario
     */
    private void mostrarMensaje(String mensaje) {

        lblMensaje.setText(mensaje);
        lblMensaje.setVisible(true);

    }

    /**
     * Oculta el mensaje de error cuando el usuario escribe en un campo de
     * texto.
     *
     * @param campo campo de texto al que se le agregará el evento
     */
    private void ocultarMensajeAlEscribir(TextField campo) {

        campo.textProperty().addListener((observable, oldValue, newValue) -> {

            lblMensaje.setVisible(false);

        });

    }

    /**
     * Oculta el mensaje de error cuando el usuario escribe en un campo de
     * contraseña.
     *
     * @param campo campo de contraseña al que se le agregará el evento
     */
    private void ocultarMensajePassword(PasswordField campo) {

        campo.textProperty().addListener((observable, oldValue, newValue) -> {

            lblMensaje.setVisible(false);

        });

    }

    /**
     * Abre el explorador de archivos para seleccionar la fotografía del
     * cliente.
     *
     * Solo permite seleccionar imágenes en formato png, jpg o jpeg. Si se
     * selecciona una imagen, se muestra en la ventana y se guarda su ruta.
     */
    @FXML
    private void onSeleccionarFotoClick() {

        FileChooser fileChooser = new FileChooser();

        fileChooser.setTitle("Seleccionar Foto");

        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter(
                        "Imágenes",
                        "*.png",
                        "*.jpg",
                        "*.jpeg"
                )
        );

        File archivo = fileChooser.showOpenDialog(null);

        if (archivo != null) {

            Image imagen = new Image(archivo.toURI().toString());

            imgFoto.setImage(imagen);

            rutaFoto = archivo.toURI().toString();

        }
    }
}
