package sistema_cartas;

import java.util.regex.Pattern;

public class Registro {

    private String email;
    private String nombre;
    private String pass;

    //Constructor de Registro
    public Registro(String nombre, String email, String pass) {
        setEmail(email);
        setNombre(nombre);
        setPass(pass);
    }

    //Validamos que nombre, pass e email no vengan vacios
    public void setNombre(String nombre) {
        if(nombre != null){
            this.nombre = nombre;
        }
    }

    public void setPass(String pass) {
        if(pass != null){
            this.pass = pass;
        }
    }

    public void setEmail(String email) {
        if(strictRegex(email)){//Si la validacion es true seteamos el email, si no queda vacio
            this.email = email;
        }
    }

    //Inicializamos nuestra regex (una estructura generica de email) para poder validar el email del usuario.
    public boolean strictRegex(String emailAddress) {
        String regexPattern = "^(?=.{1,64}@)[A-Za-z0-9_-]+(\\.[A-Za-z0-9_-]+)*@"
                + "[^-][A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*(\\.[A-Za-z]{2,})$";
        return patternMatches(emailAddress, regexPattern); //Pasamos nuestro email y la regex a nuestro validador
    }

    //Validador de email
    public static boolean patternMatches(String emailAddress, String regexPattern) {
        return Pattern.compile(regexPattern)//Iniciamos la regex
                .matcher(emailAddress)//Le pasamos el email
                .matches();//Compara si la estructura del email es valida con respecto a la regex y regresa boolean
    }

    //Verificar datos para crear nuevo usuario
    public boolean verificarDatosUsuario(){
        return nombre != null && pass != null && email != null;
    }

    //Getters para crear usuario
    public String getEmail() {
        return email;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPass() {
        return pass;
    }
}
