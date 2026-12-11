package conditional;
import java.util.*;
public class if_else_if5 {
    public static void main(String[] args){
       // Write a program to input a day number (1–7) and display the corresponding day of the week.
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();

        if (number == 1){
            System.out.println("Sunday.");
        }
        else if (number == 2){
            System.out.println("Monday.");
        }
        else if (number == 3){
            System.out.println("Tuesday.");
        }
        else if (number == 4){
            System.out.println("Wednesday.");
        }
        else if (number == 5){
            System.out.println("thursday.");
        }
        else if (number == 6){
            System.out.println("friday.");
        }
        else if (number == 7){
            System.out.println("saturday.");
        }
    }
}
