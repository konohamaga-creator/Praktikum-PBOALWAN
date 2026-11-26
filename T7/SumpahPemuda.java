package T7;

class SumpahPemudaa {
    String pembuka;

    // Konstruktor berisi kalimat pembuka
    public SumpahPemudaa() {
        pembuka = "Kami putra dan putri Indonesia";
    }
    // Method untuk menampilkan tiga isi sumpah
    void tampilkanSumpah() {
        System.out.println(pembuka + ", mengaku bertumpah darah yang satu, tanah air Indonesia.");
        System.out.println(pembuka + ", mengaku berbangsa yang satu, bangsa Indonesia.");
        System.out.println(pembuka + ", menjunjung bahasa persatuan, bahasa Indonesia.");
    }
}

public class SumpahPemuda {
    public static void main(String[] args) {
        // Saat objek dibuat, konstruktor otomatis dijalankan
        SumpahPemudaa sp = new SumpahPemudaa();
        sp.tampilkanSumpah();
    }
    
    
    
}
