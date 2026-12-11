/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modul12;

/**
 *
 * @author fahri
 */
import java.awt.Color;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;

public class Tugas2 {
    public static void main(String[] args) {
        Frame u = new Frame();
        u.setTitle("Tugas 2");
        u.setSize(400, 300);

        JPanel panel = new JPanel();

        JMenuBar menuBar = new JMenuBar();
        JMenu menuWarna = new JMenu("Ubah Warna");

        JMenuItem itemMerah = new JMenuItem("Merah");
        JMenuItem itemKuning = new JMenuItem("Kuning");
        JMenuItem itemHijau = new JMenuItem("Hijau");

        itemMerah.addActionListener(e -> panel.setBackground(Color.RED));
        itemKuning.addActionListener(e -> panel.setBackground(Color.YELLOW));
        itemHijau.addActionListener(e -> panel.setBackground(Color.GREEN));

        menuWarna.add(itemMerah);
        menuWarna.add(itemKuning);
        menuWarna.add(itemHijau);
        menuBar.add(menuWarna);

        u.setJMenuBar(menuBar);
        u.add(panel);
        u.setVisible(true);
    }
}
