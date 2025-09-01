public class pattern7 {
    public static void main(String[] args) {
        int size=5;
        for(int row=1;row<=5;row++){
            for(int col=1;col<=row;col++){
                System.out.print(row+" ");
            }
            System.out.println();
        }
    }
}
