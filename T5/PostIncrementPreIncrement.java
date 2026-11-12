package T5;


public class PostIncrementPreIncrement {
    public static void main(String[] args) {
        System.out.println("=== Post-Increment (i++) ===");
        int i = 0;
        while (i < 5) {
            // Nilai i dicetak DULU, baru ditambah 1 (output: 0 1 2 3 4)
            System.out.print(i++ + " ");
        }

        System.out.println("\n\n=== Pre-Increment (++i) ===");
        int j = 0;
        while (j < 5) {
            // Nilai j ditambah 1 DULU, baru dicetak (output: 1 2 3 4 5)
            System.out.print(++j + " ");
        }
        System.out.println();
    }
    
}
