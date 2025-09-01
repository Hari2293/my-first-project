public class pattern12 {
    public static void main(String[] args) {
        int size = 4;

        for (int row = 1; row <= size; row++) {
            int temp=1;
            for (int spc = 1; spc <= size - row; spc++) {
                System.out.print(" ");
            }
            for (int col = 1; col <= 2 * row - 1; col++) {
                if (col < size) {
                    ;
                    System.out.print(temp++);
                } else {

                    System.out.print(temp--);
                }
            }
            System.out.println();
        }
    }
}
