import java.util.*;
public class Inverted {
    public static void main(String[] args) {
        //        System.out.print("*\n**\n***\n**** ");
        int n = 4;
//        Outer Loop
        for (int i = 1; i <= n; i++) {
//            Inner Loop -> space print
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
//            Inner Loop -> star print
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
