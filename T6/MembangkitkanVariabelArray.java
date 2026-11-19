package T6;
import java.util.Arrays;
import java.util.Scanner;

public class MembangkitkanVariabelArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // a. Masukkan jumlah elemen array
        System.out.print("Masukkan jumlah elemen array: ");
        int n = input.nextInt();
        int[] data = new int[n];

        // b. Memasukkan nilai elemen
        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan elemen indeks ke-" + i + ": ");
            data[i] = input.nextInt();
        }

        // c. Nilai terbesar, terkecil, dan posisi indeksnya
        int max = data[0], min = data[0];
        int idxMax = 0, idxMin = 0;
        int totalSemua = 0;
        int totalIndeksGanjil = 0;
        int totalIndeksGenap = 0;

        for (int i = 0; i < n; i++) {
            if (data[i] > max) {
                max = data[i];
                idxMax = i;
            }
            if (data[i] < min) {
                min = data[i];
                idxMin = i;
            }
            totalSemua += data[i];

            if (i % 2 != 0) {
                totalIndeksGanjil += data[i]; // e. Indeks ganjil (NPM genap)
            } else {
                totalIndeksGenap += data[i];  // f. Indeks genap (NPM ganjil)
            }
        }

        System.out.println("\n--- HASIL ANALISIS ARRAY ---");
        System.out.println("Nilai Terbesar: " + max + " (pada indeks ke-" + idxMax + ")");
        System.out.println("Nilai Terkecil: " + min + " (pada indeks ke-" + idxMin + ")");

        // d. Jumlah dan rata-rata
        double rataRata = (double) totalSemua / n;
        System.out.println("Total semua elemen: " + totalSemua);
        System.out.println("Rata-rata: " + rataRata);

        // e & f. Penjumlahan berdasarkan indeks
        System.out.println("Jumlah elemen berindeks ganjil (NPM Genap): " + totalIndeksGanjil);
        System.out.println("Jumlah elemen berindeks genap (NPM Ganjil): " + totalIndeksGenap);

        // g. Cek ganjil/genap hasil penjumlahan (Sesuaikan variabel dengan NPM-mu)
        int hasilCek = totalIndeksGenap; // Ganti ke totalIndeksGanjil jika NPM kamu genap
        String ket = (hasilCek % 2 == 0) ? "Genap" : "Ganjil";
        System.out.println("Hasil penjumlahan (" + hasilCek + ") bernilai: " + ket);

        // h. Mengurutkan elemen array
        Arrays.sort(data);
        System.out.println("Array setelah diurutkan: " + Arrays.toString(data));
    }
    
}
