# Banca en Línea — JavaFX con Scene Builder

## Proyecto: POO II — Interfaces Gráficas con JavaFX

### Universidad Autónoma de Zacatecas, Campus Jalpa

\---

## Estructura del proyecto

```
BancaEnLinea/
└── src/
    ├── main/
    │   ├── java/
    │   │   └── teoria/bancaenlinea/
    │   │       ├── App.java                        ← Punto de entrada
    │   │       ├── Banco.java                      ← Datos y autenticación
    │   │       ├── Cuenta.java                     ← Modelo de datos
    │   │       ├── LoginController.java
    │   │       ├── PrincipalController.java
    │   │       ├── AdminController.java
    │   │       ├── CuentaController.java
    │   │       ├── NuevoClienteController.java
    │   │       ├── EditarClienteController.java
    │   │       └── ClienteTarjetaController.java
    │   └── resources/
    │       └── teoria/bancaenlinea/
    │           ├── login-view.fxml
    │           ├── principal-view.fxml
    │           ├── admin-view.fxml
    │           ├── cuenta-view.fxml
    │           ├── nuevo-cliente-view.fxml
    │           ├── editar-cliente-view.fxml
    │           ├── cliente-tarjeta-view.fxml
    │           ├── styles.css
    │           └── fotos/
    │               ├── juan.png
    │               ├── maria.png
    │               ├── carlos.png
    │               └── default.png   ← Imagen por defecto
    └── test/
        └── java/
```

\---

## Cómo importar en Apache NetBeans

1. Abre NetBeans → **File → Open Project**
2. Selecciona la carpeta `BancaEnLinea`
3. NetBeans detecta automáticamente el proyecto Maven
4. Clic derecho en el proyecto → **Run**

> Requiere NetBeans 17+ con soporte para JavaFX y Java 17+.

\---

## Usuarios de prueba

|Usuario|Contraseña|Rol|Saldo inicial|
|-|-|-|-|
|admin|admin123|Admin|—|
|juan|1234|Cliente|$5,000.00|
|maria|1234|Cliente|$8,200.00|
|carlos|1234|Cliente|$12,000.00|

\---

## Fotos de los clientes

* Las fotos se guardan en `src/main/resources/teoria/bancaenlinea/fotos/`
* Formatos soportados: `.png`, `.jpg`, `.jpeg`
* Si no se asigna foto, se usa `default.png` automáticamente
* Al crear o editar un cliente se puede seleccionar una imagen desde el disco

\---

## Funcionalidades implementadas

### ✅ Login

* Validación de campos vacíos
* Mensaje de error en pantalla
* Redirige a vista de Admin o Cliente según el tipo de cuenta

### ✅ Vista Cliente (Principal)

* Muestra saldo disponible
* **Depositar**: valida cantidad, límite máximo $1,000,000
* **Retirar**: valida saldo suficiente
* **Mi Cuenta**: ventana modal con datos y foto del cliente
* **Salir**: confirmación antes de cerrar sesión
* Confirmación también al cerrar la ventana con la X

### ✅ Vista Admin

* Lista de clientes en tarjetas
* Búsqueda en tiempo real por nombre, usuario, teléfono, email o número de cuenta (ignora acentos)
* **Nuevo Cliente**: formulario con validación completa
* **Editar Cliente**: modifica datos y foto
* **Eliminar Cliente**: confirmación antes de borrar
* Confirmación al cerrar la ventana con la X

\---

## Notas de programación

* Los datos se manejan en memoria con `ArrayList<Cuenta>` (sin base de datos)
* Arquitectura MVC: modelo (`Cuenta`, `Banco`), vistas (`.fxml`) y controladores separados
* Las contraseñas se almacenan en texto plano (simplificación para proyecto académico)
* El CSS externo `styles.css` centraliza todos los estilos visuales
* Las imágenes externas (rutas `file:`) y del classpath se manejan correctamente en todos los controladores

