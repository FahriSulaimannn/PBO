/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modul10;

/**
 *
 * @author fahri
 */
import java.util.Scanner;

public interface ActivityLampu {
    public static final int LAMPU_HIDUP=1;
    public static final int LAMPU_MATI=0;
    public abstract void matikanLampu();
    public abstract void hidupkanLampu();
    
    // Tugas
    public static final int LAMPU_REDUP = 2;
    public abstract void redupkanLampu();
}

class Lampu implements ActivityLampu {
    public int statusLampu;
    
    public void matikanLampu() {
        if(statusLampu == 0) {
            System.out.println("Lampu sudah dinyalakan");
        } else if (statusLampu == 1) {
            System.out.println("Lampu sudah dimatikan");
        }
    }
    
    public void hidupkanLampu() {
        if (statusLampu == 1) {
            System.out.println("Lampu sudah dinyalakan");
        } else {
            System.out.println("Lampu sudah dalam kondisi menyala");
        }
    }
    
    public void redupkanLampu() {
        if (statusLampu == 2) {
            System.out.println("Lampu sudah redup");
        } else {
            setSaklar(LAMPU_REDUP);
            System.out.println("Lampu diredupkan");
        }
    }
    
    public int setSaklar(int saklar) {
        return statusLampu = saklar;
    }
}

class AplikasiLampu {
    public static void main(String[] args) {
        Lampu lampu = new Lampu();
        Scanner sc = new Scanner(System.in);
        lampu.statusLampu = lampu.setSaklar(0);
        System.out.println("Status lampu = " + lampu.statusLampu + " ketikkan");
        System.out.println("1 Untuk menyalakan lampu dan 0 untuk mematikan lampu");
        
        int pilihan = sc.nextInt();
        
        if(pilihan == ActivityLampu.LAMPU_MATI) {
            lampu.matikanLampu();
        } else if (pilihan == ActivityLampu.LAMPU_HIDUP) {
            lampu.hidupkanLampu();
        } else if (pilihan == ActivityLampu.LAMPU_REDUP) {
            lampu.redupkanLampu();
        } else {
            System.out.println("Pilihan tidak valid");
        }
    }
}
