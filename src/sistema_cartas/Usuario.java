package sistema_cartas;

import java.util.UUID;
import java.io.FileWriter;
import java.io.IOException;

public class Usuario {
    private String nombre;
    private String email;
    private String pass;
    private UUID uniqueId;

    //Solo constructor ya que la logica de Registro nos asegura que todo lo que llegue a esta clase son datos validos

    public Usuario(String nombre, String email, String pass) {
        this.nombre = nombre;
        this.email = email;
        this.pass = pass;
        uniqueId = UUID.randomUUID(); //Creamos un ID unico al usuario (no se recibe porque se crea solo)
    }

    public String getEmail() {
        return email;
    }

    public String getPass() {
        return pass;
    }

    //Metodo que guarda los usuraios en un .txt
    public void guardarUsuario() {
        try {
            FileWriter archivo = new FileWriter("usuarios.txt", true);//Comprobamos si el archivo .txt existe o si creamos un archivo nuevo

            archivo.write(nombre + "|" + email + "|" + pass + "|" + uniqueId + "\n");//Guardamos en el .txt los datos del nuevo usuario

            archivo.close();
        } catch (IOException e) {
            System.out.println("Error al guardar el usuario.");
        }
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "nombre='" + nombre + '\'' +
                ", email='" + email + '\'' +
                ", pass='" + pass + '\'' +
                ", uniqueId=" + uniqueId +
                '}';
    }
}
