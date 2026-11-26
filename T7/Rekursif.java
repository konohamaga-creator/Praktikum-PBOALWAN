package T7;


public class Rekursif {
    int hitungFaktorial(int n) {
        if (n == 0 || n == 1) {
            return 1; // Base case (kondisi berhenti)
        } else {
            return n * hitungFaktorial(n - 1); // Memanggil diri sendiri
        }
    }

    public static void main(String[] args) {
        // Instansiasi objek baru dari kelas Nomor5
        Rekursif rekursif = new Rekursif();
        
        int angka = 5;
        System.out.println("Faktorial dari " + angka + " adalah: " + rekursif.hitungFaktorial(angka));
    }
    
}


