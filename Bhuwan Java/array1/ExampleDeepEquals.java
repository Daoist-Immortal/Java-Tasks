package array1;

import java.util.Arrays; 
 
public class ExampleDeepEquals { 
   
    public static void main(String[] args) { 
         
 
        int[][] arr1 = { {1, 2}, {3, 4} }; 
        int[][] arr2 = { {1, 2}, {3, 4} }; 
        int[][] arr3 = { {5, 6}, {7, 8} }; 
 
        // Compare arr1 and arr2 
        System.out.println("arr1 equals with arr2: " + Arrays.deepEquals(arr1, arr2));  
 
        // Compare arr2 and arr3  
        System.out.println("arr2 equals with arr3: " + Arrays.deepEquals(arr2, arr3));  
    } 
} 
