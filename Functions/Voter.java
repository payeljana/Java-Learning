import java.util.*;
public class Voter {
    public static int checkEligibility(int age){
        if(age>18){
            return 1;
        }
        else{
            return 0;
        }
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int age = sc.nextInt();
        if(checkEligibility(age)==1){
            System.out.println(" Eligible to vote");
        }
        else{
            System.out.println(" Not Eligible to vote");
        }

    }
}
