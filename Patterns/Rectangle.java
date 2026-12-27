import java.util.*;
public class Rectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print(" Enter n : ");
        int n = sc.nextInt();
        System.out.print(" Enter m : ");
        int m = sc.nextInt();
//        Outer Loop
        for( int i=1; i<=n; i++){
//            Inner Loop
            for(int j=1; j<=m; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}