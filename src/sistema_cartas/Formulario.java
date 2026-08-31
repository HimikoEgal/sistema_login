package sistema_cartas;

import java.util.Scanner;

public class Formulario {

    Scanner sc = new Scanner(System.in);
    public String pedirNombre() {
        System.out.print("Nombre: ");
        return sc.nextLine();
    }

    public String pedirEmail() {
        System.out.print("Email: ");
        return sc.nextLine();
    }

    public String pedirPass() {
        System.out.print("Password: ");
        return sc.nextLine();
    }
}
