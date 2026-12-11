/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modul12;

/**
 *
 * @author fahri
 */
import java.net.URL;
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.ImageIcon;

public class Container extends javax.swing.JFrame {
    public Container() {
        super("Frame dan Button");
        setSize(500, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }
    
    public static void main(String[] args) {
        Container c = new Container();
        JPanel panel = new JPanel();
        URL img = Container.class.getResource("LogoUMS.png");
        JButton btnOK = new JButton("OK");
        JButton btnImg = new JButton(new ImageIcon(img));
        
        panel.add(btnOK);
        panel.add(btnImg);
        c.add(panel);
        c.setVisible(true);
    }
}
