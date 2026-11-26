package T7;
import java.util.Scanner;

class DataMahasiswa {
    String nama;
    String npm;
    String kelas;

    // Method menggunakan kata kunci 'this'
    void setData(String nama, String npm, String kelas) {
        this.nama = nama;
        this.npm = npm;
        this.kelas = kelas;
    }

    void tampilkanData() {
        System.out.println("\n=== DATA MAHASISWA ===");
        System.out.println("Nama  : " + this.nama);
        System.out.println("NPM   : " + this.npm);
        System.out.println("Kelas : " + this.kelas);
    }
}

public class ProgramThis {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        DataMahasiswa mhs = new DataMahasiswa();

        System.out.print("Masukkan Nama  : ");
        String inNama = input.nextLine();
        System.out.print("Masukkan NPM   : ");
        String inNpm = input.nextLine();
        System.out.print("Masukkan Kelas : ");
        String inKelas = input.nextLine();

        mhs.setData(inNama, inNpm, inKelas);
        mhs.tampilkanData();
    }
    
    
}
