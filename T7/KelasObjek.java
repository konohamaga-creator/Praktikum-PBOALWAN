//Penjelasan Mekanisme (Instansiasi):
//Kelas (Class) adalah blueprint (cetak biru/rancangan) yang mendefinisikan atribut (variabel) dan perilaku (method). Kelas belum memakan memori untuk data nyata.
//Objek (Object) adalah wujud nyata dari kelas tersebut. Proses mengubah kelas menjadi objek disebut Instansiasi menggunakan kata kunci new.
//Tahapan di Memori:
//Deklarasi: Membuat variabel referensi (misal: Mobil mobilSaya;).
//Instansiasi: Keyword new mengalokasikan ruang di memori (Heap) untuk objek baru.
//Inisialisasi: Memanggil konstruktor kelas untuk memberi nilai awal pada atribut objek tersebut.

package T7;

class Mobil {
    String merk;
    
    void jalan() {
        System.out.println("Mobil " + merk + " sedang melaju.");
    }
}


public class KelasObjek {
    public static void main(String[] args) {
        // Mekanisme instansiasi kelas Mobil menjadi objek mobil1
        Mobil mobil1 = new Mobil(); 
        
        // Mengisi atribut dan memanggil method objek
        mobil1.merk = "Toyota";
        mobil1.jalan();
    }
    
    
}
