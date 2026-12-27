
package test;

import adt.BST;
import entitas.Buku;

public class BSTTest {

    public static void main(String[] args) {

        BST bst = new BST();

        Buku b1 = new Buku("B003", "Laskar Pelangi",
                "Andrea Hirata", 5);

        Buku b2 = new Buku("B001", "Bumi",
                "Tere Liye", 3);

        Buku b3 = new Buku("B005", "Negeri 5 Menara",
                "Ahmad Fuadi", 4);

        Buku b4 = new Buku("B002", "Pulang",
                "Tere Liye", 2);

        Buku b5 = new Buku("B004", "Hujan",
                "Tere Liye", 6);

        // Pengujian Insert
        System.out.println("=== INSERT ===");

        System.out.println(bst.insert(b1));
        System.out.println(bst.insert(b2));
        System.out.println(bst.insert(b3));
        System.out.println(bst.insert(b4));
        System.out.println(bst.insert(b5));

        // Pengujian Search
        System.out.println("\n=== SEARCH ===");

        Buku cari = bst.search("B003");

        if (cari != null) {
            System.out.println(cari);
        } else {
            System.out.println("Buku tidak ditemukan");
        }

        // Pengujian In-Order
        System.out.println("\n=== IN ORDER ===");
        tampilkan(bst.inOrder());

        // Pengujian Pre-Order
        System.out.println("\n=== PRE ORDER ===");
        tampilkan(bst.preOrder());

        // Pengujian Post-Order
        System.out.println("\n=== POST ORDER ===");
        tampilkan(bst.postOrder());

        // Pengujian Statistik
        System.out.println("\n=== STATISTIK ===");

        System.out.println("Jumlah Node: "
                + bst.jumlahNode());

        System.out.println("Tinggi Pohon: "
                + bst.tinggi());

        System.out.println("Minimum: "
                + bst.minimum());

        System.out.println("Maksimum: "
                + bst.maksimum());

        // Pengujian Delete
        System.out.println("\n=== DELETE ===");

        System.out.println("Hapus B001: "
                + bst.delete("B001"));

        System.out.println("Hapus B005: "
                + bst.delete("B005"));

        System.out.println("Hapus B003: "
                + bst.delete("B003"));

        // Data setelah penghapusan
        System.out.println("\n=== DATA SETELAH DELETE ===");

        tampilkan(bst.inOrder());

        System.out.println("Jumlah Node Akhir: "
                + bst.jumlahNode());
    }

    public static void tampilkan(Buku[] data) {
        for (int i = 0; i < data.length; i++) {
            System.out.println(data[i]);
        }
    }
}
