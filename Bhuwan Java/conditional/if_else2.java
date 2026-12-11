package conditional;
import java.util.*;
public class if_else2 {
    public static void main(String[] args){
        //Write a program to input a number and check whether it is positive or negative.
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number:");
        int number = sc.nextInt();
        if ( number >=0){
            System.out.println("the number is positive.");
        }
        else{
            System.out.println("The number is negative.");
        }
    }
}
