import java.util.*;
public class GCDCalculator {
    public static int gcdCalculate(int a,int b){
        if(b==0){
            return a;
        }
        return gcdCalculate(b,a%b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println(" GCD is : " +gcdCalculate(a,b));

    }
}
