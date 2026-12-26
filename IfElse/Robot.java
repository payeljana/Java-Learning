import java.util.*;
public class Robot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print(" Enter a Number : ");
        int button = sc.nextInt();
        if (button == 1) {
            System.out.println(" Hello ");
        } else if (button == 2) {
            System.out.println(" Namaste ");
        } else if (button == 3) {
            System.out.println(" Nomoskar ");
        } else {
            System.out.println(" Invalid button ");
        }
    }
}
