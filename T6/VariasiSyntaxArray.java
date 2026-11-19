package T6;

public class VariasiSyntaxArray {
    public static void main(String[] args) {
        // Variasi 1: Deklarasi dan inisialisasi langsung dengan nilai
        int[] array1 = {10, 20, 30, 40, 50};

        // Variasi 2: Deklarasi ukuran array terlebih dahulu, lalu diisi per indeks
        int[] array2 = new int[3];
        array2[0] = 5;
        array2[1] = 15;
        array2[2] = 25;

        // Variasi 3: Deklarasi menggunakan kata kunci 'new int[]' sekaligus isi datanya
        int array3[] = new int[]{100, 200, 300};

        System.out.println("Array 1 elemen ke-0: " + array1[0]);
        System.out.println("Array 2 elemen ke-1: " + array2[1]);
        System.out.println("Array 3 elemen ke-2: " + array3[2]);
    }
}
