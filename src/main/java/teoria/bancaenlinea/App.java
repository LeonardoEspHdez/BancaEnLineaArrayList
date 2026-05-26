package teoria.bancaenlinea;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Clase principal de la aplicación de banca en línea.
 *
 * Esta clase se encarga de iniciar la aplicación JavaFX, cargar la primera
 * ventana del sistema y permitir el cambio entre las diferentes vistas FXML.
 *
 * @author Leonardo
 */
public class App extends Application {

    /**
     * Escena principal de la aplicación.
     *
     * Se utiliza para cambiar el contenido visual cuando se navega entre
     * diferentes ventanas.
     */
    private static Scene scene;

    /**
     * Ventana principal de la aplicación.
     *
     * Se conserva como atributo estático para poder modificar propiedades de la
     * ventana desde otros métodos de la clase.
     */
    private static Stage stage;

    /**
     * Método principal de inicio de JavaFX.
     *
     * Carga la vista de inicio de sesión, configura la escena principal, asigna
     * el título de la ventana y muestra la aplicación.
     *
     * @param stage ventana principal proporcionada por JavaFX
     * @throws IOException si ocurre un error al cargar el archivo FXML
     */
    @Override
    public void start(Stage stage) throws IOException {

        App.stage = stage;

        scene = new Scene(loadFXML("login-view"), 492, 555);
        stage.setScene(scene);
        stage.setTitle("Banca en línea");
        stage.show();
    }

    /**
     * Cambia la vista principal de la aplicación.
     *
     * Recibe el nombre de un archivo FXML y lo establece como nuevo contenido
     * de la escena actual.
     *
     * @param fxml nombre del archivo FXML sin la extensión
     * @throws IOException si ocurre un error al cargar el archivo FXML
     */
    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    /**
     * Maximiza la ventana principal de la aplicación.
     */
    public static void maximizar() {
        stage.setMaximized(true);
    }

    /**
     * Carga un archivo FXML y devuelve su nodo raíz.
     *
     * @param fxml nombre del archivo FXML sin la extensión
     * @return nodo raíz cargado desde el archivo FXML
     * @throws IOException si ocurre un error al cargar el archivo
     */
    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    /**
     * Método principal del programa.
     *
     * Ejecuta la aplicación JavaFX.
     *
     * @param args argumentos recibidos desde la línea de comandos
     */
    public static void main(String[] args) {
        launch();
    }

}
