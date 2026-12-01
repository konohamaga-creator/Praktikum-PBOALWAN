package T8;
import java.util.Scanner;


public class Faktorial {
    int hitungFaktorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        return n * hitungFaktorial(n - 1);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Faktorial obj = new Faktorial();

        System.out.print("Masukkan angka: ");
        int angka = input.nextInt();

        System.out.println("Hasil faktorial dari " + angka + "! = " + obj.hitungFaktorial(angka));
    }
    
    
}
