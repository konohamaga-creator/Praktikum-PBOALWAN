package T5;
import java.util.Scanner;

public class PenjumlahanRata {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan jumlah bilangan : ");
        int jumlah = input.nextInt();
        
        double total = 0;
        for (int i = 1; i <= jumlah; i++) {
            System.out.print("Bilangan ke-" + i + " : ");
            double bil = input.nextDouble();
            total += bil;
        }
        
        double rataRata = total / jumlah;
        System.out.println("\nTotal jumlah bilangan : " + total);
        System.out.println("Rata-rata             : " + rataRata);
    }
    
}
