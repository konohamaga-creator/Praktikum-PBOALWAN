package T5;


public class FullTriangle {
    public static void main(String[] args) {
        int n = 3; // Tinggi setengah bagian atas (hingga baris tengah terlebar)
        
        // Bagian atas
        for (int i = 1; i <= n; i++) {
            for (int spasi = i; spasi < n; spasi++) {
                System.out.print(" ");
            }
            for (int bintang = 1; bintang <= (2 * i - 1); bintang++) {
                System.out.print("*");
            }
            System.out.println();
        }
        
        // Bagian bawah
        for (int i = n - 1; i >= 1; i--) {
            for (int spasi = n; spasi > i; spasi--) {
                System.out.print(" ");
            }
            for (int bintang = 1; bintang <= (2 * i - 1); bintang++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
}
