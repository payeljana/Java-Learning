// In the fibonacci series, a number is the sum of the previous 2 numbers that came before it
import java.util.*;

public class FibonacciSeries {

    // Function Creation
    public static void fibonacci(int n) {

        int a = 0, b = 1;

        System.out.print(a + " ");

        if(n > 1) {

            for(int i = 2; i <= n; i++) {

                System.out.print(b + " ");

                int temp = b;
                b = a + b;
                a = temp;
            }

            System.out.println();
        }
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        // Function Call
        fibonacci(n);
    }
}
