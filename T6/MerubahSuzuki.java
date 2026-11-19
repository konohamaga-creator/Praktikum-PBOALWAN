package T6;
import java.util.Arrays;

public class MerubahSuzuki {
    public static void main(String[] args) {
        String[] mobil = {"Tesla", "Suzuki", "Civic", "Mazda", "BMW"};

        // Menampilkan isi array SEBELUM diubah (Before)
        System.out.println("Array sebelum diubah : " + Arrays.toString(mobil));

        // Mencari indeks yang bernilai "Suzuki" dan mengubahnya
        for (int i = 0; i < mobil.length; i++) {
            if (mobil[i].equals("Suzuki")) {
                mobil[i] = "Toyota"; // Nilai baru pengganti Suzuki
                System.out.println("Indeks ke-" + i + " diubah menjadi: " + mobil[i]);
            }
        }

        // Menampilkan isi array SESUDAH diubah (After)
        System.out.println("Array sesudah diubah : " + Arrays.toString(mobil));
    }
    
}
