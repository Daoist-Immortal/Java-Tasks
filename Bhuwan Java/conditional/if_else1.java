package conditional;
import java.util.Scanner;
public class if_else1 {
    public static void main(){
        //Write a program to input a number and check whether it is even or odd.
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        if (number % 2 ==0){
            System.out.println("the number "+ number + " is even");
        }
        else{
            System.out.println("the number "+ number + " is odd");
        }
        
    }
}
