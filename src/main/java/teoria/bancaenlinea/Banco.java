package teoria.bancaenlinea;

import java.util.ArrayList;

/**
 * Clase encargada de almacenar y administrar las cuentas del sistema.
 *
 * Esta clase funciona como una fuente central de información para las cuentas
 * registradas, permitiendo autenticar usuarios, obtener la cuenta activa,
 * cerrar sesión y acceder a la lista general de cuentas.
 *
 * @author Leonardo
 */
public class Banco {

    /**
     * Lista donde se almacenan todas las cuentas registradas en el sistema.
     *
     * Incluye tanto cuentas de clientes como la cuenta del administrador.
     */
    private static ArrayList<Cuenta> cuentas = new ArrayList<>();

    /**
     * Cuenta que se encuentra actualmente con sesión iniciada.
     */
    private static Cuenta cuentaActual;

    /**
     * Bloque de inicialización de cuentas.
     *
     * Aquí se agregan las cuentas iniciales del sistema, incluyendo una cuenta
     * de administrador y varias cuentas de clientes.
     */
    static {

        // ADMIN
        cuentas.add(new Cuenta(
                "Administrador",
                "000000",
                "4490000000",
                "admin@banco.com",
                "admin",
                "admin123",
                0,
                "/teoria/bancaenlinea/fotos/default.png",
                "ADMIN"
        ));

        // CLIENTES
        cuentas.add(new Cuenta(
                "Juan Pérez",
                "123456789",
                "4491112233",
                "juan@correo.com",
                "juan",
                "1234",
                5000,
                "/teoria/bancaenlinea/fotos/juan.png",
                "CLIENTE"
        ));

        cuentas.add(new Cuenta(
                "María López",
                "987654321",
                "4492223344",
                "maria@correo.com",
                "maria",
                "1234",
                8200,
                "/teoria/bancaenlinea/fotos/maria.png",
                "CLIENTE"
        ));

        cuentas.add(new Cuenta(
                "Carlos García",
                "456789123",
                "4493334455",
                "carlos@correo.com",
                "carlos",
                "1234",
                12000,
                "/teoria/bancaenlinea/fotos/carlos.png",
                "CLIENTE"
        ));
    }

    /**
     * Verifica si existe una cuenta con el usuario y contraseña ingresados.
     *
     * Si los datos son correctos, guarda la cuenta encontrada como cuenta
     * activa de la sesión.
     *
     * @param usuario nombre de usuario ingresado
     * @param password contraseña ingresada
     * @return la cuenta autenticada si los datos son correctos; null si no se
     * encuentra coincidencia
     */
    public static Cuenta autenticar(String usuario, String password) {

        for (Cuenta cuenta : cuentas) {

            if (cuenta.validarCuenta(usuario, password)) {

                cuentaActual = cuenta;

                return cuenta;
            }
        }

        return null;
    }

    /**
     * Obtiene la cuenta que inició sesión actualmente.
     *
     * @return cuenta activa del sistema
     */
    public static Cuenta getCuentaActual() {
        return cuentaActual;
    }

    /**
     * Cierra la sesión actual.
     *
     * Limpia la cuenta activa para indicar que ya no hay un usuario con sesión
     * iniciada.
     */
    public static void cerrarSesion() {
        cuentaActual = null;
    }

    /**
     * Obtiene la lista completa de cuentas registradas.
     *
     * @return ArrayList con todas las cuentas del sistema
     */
    public static ArrayList<Cuenta> getCuentas() {
        return cuentas;
    }
}
