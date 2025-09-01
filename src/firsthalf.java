public class firsthalf {
    public static void main(String[] args) {
        int num=12321;
        String str=Integer.toString(num);
        int len=str.length();
        int half=(len+1)/2;
        String firstHalf = str.substring(0, half);      // "123"
        String secondHalf = str.substring(half);        // "21"
        String reversedFirst = new StringBuilder(firstHalf).reverse().toString();  // "321"
        String result = reversedFirst + secondHalf;

        System.out.println("Original: " + num);
        System.out.println("Modified: " + result);  // Output: 32121
    }
}
