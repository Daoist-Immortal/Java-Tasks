package conditional;
import java.util.*;
public class if_else_if1 {
    //Write a program to input three numbers and find the greatest number.
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number:");
        int num1 = sc.nextInt();
        System.out.print("Enter number:");
        int num2 = sc.nextInt();
        System.out.print("Enter number:");
        int num3 = sc.nextInt();

        if (num1 > num2 && num1 > num3){
            System.out.println(num1 + " is greatest.");
        }
        else if (num2 > num3){
            System.out.println(num2+ " is greatest.");
        }
        else {
            System.out.println(num3 + " is greatest.");

            
        }
        

    }
}
