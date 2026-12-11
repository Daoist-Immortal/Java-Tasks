package conditional;

import java.util.Scanner;

public class if_else3 {
    public static void main(String[] args){
        //Write a program to input two numbers and display the greater number.
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number:");
        int number1 = sc.nextInt();
        System.out.print("Enter a number:");
        int number2 = sc.nextInt();

        if (number1> number2){
            System.out.println(number1 + " is greater.");
        }
        else{
            System.out.println(number2 + " is greater");
        }
    }
       
}
