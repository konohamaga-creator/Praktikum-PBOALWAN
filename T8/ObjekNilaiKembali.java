package T8;

class DataNilai {
    double[] nilai;
    double rataRata;

    // Mengirimkan sejumlah nilai melalui constructor (varargs)
    DataNilai(double... nilai) {
        this.nilai = nilai;
    }

    // Method mengembalikan tipe data berupa Objek (DataNilai)
    DataNilai hitungRataRata() {
        double total = 0;
        for (double n : nilai) {
            total += n;
        }
        this.rataRata = total / nilai.length;
        return this; // Mengembalikan objek itu sendiri
    }
}

public class ObjekNilaiKembali {
    public static void main(String[] args) {
        DataNilai data = new DataNilai(80, 90, 75, 85, 95);
        
        // Menampung objek yang dikembalikan
        DataNilai hasil = data.hitungRataRata();

        System.out.println("Rata-rata nilai adalah: " + hasil.rataRata);
    }
    
    
}
