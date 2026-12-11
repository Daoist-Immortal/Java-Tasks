package array1;
import java.util.*;
public class sumof1darray {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int arr[] = new int[5];
        System.out.println("Enter matrix 1 :");
        for(int i = 0; i<5; i++){
                arr[i] = sc.nextInt();
        }
        int sum = 0;
        for(int i = 0; i<5; i++){
            sum = arr[i] + sum;
        }
        System.out.println("Sum = " + sum);
    }
}
