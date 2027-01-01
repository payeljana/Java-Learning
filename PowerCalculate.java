import java.util.*;
public class PowerCalculate {
    public static double calculatePower(double x, int n){
        double result = 1.0;
        for(int i=0; i<n; i++){
            result =result*x;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" Enter x : ");
        double x = sc.nextDouble();
        System.out.println(" Enter n : ");
        int n = sc.nextInt();
        System.out.println(calculatePower(x,n));

    }
}
