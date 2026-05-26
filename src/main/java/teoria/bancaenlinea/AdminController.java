package teoria.bancaenlinea;

import java.text.Normalizer;
import java.util.Optional;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextField;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;

/**
 * Controlador de la ventana de administración.
 *
 * Esta clase permite al administrador visualizar, buscar, agregar y gestionar
 * clientes registrados en el sistema bancario. También controla el cierre de
 * sesión desde la ventana principal de administración.
 *
 * @author Leonardo
 */
public class AdminController {

    /**
     * Botón utilizado para abrir la ventana de registro de un nuevo cliente.
     */
    @FXML
    private Button btnNuevoCliente;

    /**
     * Campo de texto utilizado para buscar clientes por distintos datos.
     */
    @FXML
    private TextField txtBuscar;

    /**
     * Contenedor donde se muestran las tarjetas de los clientes.
     */
    @FXML
    private FlowPane contenedorClientes;

    /**
     * Método que se ejecuta automáticamente al cargar la ventana.
     *
     * Inicializa la búsqueda dinámica, carga las cuentas de clientes y
     * configura la alerta de confirmación al intentar cerrar la ventana.
     */
    @FXML
    public void initialize() {

        txtBuscar.textProperty().addListener((observable, oldValue, newValue) -> {
            filtrarClientes(newValue);
        });

        cargarCuentas();

        Platform.runLater(() -> {

            Stage stage = (Stage) btnNuevoCliente.getScene().getWindow();

            stage.setOnCloseRequest((WindowEvent event) -> {

                boolean deseaSalir = confirmarSalida();

                if (deseaSalir) {

                    Banco.cerrarSesion();
                    Platform.exit();

                } else {

                    event.consume();

                }
            });
        });
    }

    /**
     * Abre la ventana modal para registrar un nuevo cliente.
     *
     * Después de cerrar la ventana, se recarga la lista de tarjetas respetando
     * el texto actual escrito en el campo de búsqueda.
     */
    @FXML
    private void onNuevoClienteClick() {
        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("nuevo-cliente-view.fxml")
            );

            Parent root = loader.load();

            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle("Nuevo Cliente");
            stage.setScene(new Scene(root));
            stage.showAndWait();

            // Recargar respetando lo que esté escrito en la búsqueda
            cargarCuentas(txtBuscar.getText());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Filtra los clientes mostrados en pantalla según el texto ingresado.
     *
     * @param textoBusqueda texto escrito en el campo de búsqueda
     */
    private void filtrarClientes(String textoBusqueda) {
        cargarCuentas(textoBusqueda);
    }

    /**
     * Carga todas las cuentas de clientes sin aplicar ningún filtro de
     * búsqueda.
     */
    private void cargarCuentas() {
        cargarCuentas("");
    }

    /**
     * Carga las tarjetas de clientes en el contenedor principal.
     *
     * Si se recibe un texto de búsqueda, solo se muestran los clientes que
     * coincidan con alguno de sus datos principales.
     *
     * @param textoBusqueda texto utilizado para filtrar los clientes
     */
    private void cargarCuentas(String textoBusqueda) {

        contenedorClientes.getChildren().clear();

        String busqueda = normalizar(textoBusqueda);

        try {

            for (Cuenta cliente : Banco.getCuentas()) {

                // SOLO MOSTRAR CLIENTES
                if (!cliente.getTipo().equals("CLIENTE")) {
                    continue;
                }

                // SI HAY TEXTO DE BÚSQUEDA, FILTRAR
                if (!busqueda.isEmpty() && !coincideConBusqueda(cliente, busqueda)) {
                    continue;
                }

                FXMLLoader loader = new FXMLLoader(
                        getClass().getResource("cliente-tarjeta-view.fxml")
                );

                VBox tarjeta = loader.load();

                ClienteTarjetaController controller = loader.getController();

                controller.setCliente(cliente);

                controller.setOnEliminar(() -> {
                    cargarCuentas(txtBuscar.getText());
                });

                contenedorClientes.getChildren().add(tarjeta);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Verifica si un cliente coincide con el texto de búsqueda.
     *
     * La comparación se realiza con nombre, usuario, teléfono, email y número
     * de cuenta.
     *
     * @param cliente cliente que se desea comparar
     * @param busqueda texto de búsqueda ya normalizado
     * @return true si el cliente coincide con la búsqueda, false en caso
     * contrario
     */
    private boolean coincideConBusqueda(Cuenta cliente, String busqueda) {

        return normalizar(cliente.getNombre()).contains(busqueda)
                || normalizar(cliente.getLogin()).contains(busqueda)
                || normalizar(cliente.getTelefono()).contains(busqueda)
                || normalizar(cliente.getEmail()).contains(busqueda)
                || normalizar(cliente.getNumeroCuenta()).contains(busqueda);
    }

    /**
     * Normaliza un texto para facilitar la búsqueda.
     *
     * Convierte el texto a minúsculas, elimina espacios sobrantes y quita
     * acentos para permitir búsquedas más flexibles.
     *
     * @param texto texto original
     * @return texto normalizado
     */
    private String normalizar(String texto) {

        if (texto == null) {
            return "";
        }

        String textoNormalizado = Normalizer.normalize(texto, Normalizer.Form.NFD);

        textoNormalizado = textoNormalizado.replaceAll("\\p{M}", "");

        return textoNormalizado.toLowerCase().trim();
    }

    /**
     * Muestra una alerta para confirmar si el administrador desea cerrar sesión
     * y salir de la aplicación.
     *
     * @return true si el usuario confirma la salida, false si cancela
     */
    private boolean confirmarSalida() {

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);

        alert.setTitle("Cerrar sesión");
        alert.setHeaderText("¿Deseas salir de la aplicación?");
        alert.setContentText("Se cerrará tu sesión actual.");

        Optional<ButtonType> resultado = alert.showAndWait();

        return resultado.isPresent() && resultado.get() == ButtonType.OK;
    }
}
