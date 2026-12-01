package T8;

class PersegiPanjang {
    int panjang;
    int lebar;

    PersegiPanjang(int panjang, int lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    int hitungLuas() {
        return panjang * lebar;
    }
}

public class HitungBidangHitam {
    // Instance method yang menerima objek sebagai parameter
    int hitungLuasHitam(PersegiPanjang luar, PersegiPanjang dalam) {
        return luar.hitungLuas() - dalam.hitungLuas();
    }

    public static void main(String[] args) {
        PersegiPanjang bidangLuar = new PersegiPanjang(10, 5);
        PersegiPanjang bidangDalam = new PersegiPanjang(8, 4);

        // Instansiasi objek dulu untuk memanggil method hitungLuasHitam
        HitungBidangHitam kalkulator = new HitungBidangHitam();
        int luasHitam = kalkulator.hitungLuasHitam(bidangLuar, bidangDalam);

        System.out.println("Luas bidang yang berwarna hitam adalah: " + luasHitam);
    }
    
}
