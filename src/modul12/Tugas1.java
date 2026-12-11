/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modul12;

/**
 *
 * @author fahri
 */
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import modul12.Frame;

public class Tugas1 {
    public static void main(String[] args) {
        Frame u = new Frame();
        u.setTitle("Tugas 1");
        u.setSize(650, 220);

        JLabel pernyataan = new JLabel("Modul Praktikum Pemrograman Berorientasi Objek jelas dan mudah");
        String[] pilihan = {
            "Sangat tidak setuju",
            "Tidak setuju",
            "Kurang setuju",
            "Setuju",
            "Sangat Setuju"
        };
        JComboBox<String> comboBox = new JComboBox<>(pilihan);

        JPanel panel = new JPanel();
        panel.add(pernyataan);
        panel.add(comboBox);

        u.add(panel);
        u.setVisible(true);
    }
}