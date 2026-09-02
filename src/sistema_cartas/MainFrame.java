package sistema_cartas;

import javax.swing.*;

public class MainFrame {
    private JPanel panel1;
    private JLabel HIMIKOCARDSLabel;
    private JTextField emailField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JButton buttonIrRegistro;

    public MainFrame(JFrame frame) {
        loginButton.addActionListener(e -> {
            String email = emailField.getText();
            String pass = new String(passwordField.getPassword());

            Login l = new Login(email, pass);//Guardar los datos de los campos en variables y pasarlos a un nuevo login

            if(l.validarDatos()){
                JOptionPane.showMessageDialog(null, "Login correcto.");
            }
            else{
                JOptionPane.showMessageDialog(null, "Datos no validos.");
            }//Verificacion simple (aun no lleva a ningun lado, solo muestra si el login fue exitoso o no)
        });

        buttonIrRegistro.addActionListener(e -> { //Funcionalidad del boton ir registro para movernos a la seccion de registro nuevo
            RegistroFrame registroFrame = new RegistroFrame(frame);
            frame.setContentPane(registroFrame.getPanel2());
            frame.pack();
        });
    }

    public JPanel getPanel1() {
        return panel1;
    }
}
