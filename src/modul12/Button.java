/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modul12;

/**
 *
 * @author fahri
 */
import java.awt.Container;
import javax.swing.JButton;

public class Button extends javax.swing.JFrame {
    public Button () {
        super("Frame dan Button");
        setSize(100, 50);
        
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
        setLocationRelativeTo(null);
    }
    
    public static void main(String[] args) {
        Button b = new Button();
        Container kontainer = b.getContentPane();
        
        JButton btnOK = new JButton("OKE");
        kontainer.add(btnOK);
    }
}
