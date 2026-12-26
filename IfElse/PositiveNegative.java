import java.util.*;
public class PositiveNegative{
    public static void main(String[] args) {
        Scanner sc = new Scanner( System.in );
        System.out.print(" Enter a Number : ");
        int x = sc.nextInt();
        if( x > 0 ){
            System.out.println(" Positive ");
        }
        else if( x < 0 ){
            System.out.println(" Negative ");
        }
        else{
            System.out.println(" Zero ");
        }

    }
}