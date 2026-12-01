package T8;
import java.util.Scanner;


public class KonversiBilBulatToBin {
    void keBiner(int n) {
        if (n > 1) {
            keBiner(n / 2);
        }
        System.out.print(n % 2);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        KonversiBilBulatToBin obj = new KonversiBilBulatToBin();

        System.out.print("Masukkan bilangan bulat: ");
        int angka = input.nextInt();

        System.out.print("Bilangan biner: ");
        if (angka == 0) {
            System.out.print(0);
        } else {
            obj.keBiner(angka);
        }
        System.out.println();
    }
    
}
