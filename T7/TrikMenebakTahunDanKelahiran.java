package T7;
import java.util.Scanner;

public class TrikMenebakTahunDanKelahiran {
    // Method berparameter
    int tebakLahir(int bulan, int tanggal) {
        int langkah1 = (bulan * 5) + 6;
        int langkah2 = (langkah1 * 4) + 9;
        int langkah3 = (langkah2 * 5) + tanggal;
        int hasilAkhir = langkah3 - 165;
        return hasilAkhir;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Instansiasi objek baru dari kelas Nomor3
        TrikMenebakTahunDanKelahiran tebak = new TrikMenebakTahunDanKelahiran();
        
        System.out.print("Masukkan bulan lahir (1-12): ");
        int bln = input.nextInt();
        System.out.print("Masukkan tanggal lahir (1-31): ");
        int tgl = input.nextInt();
        
        // Memanggil method lewat objek 'tebak'
        int hasil = tebak.tebakLahir(bln, tgl);
        System.out.println("Hasil akhir = " + hasil);
    }
    
}
