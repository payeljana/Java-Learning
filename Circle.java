import java.util.*;
public class Circle {
    public static double getCircumference(double radius){
        return 2*Math.PI*radius;
    }

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double radius=sc.nextDouble();
        System.out.println(" Circumference is : " +getCircumference(radius));
    }
}
