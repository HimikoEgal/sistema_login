/*
* Prototipo de sistema de login
* */

package sistema_cartas;

import java.util.Scanner;
import javax.swing.*;

public class Main {
    public static void main(String[] args){
        JFrame frame = new JFrame("HIMIKO CARDS");//Creamos JFrame y que diga Himiko Cards
        MainFrame mainFrame = new MainFrame(frame); //Iniciamos el mainframe

        frame.setContentPane(mainFrame.getPanel1());//Mostramos la ventana de login
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//El programa termina cuando lo cerramos
        frame.pack();//Tamanio de la ventana
        frame.setVisible(true);
    }
}
