package conditional;

import java.util.Scanner;

public class grade_program {
    public static void main(String[] args){
        System.out.println("Enter your marks:");
        Scanner sc = new Scanner(System.in);
        int marks = sc.nextInt();
        System.out.println("Your Grade:");
        if (marks >=40){
            
            if (marks>=90){
            System.out.println("A+");
            }
            else if (marks>=80){
                System.out.println("A");
            }
            else if (marks>=70){
                System.out.println("B+");
            }
            else if (marks>=60){
                System.out.println("B");
            }
            else if (marks>=50){
                System.out.println("C+");
            }
            else if (marks>=40){
                System.out.println("C");
            }
        }
        else{
                System.out.println("NG");
            }
    }
}
