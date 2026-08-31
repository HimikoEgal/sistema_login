# HIMIKO CARDS

Sistema de registro e inicio de sesión para una aplicación de compra y venta de cartas.

## Descripción

HIMIKO CARDS es un proyecto escolar (muy simple) desarrollado en Java que permite registrar usuarios e iniciar sesión mediante un sistema sencillo de consola.

El proyecto utiliza programación orientada a objetos y archivos `.txt` para almacenar la información de los usuarios.

## Funciones actuales

* Registro de nuevos usuarios.
* Validación del correo electrónico mediante expresiones regulares.
* Generación de un ID único para cada usuario mediante `UUID`.
* Almacenamiento de las cuentas registradas.
* Inicio de sesión mediante correo electrónico y contraseña.
* Menú principal para acceder a las diferentes funciones.

## Estructura principal

El proyecto se divide en diferentes clases, cada una con una responsabilidad específica:

* **`Main`**: Punto de inicio del programa.
* **`Menu`**: Muestra el menú principal y controla las opciones seleccionadas.
* **`Formulario`**: Solicita los datos al usuario mediante consola.
* **`Registro`**: Valida y procesa los datos necesarios para registrar una cuenta.
* **`Usuario`**: Representa a un usuario y contiene su información.
* **`Login`**: Comprueba las credenciales introducidas durante el inicio de sesión.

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

Proyecto en desarrollo para una asignatura escolar.

Actualmente se encuentran implementados el registro de usuarios, validación de correo electrónico, almacenamiento de cuentas e inicio de sesión. (Sin funcionalidad interesante por ahora)

Las funciones relacionadas con la gestión de cartas para venta y búsqueda serán implementadas posteriormente.
