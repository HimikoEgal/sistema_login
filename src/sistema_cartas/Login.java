package sistema_cartas;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Login {
    private String email;
    private String pass;

    public Login(String email, String pass) {
        this.email = email;
        this.pass = pass;
    }

    //Usamos el .txt para verificar que el usuario existe.
    public boolean validarDatos(){
        try { BufferedReader archivo = new BufferedReader(new FileReader("usuarios.txt"));
            String linea;
            while ((linea = archivo.readLine()) != null) {
                String[] datos = linea.split("\\|");
                String emailUsuario = datos[1];
                String passUsuario = datos[2];
                if (email.equals(emailUsuario) && pass.equals(passUsuario)){
                    archivo.close(); return true;
                }
            } archivo.close();
        }catch(IOException e){
            System.out.println("Error al leer el archivo.");
        } return false;
    }
}
