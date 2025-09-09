package Modul_2;

public class SegitigaModif {

    // Variabel anggota untuk menyimpan koordinat titik-titik segitiga
    // Tipe data: double, x1, y1, x2, y2, x3, y3 (nama variabel)
    public double x1, y1, x2, y2, x3, y3;

    // Konstruktor dengan parameter untuk menginisialisasi koordinat segitiga
    // Tipe data: public (dapat diakses dari kelas lain), SegitigaModif (nama konstruktor), double x1, double y1, double x2, double y2, double x3, double y3 (parameter)
    public SegitigaModif(double x1, double y1, double x2, double y2, double x3, double y3) {
        // Menginisialisasi variabel anggota dengan nilai yang diterima dari parameter konstruktor
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
        this.x3 = x3;
        this.y3 = y3;
    }

    // Metode aksesor untuk mengambil nilai koordinat segitiga
    // Tipe data: public (dapat diakses dari kelas lain), double (tipe pengembalian), getX1 (nama metode)
    public double getX1() {
        return this.x1;
    }

    // Metode aksesor untuk mengambil nilai koordinat segitiga
    // Tipe data: public (dapat diakses dari kelas lain), double (tipe pengembalian), getY1 (nama metode)
    public double getY1() {
        return this.y1;
    }

    // Metode aksesor untuk mengambil nilai koordinat segitiga
    // Tipe data: public (dapat diakses dari kelas lain), double (tipe pengembalian), getX2 (nama metode)
    public double getX2() {
        return this.x2;
    }

    // Metode aksesor untuk mengambil nilai koordinat segitiga
    // Tipe data: public (dapat diakses dari kelas lain), double (tipe pengembalian), getY2 (nama metode)
    public double getY2() {
        return this.y2;
    }

    // Metode aksesor untuk mengambil nilai koordinat segitiga
    // Tipe data: public (dapat diakses dari kelas lain), double (tipe pengembalian), getX3 (nama metode)
    public double getX3() {
        return this.x3;
    }

    // Metode aksesor untuk mengambil nilai koordinat segitiga
    // Tipe data: public (dapat diakses dari kelas lain), double (tipe pengembalian), getY3 (nama metode)
    public double getY3() {
        return this.y3;
    }

    // Metode mutator untuk mengubah nilai koordinat segitiga
    // Tipe data: public (dapat diakses dari kelas lain), void (tipe pengembalian, tidak ada nilai yang dikembalikan), setX1 (nama metode), double x1 (parameter)
    public void setX1(double x1) {
        this.x1 = x1;
    }

    // Metode mutator untuk mengubah nilai koordinat segitiga
    // Tipe data: public (dapat diakses dari kelas lain), void (tipe pengembalian, tidak ada nilai yang dikembalikan), setY1 (nama metode), double y1 (parameter)
    public void setY1(double y1) {
        this.y1 = y1;
    }

    // Metode mutator untuk mengubah nilai koordinat segitiga
    // Tipe data: public (dapat diakses dari kelas lain), void (tipe pengembalian, tidak ada nilai yang dikembalikan), setX2 (nama metode), double x2 (parameter)
    public void setX2(double x2) {
        this.x2 = x2;
    }

    // Metode mutator untuk mengubah nilai koordinat segitiga
    // Tipe data: public (dapat diakses dari kelas lain), void (tipe pengembalian, tidak ada nilai yang dikembalikan), setY2 (nama metode), double y2 (parameter)
    public void setY2(double y2) {
        this.y2 = y2;
    }

    // Metode mutator untuk mengubah nilai koordinat segitiga
    // Tipe data: public (dapat diakses dari kelas lain), void (tipe pengembalian, tidak ada nilai yang dikembalikan), setX3 (nama metode), double x3 (parameter)
    public void setX3(double x3) {
        this.x3 = x3;
    }

    // Metode mutator untuk mengubah nilai koordinat segitiga
    // Tipe data: public (dapat diakses dari kelas lain), void (tipe pengembalian, tidak ada nilai yang dikembalikan), setY3 (nama metode), double y3 (parameter)
    public void setY3(double y3) {
        this.y3 = y3;
    }

    // Metode untuk menghitung panjang sisi segitiga
    // Tipe data: public (dapat diakses dari kelas lain), double (tipe pengembalian), hitungSisi (nama metode), double xa, double ya, double xb, double yb (parameter)
    public double hitungSisi(double xa, double ya, double xb, double yb) {
        // Menghitung jarak antara dua titik menggunakan rumus jarak antara dua titik
        // Tipe data: return (kata kunci), Math.sqrt (fungsi untuk menghitung akar kuadrat), Math.pow (fungsi untuk menghitung pangkat), xa - xb (perbedaan koordinat x), ya - yb (perbedaan koordinat y)
        return Math.sqrt(Math.pow(xa - xb, 2) + Math.pow(ya - yb, 2));
    }

    // Metode untuk menghitung keliling segitiga
    // Tipe data: public (dapat diakses dari kelas lain), double (tipe pengembalian), hitungKeliling (nama metode)
    public double hitungKeliling() {
        // Menghitung keliling segitiga dengan menjumlahkan panjang sisi-sisinya
        // Tipe data: return (kata kunci), hitungSisi (memanggil metode hitungSisi), x1, y1, x2, y2 (parameter), hitungSisi (memanggil metode hitungSisi), x2, y2, x3, y3 (parameter), hitungSisi (memanggil metode hitungSisi), x3, y3, x1, y1 (parameter)
        return hitungSisi(x1, y1, x2, y2) + hitungSisi(x2, y2, x3, y3) + hitungSisi(x3, y3, x1, y1);
    }

    // Metode untuk menghitung luas segitiga
    // Tipe data: public (dapat diakses dari kelas lain), double (tipe pengembalian), hitungLuas (nama metode)
    public double hitungLuas() {
        // Menghitung luas segitiga dengan rumus luas berdasarkan keliling dan sisi
        // Tipe data: double, s (variabel lokal untuk menyimpan keliling), Math.sqrt (fungsi untuk menghitung akar kuadrat), s (variabel lokal), hitungSisi (memanggil metode hitungSisi), x1, y1, x2, y2 (parameter), hitungSisi (memanggil metode hitungSisi), x2, y2, x3, y3 (parameter), hitungSisi (memanggil metode hitungSisi), x3, y3, x1, y1 (parameter)
        double s = hitungKeliling();
        return Math.sqrt(s * (s - hitungSisi(x1, y1, x2, y2)) *
                (s - hitungSisi(x2, y2, x3, y3)) *
                (s - hitungSisi(x3, y3, x1, y1)));
    }
}
