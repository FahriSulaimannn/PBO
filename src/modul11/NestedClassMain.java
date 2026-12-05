/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modul11;

/**
 *
 * @author fahri
 */
class NestedClass {
    String nama = ""; // isi value nama dengan nama Anda
    String nim = ""; // isi value nim dengan nim Anda

    public void printNama() {
        System.out.println(nama + " : " + nim);
    }

    static class StaticNestedClass {
        static String jurusan = "informatika";

        public void aksesPrintNama() {
            NestedClass outer = new NestedClass();
            outer.printNama();
        }
    }

    class InnerClass {
        public void printJurusan() {
            System.out.println("Jurusan : " + StaticNestedClass.jurusan);
        }
    }
}

public class NestedClassMain {
    public static void main(String[] args) {
        NestedClass.StaticNestedClass staticNested = new NestedClass.StaticNestedClass();
        staticNested.aksesPrintNama();

        NestedClass outer = new NestedClass();
        NestedClass.InnerClass inner = outer.new InnerClass();
        inner.printJurusan();
    }
}