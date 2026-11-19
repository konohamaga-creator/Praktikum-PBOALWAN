package T6;


public class DuaMacamPerulangan {
    public static void main(String[] args) {
        int[] age = {12, 4, 5, 2, 6};

        // Cara 1: Menggunakan perulangan For Biasa (berdasarkan indeks)
        System.out.println("Menampilkan array dengan For Loop biasa:");
        for (int i = 0; i < age.length; i++) {
            System.out.println("Indeks " + i + ": " + age[i]);
        }

        // Cara 2: Menggunakan perulangan Enhanced For (For-Each)
        System.out.println("\nMenampilkan array dengan For-Each Loop:");
        for (int umur : age) {
            System.out.println("Nilai: " + umur);
        }
    }
    
}
