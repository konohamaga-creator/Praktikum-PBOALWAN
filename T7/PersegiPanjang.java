package T7;
import java.util.Scanner;

public class PersegiPanjang {
    
    // Method biasa pakai int (tanpa static dan tanpa double)
    int hitungKeliling(int panjang, int lebar) {
        return 2 * (panjang + lebar);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Membuat objek baru dari kelas PersegiPanjang
        PersegiPanjang pp = new PersegiPanjang();
        
        System.out.print("Masukkan panjang: ");
        int p = input.nextInt();
        
        System.out.print("Masukkan lebar: ");
        int l = input.nextInt();
        
        // Memanggil method lewat objek 'pp'
        int hasil = pp.hitungKeliling(p, l);
        
        System.out.println("Keliling Persegi Panjang = " + hasil);
    }
}