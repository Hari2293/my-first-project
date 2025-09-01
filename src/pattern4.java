public class pattern4 {
    public static void main(String[] args) {
        int size=8;

        for( int row=1; row<=size; row++){
            for(int  spc=1; spc<=size-row;spc++){
                System.out.print(" ");
            }
            for(int col=1;col<=row; col++){
                System.out.print("* ");
            }
            System.out.println();

        }
    }
}
