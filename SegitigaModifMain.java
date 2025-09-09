package Modul_2;

public class SegitigaModifMain {
    public static void main(String[] args) {
        // Membuat objek seg1 dari kelas SegitigaModif
        SegitigaModif seg1 = new SegitigaModif(1, 2, 7, 2, 7, 9);
        // Menghitung dan menampilkan luas segitiga seg1
        System.out.println("Luas segitiga dengan titik (1,2), (7,2) dan (7,9) adalah :" + seg1.hitungLuas());

        // Membuat objek seg2 dari kelas SegitigaModif
        SegitigaModif seg2 = new SegitigaModif(0, 0, 5, 4, 8, 2);
        // Menghitung dan menampilkan luas segitiga seg2
        System.out.println("Luas segitiga dengan titik (0,0), (5,4) dan (8,2) adalah :" + seg2.hitungLuas());
    }
}
