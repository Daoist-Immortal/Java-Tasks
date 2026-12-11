package conditional;
import java.util.*;
public class if_else_if2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter marks:");
        int marks = sc.nextInt();

        if (marks >= 90){
            System.out.println("A grade.");
        }
        else if (marks >= 80){
            System.out.println("B grade.");
        }
        else if (marks >= 70){
            System.out.println("C grade.");
        }
        else if (marks >= 60){
            System.out.println("D grade.");
        }
        else{
            System.out.println("Fail.");
        }
    }
}
