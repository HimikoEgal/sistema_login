/*
* Este es un menu para terminal con la misma logica que los formularios en entorno grafico, no se usa pero por si acaso
* no lo borrare de momento...
* */

package sistema_cartas;

import java.util.Scanner;

public class Menu {

public void menuPrincipal(){
    String email;
    String pass;
    String nombre;

    Scanner sc = new Scanner(System.in);
    System.out.println("\t   HIMIKO CARDS\n(Compra y Venta de Cartas)");
    System.out.println("==========================)");
    System.out.println("Selecciona una opcion: ");
    System.out.println("1.-Iniciar sesion.");
    System.out.println("2.-Registrar nueva cuenta.");

    Formulario f = new Formulario();
    Usuario u = null;
    int opt = sc.nextInt();

    //Pedimos que el usuario seleccione iniciar sesion o registrarse
        switch (opt){
            case 1:
                System.out.println("INICIAR SESION:");
                email = f.pedirEmail();//Llamamos a formulario para que nos pida los datos necesarios segun la opcion
                pass = f.pedirPass();

                Login l = new Login(email, pass);

                if(l.validarDatos()){//Si los datos que pasamos son iguales a los del registro del usuario nos logeamos
                    System.out.println("Login correcto.");
                }
                else{
                    System.out.println("Datos no validos.");
                }
            break;
            case 2:
                System.out.println("REGISTRAR USUARIO:");
                nombre = f.pedirNombre();
                email = f.pedirEmail();
                pass = f.pedirPass();

                Registro r = new Registro(nombre, email, pass);

                if(r.verificarDatosUsuario()) {
                    u = new Usuario(r.getNombre(), r.getEmail(), r.getPass()); //Si el registro fue correcto creamos usuario
                    u.guardarUsuario();
                    System.out.println("Registro exitoso.");
                    System.out.println(u);
                }
                else{
                        System.out.println("Registro no completado.");
                    }
            break;
        }
    }
}