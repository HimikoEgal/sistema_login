package sistema_cartas;

import javax.swing.*;

public class RegistroFrame {
    private JPanel panel2;
    private JTextField textNombre;
    private JTextField textEmail;
    private JPasswordField textPassword;
    private JButton buttonRegistro;
    private JButton buttonIrLogin;

    public RegistroFrame(JFrame frame){
        buttonRegistro.addActionListener(e -> { //Agregamos funcionalidad al boton de "Registro"
            String nombre = textNombre.getText();
            String email = textEmail.getText();
            String pass = new String(textPassword.getPassword());//Guardamos en variables lo que escriban en los campos

            Registro r = new Registro(nombre, email, pass);//Creamos un registro y pasamos las variables

            if(r.verificarDatosUsuario()) {
               Usuario u = new Usuario(r.getNombre(), r.getEmail(), r.getPass()); //Si el registro fue correcto creamos usuario
                u.guardarUsuario();//Guardamos el usuario
                JOptionPane.showMessageDialog(null, "Registro exitoso.");
            }
            else{
                JOptionPane.showMessageDialog(null, "Datos no validos."); //Si el registro no es exitoso
            }
        });

        buttonIrLogin.addActionListener(e -> {//Agregamos funcionalidad al boton de ir a login
            MainFrame mainFrame = new MainFrame(frame);//Creamos un mainframe y le pasamos el frame principal.
            frame.setContentPane(mainFrame.getPanel1());//Le decimos que se abra en la misma ventana el panel de login
            frame.pack();
        });
    }

    public JPanel getPanel2() {
        return panel2; //Funcion para llamar este panel
    }
}
