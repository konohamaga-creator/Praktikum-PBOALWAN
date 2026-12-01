package T8;
import java.util.Scanner;


public class NilaiPangkat {
    int hitungPangkat(int basis, int eksponen) {
        if (eksponen == 0) {
            return 1;
        }
        return basis * hitungPangkat(basis, eksponen - 1);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        NilaiPangkat obj = new NilaiPangkat();

        System.out.print("Masukkan bilangan pokok: ");
        int basis = input.nextInt();
        System.out.print("Masukkan pangkat: ");
        int pangkat = input.nextInt();

        System.out.println("Hasil " + basis + "^" + pangkat + " = " + obj.hitungPangkat(basis, pangkat));
    }
    
}
