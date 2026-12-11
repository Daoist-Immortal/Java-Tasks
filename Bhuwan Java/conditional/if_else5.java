package conditional;
import java.util.*;
public class if_else5 {
    //Write a program to input a person's age and check whether 
    // they are a minor or an adult. (Below 18 = Minor, 18 or above = Adult.)
    public static void main(String[] args){
    
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter age:");
        int age = sc.nextInt();

        if (age >= 18){
            System.out.println("Adult");
        }
        else {
            System.out.println("Minor");
        }
    }
}
