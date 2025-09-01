public class Automorphic {
    public static void main(String[] args) {
        int n = 25;
        int sq=n*n;
        int n1 = n;
        int count = 0;
        int step = 1;
        while (n != 0) {
            n = n / 10;
            count += 1;

        }
        System.out.println(count);
        for (int i = 1; i <= count; i++) {
            step = step * 10;

        }
        if ((sq % step) == n1) {
            System.out.println("automorphic");
        } else {
            System.out.println("not automorohic");
        }
    }
}