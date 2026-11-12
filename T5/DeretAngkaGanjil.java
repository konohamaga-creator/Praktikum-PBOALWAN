package T5;
import java.util.Scanner;


public class DeretAngkaGanjil {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan banyak angka : ");
        int n = input.nextInt();
        
        int total = 0;
        int angkaGanjil = 1;
        
        for (int i = 1; i <= n; i++) {
            System.out.print(angkaGanjil + " ");
            total += angkaGanjil;
            angkaGanjil += 2;
        }
        
        System.out.println("\nTotal penjumlahan : " + total);
    }
    
}
