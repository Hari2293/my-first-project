public class sumofFirsttwodigits {
    public static void main(String[] args) {
        int num=123;
        int first=num/100;
        int sec=(num/10)%10;
        int third=num%10;
        if(first+sec==third){
            System.out.println("true");
        }
        else {
            System.out.println("false");
        }
    }
}
