import java.util.*;
public class GreaterNumber{
    public static int findgreater(int a, int b){
        if(a>b){
            return a;
        }
        else{
            return b;
        }
    }

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("Greater Number is : " +findgreater(a,b));
    }
}
