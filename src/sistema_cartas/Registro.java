package sistema_cartas;

import java.util.regex.Pattern;

public class Registro {

    private String email;
    private String nombre;
    private String pass;

    // Constructor de Registro
    public Registro(String nombre, String email, String pass) {
        setEmail(email);
        setNombre(nombre);
        setPass(pass);
    }

    // Validamos que el nombre no venga vacio
    public void setNombre(String nombre) {
        if(nombre != null && !nombre.isBlank()){
            this.nombre = nombre;
        }
    }

    // Validamos que el password cumpla con la regex
    public void setPass(String pass) {
        if(passwordRegex(pass)){
            this.pass = pass;
        }
    }

    // Validamos que el email cumpla con la regex
    public void setEmail(String email) {
        if(strictRegex(email)){
            this.email = email;
        }
    }

    // Inicializamos nuestra regex para validar el email
    public boolean strictRegex(String emailAddress) {
        String regexPattern = "^(?=.{1,64}@)[A-Za-z0-9_-]+(\\.[A-Za-z0-9_-]+)*@"
                + "[^-][A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*(\\.[A-Za-z]{2,})$";

        return patternMatches(emailAddress, regexPattern);
    }

    // Inicializamos la regex para validar el password
    public boolean passwordRegex(String Userpassword) {
        String regexPattern = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^A-Za-z\\d\\s]).{8,}$";

        return patternMatches(Userpassword, regexPattern);
    }

    // Validador de regex
    public static boolean patternMatches(String datoUsuario, String regexPattern) {
        return Pattern.compile(regexPattern)
                .matcher(datoUsuario)
                .matches();
    }

    // Verificar datos para crear nuevo usuario
    public boolean verificarDatosUsuario(){
        return nombre != null && pass != null && email != null;
    }

    // Getters para crear usuario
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