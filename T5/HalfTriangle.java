package T5;


public class HalfTriangle {
   public static void main(String[] args) {
        int baris = 5;
        for (int i = 1; i <= baris; i++) {
            for (int spasi = i; spasi < baris; spasi++) {
                System.out.print(" ");
            }
            for (int bintang = 1; bintang <= (2 * i - 1); bintang++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
}
