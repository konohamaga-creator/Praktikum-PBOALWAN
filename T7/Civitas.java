package T7;

// Superclass
class Civitass {
    String nama;
    String status;

    void tampilInfo() {
        System.out.println("Nama   : " + nama);
        System.out.println("Status : " + status + " Fakultas Teknik");
        System.out.println("------------------------------------");
    }
}

// Subclass 1
class Dosen extends Civitass {
    Dosen(String nama) {
        this.nama = nama;
        this.status = "Dosen";
    }
}

// Subclass 2
class Mahasiswa extends Civitass {
    Mahasiswa(String nama) {
        this.nama = nama;
        this.status = "Mahasiswa";
    }
}

// Subclass 3
class Staff extends Civitass {
    Staff(String nama) {
        this.nama = nama;
        this.status = "Staff";
    }
}

public class Civitas {
    public static void main(String[] args) {
        Dosen dsn = new Dosen("Dr. Budi Santoso, M.T.");
        Mahasiswa mhs = new Mahasiswa("Andi Pratama");
        Staff stf = new Staff("Siti Aminah, S.Kom.");

        dsn.tampilInfo();
        mhs.tampilInfo();
        stf.tampilInfo();
    }
}