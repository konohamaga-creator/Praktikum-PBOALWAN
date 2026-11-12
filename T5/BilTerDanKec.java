package T5;
import java.util.Scanner;

public class BilTerDanKec {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int terbesar = Integer.MIN_VALUE;
        int terkecil = Integer.MAX_VALUE;

        for (int i = 1; i <= 10; i++) {
            System.out.print("Masukkan bilangan ke-" + i + " : ");
            int bil = input.nextInt();

            if (bil > terbesar) {
                terbesar = bil;
            }
            if (bil < terkecil) {
                terkecil = bil;
            }
        }

        System.out.println("\nBilangan terbesar : " + terbesar);
        System.out.println("Bilangan terkecil : " + terkecil);
    }
}
