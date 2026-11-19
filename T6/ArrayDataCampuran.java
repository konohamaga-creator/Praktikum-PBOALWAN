package T6;

public class ArrayDataCampuran {
    public static void main(String[] args) {
        // Menggunakan tipe data Object[] untuk menampung berbagai tipe data berbeda
        Object[] dataCampuran = {19, 0.2, 'C', "Java", true};

        System.out.println("Isi array data campuran: ");
        for (Object item : dataCampuran) {
            System.out.println(item + " -> (Tipe: " + item.getClass().getSimpleName() + ")");
        }
    }
}
