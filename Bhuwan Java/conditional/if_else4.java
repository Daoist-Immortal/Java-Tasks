package conditional;
import java.util.*;
public class if_else4 {
    public static void main(String[] args){
    //Write a program to input marks and display Pass or Fail.
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter marks:");
        int marks = sc.nextInt();

        if (marks > 45){
            System.out.println("Pass!");
        }
        else {
            System.out.println("Fail!");
        }
    }
}
