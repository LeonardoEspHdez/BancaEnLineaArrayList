package teoria.bancaenlinea;

import java.io.File;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

/**
 * Controlador de la ventana para editar los datos de un cliente.
 *
 * Esta clase permite cargar la información de un cliente existente, modificar
 * sus datos personales, cambiar o quitar su fotografía y validar la información
 * antes de actualizarla en el sistema.
 *
 * @author Leonardo
 */
public class EditarClienteController {

    /**
     * Campo de texto donde se muestra y edita el nombre completo del cliente.
     */
    @FXML
    private TextField txtNombre;

    /**
     * Campo de texto donde se muestra y edita el número de cuenta del cliente.
     */
    @FXML
    private TextField txtCuenta;

    /**
     * Campo de texto donde se muestra y edita el teléfono del cliente.
     */
    @FXML
    private TextField txtTelefono;

    /**
     * Campo de texto donde se muestra y edita el correo electrónico del
     * cliente.
     */
    @FXML
    private TextField txtEmail;

    /**
     * Campo de texto donde se muestra y edita el nombre de usuario del cliente.
     */
    @FXML
    private TextField txtUsuario;

    /**
     * Botón utilizado para guardar los cambios realizados al cliente.
     */
    @FXML
    private Button btnActualizar;

    /**
     * Botón utilizado para cerrar la ventana sin guardar cambios.
     */
    @FXML
    private Button btnCancelar;

    /**
     * Imagen donde se muestra la fotografía actual del cliente.
     */
    @FXML
    private ImageView imgFoto;

    /**
     * Etiqueta utilizada para mostrar mensajes de error o validación.
     */
    @FXML
    private Label lblMensaje;

    /**
     * Cliente que se está editando actualmente.
     */
    private Cuenta cliente;

    /**
     * Ruta de la fotografía actual del cliente.
     */
    private String rutaFoto;

    /**
     * Método que se ejecuta automáticamente al cargar la ventana.
     *
     * Inicializa el mensaje de error como oculto, configura las restricciones
     * de escritura para teléfono y número de cuenta, y permite que el mensaje
     * desaparezca cuando el usuario vuelve a escribir.
     */
    @FXML
    public void initialize() {

        if (lblMensaje != null) {
            lblMensaje.setVisible(false);
        }

        // Solo números en teléfono
        txtTelefono.textProperty().addListener((observable, oldValue, newValue) -> {

            if (!newValue.matches("[0-9+ ]*")) {
                txtTelefono.setText(oldValue);
            }

            ocultarMensaje();
        });

        // Solo números en número de cuenta
        txtCuenta.textProperty().addListener((observable, oldValue, newValue) -> {

            if (!newValue.matches("\\d*")) {
                txtCuenta.setText(oldValue);
            }

            ocultarMensaje();
        });

        // Ocultar error al escribir en los demás campos
        txtUsuario.textProperty().addListener((obs, oldValue, newValue) -> ocultarMensaje());
        txtNombre.textProperty().addListener((obs, oldValue, newValue) -> ocultarMensaje());
        txtEmail.textProperty().addListener((obs, oldValue, newValue) -> ocultarMensaje());
    }

    /**
     * Recibe el cliente que será editado y carga sus datos en la ventana.
     *
     * También carga la fotografía del cliente, ya sea desde una ruta interna
     * del proyecto o desde una ruta externa seleccionada anteriormente.
     *
     * @param cliente cliente que se desea editar
     */
    public void setCliente(Cuenta cliente) {

        this.cliente = cliente;

        txtUsuario.setText(cliente.getLogin());

        txtNombre.setText(cliente.getNombre());

        txtTelefono.setText(cliente.getTelefono());

        txtEmail.setText(cliente.getEmail());

        txtCuenta.setText(cliente.getNumeroCuenta());

        rutaFoto = cliente.getFoto();

        try {

            Image imagen;

            if (rutaFoto.startsWith("file:")) {

                imagen = new Image(rutaFoto);

            } else {

                imagen = new Image(
                        getClass().getResourceAsStream(rutaFoto)
                );

            }

            imgFoto.setImage(imagen);

        } catch (Exception e) {

            System.out.println("No se pudo cargar la foto");

        }

    }

    /**
     * Abre el explorador de archivos para seleccionar una nueva fotografía.
     *
     * Solo permite seleccionar archivos de imagen con extensión png, jpg o
     * jpeg. Si el usuario selecciona una imagen, se actualiza la vista previa y
     * se guarda la nueva ruta.
     *
     * @param event evento generado al presionar el botón de seleccionar foto
     */
    @FXML
    private void onSeleccionarFotoClick(ActionEvent event) {
        FileChooser fileChooser = new FileChooser();

        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter(
                        "Imágenes", "*.png", "*.jpg", "*.jpeg"
                )
        );

        File archivo = fileChooser.showOpenDialog(null);

        if (archivo != null) {
            rutaFoto = archivo.toURI().toString();
            Image imagen = new Image(rutaFoto);
            imgFoto.setImage(imagen);
        }
    }

    /**
     * Reemplaza la fotografía actual por la imagen predeterminada del sistema.
     *
     * También actualiza la ruta de la foto para que el cliente conserve la
     * imagen por defecto después de guardar los cambios.
     *
     * @param event evento generado al presionar el botón de quitar foto
     */
    @FXML
    private void onQuitarFotoClick(ActionEvent event) {

        rutaFoto = "/teoria/bancaenlinea/fotos/default.png";

        Image imagenDefault = new Image(
                getClass().getResourceAsStream("/teoria/bancaenlinea/fotos/default.png")
        );

        imgFoto.setImage(imagenDefault);

    }

    /**
     * Cierra la ventana de edición sin guardar cambios.
     *
     * @param event evento generado al presionar el botón cancelar
     */
    @FXML
    private void onCancelarClick(ActionEvent event) {
        Stage stage = (Stage) btnCancelar.getScene().getWindow();
        stage.close();
    }

    /**
     * Valida y guarda los cambios realizados al cliente.
     *
     * Primero obtiene la información escrita en los campos, después valida que
     * no existan campos vacíos, que el teléfono y número de cuenta tengan el
     * formato correcto, que el correo sea válido y que el usuario no esté
     * repetido. Si todo es correcto, actualiza los datos del cliente y cierra
     * la ventana.
     *
     * @param event evento generado al presionar el botón actualizar
     */
    @FXML
    private void onActualizarButtonClick(ActionEvent event) {

        String usuario = txtUsuario.getText().trim();
        String nombre = txtNombre.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String email = txtEmail.getText().trim();
        String cuenta = txtCuenta.getText().trim();

        // VALIDAR CAMPOS VACÍOS
        if (usuario.isEmpty()
                || nombre.isEmpty()
                || telefono.isEmpty()
                || email.isEmpty()
                || cuenta.isEmpty()) {

            mostrarMensaje("Todos los campos son obligatorios");
            return;
        }

        // VALIDAR TELÉFONO SOLO NÚMEROS
        if (!telefono.matches("[0-9+ ]+")) {
            mostrarMensaje("El teléfono solo debe contener números");
            txtTelefono.requestFocus();
            txtTelefono.selectAll();
            return;
        }

        // VALIDAR CUENTA SOLO NÚMEROS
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

        // VALIDAR USUARIO REPETIDO, PERO IGNORANDO AL MISMO CLIENTE
        for (Cuenta c : Banco.getCuentas()) {

            if (c != cliente && c.getLogin().equalsIgnoreCase(usuario)) {

                mostrarMensaje("Ese usuario ya existe");
                txtUsuario.requestFocus();
                txtUsuario.selectAll();
                return;
            }
        }

        // ACTUALIZAR DATOS
        cliente.setLogin(usuario);
        cliente.setNombre(nombre);
        cliente.setTelefono(telefono);
        cliente.setEmail(email);
        cliente.setNumeroCuenta(cuenta);
        cliente.setFoto(rutaFoto);

        Stage stage = (Stage) btnActualizar.getScene().getWindow();
        stage.close();
    }

    /**
     * Muestra un mensaje de error o validación en la ventana.
     *
     * @param mensaje texto que se mostrará en la etiqueta de mensaje
     */
    private void mostrarMensaje(String mensaje) {

        if (lblMensaje != null) {
            lblMensaje.setText(mensaje);
            lblMensaje.setVisible(true);
        }
    }

    /**
     * Oculta el mensaje de error o validación.
     *
     * Este método se utiliza cuando el usuario comienza a modificar nuevamente
     * los campos del formulario.
     */
    private void ocultarMensaje() {

        if (lblMensaje != null) {
            lblMensaje.setVisible(false);
            lblMensaje.setText("");
        }
    }
}
