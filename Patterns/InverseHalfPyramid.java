import java.util.*;
public class InverseHalfPyramid {
    public static void main(String[] args) {
        //        System.out.print("*\n**\n***\n**** ");
        int n = 4;
        for(int i=n; i>=1; i--){
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
