package teoria.bancaenlinea;

/**
 * Representa una cuenta dentro del sistema de banca en línea.
 *
 * Esta clase almacena la información principal de un usuario, como sus datos
 * personales, credenciales de acceso, saldo, fotografía y tipo de cuenta.
 * También contiene operaciones básicas como validar el inicio de sesión,
 * depositar dinero y retirar dinero.
 *
 * @author Leonardo
 */
public class Cuenta {

    /**
     * Nombre completo del titular de la cuenta.
     */
    private String nombre;

    /**
     * Número de cuenta bancaria del usuario.
     */
    private String numeroCuenta;

    /**
     * Número telefónico del usuario.
     */
    private String telefono;

    /**
     * Correo electrónico del usuario.
     */
    private String email;

    /**
     * Nombre de usuario utilizado para iniciar sesión.
     */
    private String login;

    /**
     * Contraseña utilizada para acceder a la cuenta.
     */
    private String password;

    /**
     * Saldo disponible en la cuenta.
     */
    private double saldo;

    /**
     * Ruta de la fotografía asociada al usuario.
     */
    private String foto;

    /**
     * Tipo de usuario dentro del sistema.
     *
     * Puede ser ADMIN o CLIENTE.
     */
    private String tipo;

    /**
     * Constructor de la clase Cuenta.
     *
     * Permite crear una cuenta con todos los datos necesarios para ser
     * administrada dentro del sistema.
     *
     * @param nombre nombre completo del titular
     * @param numeroCuenta número de cuenta bancaria
     * @param telefono número telefónico del titular
     * @param email correo electrónico del titular
     * @param login nombre de usuario
     * @param password contraseña de acceso
     * @param saldo saldo inicial de la cuenta
     * @param foto ruta de la fotografía del usuario
     * @param tipo tipo de cuenta o usuario
     */
    public Cuenta(String nombre, String numeroCuenta, String telefono, String email, String login, String password, double saldo, String foto, String tipo) {
        this.nombre = nombre;
        this.numeroCuenta = numeroCuenta;
        this.telefono = telefono;
        this.email = email;
        this.login = login;
        this.password = password;
        this.saldo = saldo;
        this.foto = foto;
        this.tipo = tipo;
    }

    /**
     * Valida si el usuario y la contraseña ingresados coinciden con los datos
     * registrados en la cuenta.
     *
     * @param usuario nombre de usuario ingresado
     * @param clave contraseña ingresada
     * @return true si los datos coinciden, false en caso contrario
     */
    public boolean validarCuenta(String usuario, String clave) {
        return login.equals(usuario) && password.equals(clave);
    }

    /**
     * Realiza un depósito en la cuenta.
     *
     * La operación solo se realiza si la cantidad ingresada es mayor que cero.
     *
     * @param cantidad cantidad de dinero a depositar
     * @return true si el depósito fue realizado correctamente, false si la
     * cantidad no es válida
     */
    public boolean depositar(double cantidad) {
        if (cantidad <= 0) {
            return false;
        }
        setSaldo(saldo + cantidad);
        return true;
    }

    /**
     * Realiza un retiro de la cuenta.
     *
     * La operación solo se realiza si la cantidad es mayor que cero y no supera
     * el saldo disponible.
     *
     * @param cantidad cantidad de dinero a retirar
     * @return true si el retiro fue realizado correctamente, false si no hay
     * saldo suficiente o la cantidad no es válida
     */
    public boolean retirar(double cantidad) {
        if (cantidad <= 0 || cantidad > saldo) {
            return false;
        }
        setSaldo(saldo - cantidad);
        return true;
    }

    /**
     * Obtiene el nombre completo del titular.
     *
     * @return nombre del titular
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Obtiene el número de cuenta.
     *
     * @return número de cuenta bancaria
     */
    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    /**
     * Obtiene el número telefónico del usuario.
     *
     * @return teléfono del usuario
     */
    public String getTelefono() {
        return telefono;
    }

    /**
     * Obtiene el correo electrónico del usuario.
     *
     * @return correo electrónico del usuario
     */
    public String getEmail() {
        return email;
    }

    /**
     * Obtiene el nombre de usuario.
     *
     * @return login del usuario
     */
    public String getLogin() {
        return login;
    }

    /**
     * Obtiene la contraseña de la cuenta.
     *
     * @return contraseña del usuario
     */
    public String getPassword() {
        return password;
    }

    /**
     * Obtiene el saldo actual de la cuenta.
     *
     * @return saldo disponible
     */
    public double getSaldo() {
        return saldo;
    }

    /**
     * Obtiene la ruta de la fotografía del usuario.
     *
     * @return ruta de la foto
     */
    public String getFoto() {
        return foto;
    }

    /**
     * Obtiene el tipo de usuario registrado.
     *
     * @return tipo de usuario
     */
    public String getTipo() {
        return tipo;
    }

    /**
     * Modifica el tipo de usuario.
     *
     * @param tipo nuevo tipo de usuario
     */
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    /**
     * Modifica el nombre completo del titular.
     *
     * @param nombre nuevo nombre del titular
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Modifica el número de cuenta bancaria.
     *
     * @param numeroCuenta nuevo número de cuenta
     */
    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    /**
     * Modifica el número telefónico del usuario.
     *
     * @param telefono nuevo número telefónico
     */
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    /**
     * Modifica el correo electrónico del usuario.
     *
     * @param email nuevo correo electrónico
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Modifica el nombre de usuario para iniciar sesión.
     *
     * @param login nuevo nombre de usuario
     */
    public void setLogin(String login) {
        this.login = login;
    }

    /**
     * Modifica la contraseña de acceso.
     *
     * @param password nueva contraseña
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Modifica el saldo de la cuenta.
     *
     * @param saldo nuevo saldo disponible
     */
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    /**
     * Modifica la ruta de la fotografía del usuario.
     *
     * @param foto nueva ruta de la foto
     */
    public void setFoto(String foto) {
        this.foto = foto;
    }
}
