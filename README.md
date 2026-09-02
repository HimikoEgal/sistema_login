# HIMIKO CARDS

Sistema de registro e inicio de sesión para una aplicación de compra y venta de cartas.

## Versión 0.2

En esta versión se agregó una **interfaz gráfica** utilizando Java Swing para el registro e inicio de sesión de usuarios.

La lógica principal del sistema se mantiene, pero ahora la interacción con el usuario se realiza mediante ventanas y campos de texto en lugar de la consola.

## Descripción

HIMIKO CARDS es un proyecto escolar desarrollado en Java que permite registrar usuarios e iniciar sesión mediante un sistema sencillo.

El proyecto utiliza programación orientada a objetos y archivos `.txt` para almacenar la información de los usuarios.

A partir de la versión 0.2, el registro y el inicio de sesión cuentan con una interfaz gráfica desarrollada con Java Swing.

## Funciones actuales

* Registro de nuevos usuarios mediante interfaz gráfica.
* Inicio de sesión mediante interfaz gráfica.
* Validación del correo electrónico mediante expresiones regulares.
* Generación de un ID único para cada usuario mediante `UUID`.
* Almacenamiento de las cuentas registradas.
* Inicio de sesión mediante correo electrónico y contraseña.
* Cambio entre la ventana de inicio de sesión y registro sin abrir una nueva ventana.

## Interfaz gráfica

La versión 0.2 incorpora una interfaz gráfica para las funciones de registro e inicio de sesión.

La aplicación utiliza una sola ventana principal y cambia el contenido mostrado dependiendo de la acción seleccionada por el usuario.

Actualmente se cuenta con:

* Pantalla de inicio de sesión.
* Pantalla de registro.
* Botón para cambiar entre inicio de sesión y registro.
* Validación de los datos introducidos.
* Mensajes para indicar si el registro o inicio de sesión fueron exitosos.

## Estructura principal

El proyecto se divide en diferentes clases, cada una con una responsabilidad específica:

* **`Main`**: Punto de inicio del programa y creación de la ventana principal.
* **`MainFrame`**: Controla la interfaz gráfica del inicio de sesión.
* **`RegistroFrame`**: Controla la interfaz gráfica del registro de usuarios.
* **`Registro`**: Valida y procesa los datos necesarios para registrar una cuenta.
* **`Usuario`**: Representa a un usuario y contiene su información.
* **`Login`**: Comprueba las credenciales introducidas durante el inicio de sesión.
* **`Menu`**: Contiene el menú principal de la versión anterior del sistema. Actualmente no forma parte del flujo de la interfaz gráfica, pero se mantiene dentro del proyecto.
* **`Formulario`**: Utilizado anteriormente para solicitar datos mediante consola. Actualmente no forma parte del flujo principal de la aplicación.

## Almacenamiento de datos

La información de las cuentas se almacena en el archivo:

```text
usuarios.txt