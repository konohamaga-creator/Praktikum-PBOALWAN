package T6;

class ThreadBaru extends Thread {
    @Override
    public void run() {
        System.out.println("Thread baru sedang berjalan! Nama Thread: " + Thread.currentThread().getName());
    }
}

public class PewarisanKelas {
    public static void main(String[] args) {
        ThreadBaru t1 = new ThreadBaru();
        t1.start(); // Memulai eksekusi thread baru
    }
    
    
}
