public class pattern11 {
    public static void main(String[] args) {
        int size = 5;

        for (int row = 1; row <= size; row++) {
            for (int spc = 1; spc <= size - row; spc++) {
                System.out.print("  ");
            }
            for (int col = 1; col <= 2 * row - 1; col++) {
                System.out.print(row + " ");
            }
            System.out.println();

        }
    }
}