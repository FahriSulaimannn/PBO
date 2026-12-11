/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modul12;

/**
 *
 * @author fahri
 */
import javax.swing.*;
import java.net.URL;
import modul12.Container;

public class Label extends javax.swing.JFrame {
    public Label () {
        super("Belajar mengenal GUI");
        setSize(300,100);
        
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
        setLocationRelativeTo(null);
    }
    
    public static void main(String[] args) {
        Frame u = new Frame();
        u.setSize(500, 500);
        URL img = Container.class.getResource("LogoUMS.png");
        ImageIcon ikon = new ImageIcon(img);
        JLabel label = new JLabel("Label", ikon, SwingConstants.CENTER);
        JPanel panel = new JPanel();
        panel.add(label);
        u.add(panel);
    }
}
