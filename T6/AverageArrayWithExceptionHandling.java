package T6;
import java.util.InputMismatchException;
import java.util.Scanner;


public class AverageArrayWithExceptionHandling {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Masukkan jumlah bilangan yang akan dirata-ratakan: ");
            int n = input.nextInt();
            double[] angka = new double[n];
            double total = 0;

            for (int i = 0; i < n; i++) {
                System.out.print("Masukkan bilangan ke-" + (i + 1) + ": ");
                angka[i] = input.nextDouble();
                total += angka[i];
            }

            double rataRata = total / n;
            System.out.println("Nilai rata-rata adalah: " + rataRata);

        } catch (InputMismatchException e) {
            System.out.println("Error: Input tidak valid! Harap masukkan angka/bilangan saja.");
        } catch (NegativeArraySizeException e) {
            System.out.println("Error: Jumlah bilangan tidak boleh negatif!");
        } catch (Exception e) {
            System.out.println("Terjadi kesalahan: " + e.getMessage());
        }
    }
    
}
