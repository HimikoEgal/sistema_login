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

## Instalación

Para obtener una copia del proyecto, es necesario clonar el repositorio desde la terminal:

```bash
git clone https://github.com/HimikoEgal/sistema_login.git
cd sistema_login
```

Después de clonar el repositorio, el proyecto puede abrirse desde IntelliJ IDEA y ejecutarse desde la clase `Main`.

### Requisitos

* Java JDK instalado.
* Git instalado.
* IntelliJ IDEA (recomendado).

## Almacenamiento de datos

La información de las cuentas se almacena en el archivo:

```text
usuarios.txt
```

Este archivo permite conservar los usuarios registrados aunque el programa se cierre.

Los datos de cada usuario se almacenan en una línea y se separan mediante el carácter `|`.

Ejemplo:

```text
Paquito|Paquito@gmail.com|contrasenia123|2cc1f937-0366-4cf0-bd78-97ad69bc59d2
```

El orden de los datos es:

```text
Nombre | Email | Password | ID
```

Durante el inicio de sesión, la clase `Login` lee este archivo y busca una cuenta cuyo correo y contraseña coincidan con los datos introducidos.

## Estado del proyecto

**Versión actual: 0.2**

La versión 0.2 incorpora la interfaz gráfica para el registro e inicio de sesión, manteniendo la lógica principal de la versión anterior.

El sistema actualmente permite registrar usuarios, validar correos electrónicos, generar IDs únicos, almacenar cuentas e iniciar sesión (por ahora solo se muestra un mensaje).

El menú y el formulario de consola de la version anterior se mantienen en el proyecto, pero actualmente no son utilizados.

## Próximamente

### Mejoras en la seguridad

La validación de contraseñas será mejorada para establecer requisitos mínimos de seguridad.

Se planea implementar:

* Mínimo de 8 caracteres.
* Al menos una letra mayúscula.
* Al menos un símbolo especial.
* Mensajes que indiquen al usuario qué requisito de seguridad no está cumpliendo.

### Mejoras en la interfaz

Se realizarán mejoras en las ventanas actuales para hacer que la aplicación sea más clara, cómoda e intuitiva.

La idea es que el sistema sea lo más sencillo posible de utilizar, incluso para alguien que nunca haya utilizado la aplicación.

### Desarrollo del sistema de cartas

Después de terminar las mejoras principales del sistema de usuarios, comenzará el desarrollo de la funcionalidad principal de HIMIKO CARDS.
