package T6;
import java.util.Scanner;

class PekerjaThread extends Thread {
    private int nomorThread;

    public PekerjaThread(int nomorThread) {
        this.nomorThread = nomorThread;
    }
    @Override
    public void run() {
        System.out.println("Thread anak ke-" + nomorThread + " sedang dieksekusi (" + Thread.currentThread().getName() + ")");
    }
}
public class BanyakThread {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan jumlah thread yang ingin dibuat: ");
        int jumlahThread = input.nextInt();

        System.out.println("Thread utama mulai membuat " + jumlahThread + " thread anak...\n");

        for (int i = 1; i <= jumlahThread; i++) {
            PekerjaThread threadAnak = new PekerjaThread(i);
            threadAnak.start();
        }
    }
    
    
    
}
