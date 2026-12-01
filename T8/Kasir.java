package T8;
import java.util.Scanner;



public class Kasir {
    double hargaBarang;
    int jumlahBarang;
    double diskon; // dalam persen (misal: 10 untuk 10%)

    // Constructor 1: Hanya harga barang saja
    public Kasir(double hargaBarang) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = 1;
        this.diskon = 0;
    }

    // Constructor 2: Harga barang dan jumlah barang saja
    public Kasir(double hargaBarang, int jumlahBarang) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
        this.diskon = 0;
    }

    // Constructor 3: Data lengkap (harga, jumlah, dan diskon)
    public Kasir(double hargaBarang, int jumlahBarang, double diskon) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
        this.diskon = diskon;
    }

    void tampilkanTotal() {
        double subtotal = hargaBarang * jumlahBarang;
        double potongan = subtotal * (diskon / 100);
        double totalBayar = subtotal - potongan;
        System.out.println("Total Harga yang harus dibayar: Rp " + totalBayar);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== PROGRAM KASIR ===");
        System.out.println("Pilih data yang diketahui:");
        System.out.println("1. Harga barang saja");
        System.out.println("2. Harga barang dan jumlah barang");
        System.out.println("3. Lengkap (harga, jumlah, dan diskon)");
        System.out.print("Masukkan pilihan (1-3): ");
        int pilihan = input.nextInt();

        System.out.print("Masukkan harga barang: Rp ");
        double harga = input.nextDouble();

        if (pilihan == 1) {
            Kasir transaksi = new Kasir(harga);
            transaksi.tampilkanTotal();
        } else if (pilihan == 2) {
            System.out.print("Masukkan jumlah barang: ");
            int jumlah = input.nextInt();

            Kasir transaksi = new Kasir(harga, jumlah);
            transaksi.tampilkanTotal();
        } else if (pilihan == 3) {
            System.out.print("Masukkan jumlah barang: ");
            int jumlah = input.nextInt();
            System.out.print("Masukkan diskon (%): ");
            double diskon = input.nextDouble();

            Kasir transaksi = new Kasir(harga, jumlah, diskon);
            transaksi.tampilkanTotal();
        } else {
            System.out.println("Pilihan tidak valid!");
        }
    }
}
