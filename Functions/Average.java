import java.util.*;
public class Average {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        System.out.println(" Average : " + printAverage(a, b, c));

    }

    public static int printAverage(int a, int b, int c) {
        int average = (a + b + c) / 3;
        return average;
    }
}

