package T8;

class Angka {
    int nilai;

    Angka(int nilai) {
        this.nilai = nilai;
    }
}

public class BarisanAngka {
    // Instance method (non-static) untuk mengubah nilai objek lewat referensi
    void kaliDua(Angka obj) {
        obj.nilai = obj.nilai * 2;
    }

    public static void main(String[] args) {
        Angka a = new Angka(6);
        BarisanAngka operasi = new BarisanAngka();

        System.out.print("{");
        for (int i = 0; i < 5; i++) {
            System.out.print(a.nilai);
            if (i < 4) {
                System.out.print(", ");
            }
            // Dipanggil lewat objek 'operasi'
            operasi.kaliDua(a);
        }
        System.out.println("}");
    }
}
