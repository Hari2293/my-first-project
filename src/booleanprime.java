public class booleanprime {
        public static void main(String[] args) {
            int start = 10;
            int end = 50;

            for (int i = start; i <= end; i++) {
                boolean isPrime = true;

                if (i <= 1) {
                    continue; // Skip numbers less than or equal to 1
                }

                for (int j = 2; j < i; j++) {
                    if (i % j == 0) {
                        isPrime = false;
                        break;
                    }
                }

                if (isPrime) {
                    System.out.print(i + " ");
                }
            }
        }
    }


