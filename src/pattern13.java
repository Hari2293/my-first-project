public class pattern13 {
    public static void main(String[] args) {
        int size=4;
        for(int row=1;row<=size;row++){
            int temp=1;
            for(int col=1;col<=2*size-1;col++){
                if(row+col>=size+1 && col-row<=size-1){
                    if(col<size){
                        System.out.print(temp++);
                    }
                    else{
                        System.out.print(temp--);
                    }
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
