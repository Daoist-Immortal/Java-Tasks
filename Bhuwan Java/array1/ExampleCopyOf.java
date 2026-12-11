package array1;
import java.util.Arrays; 
 
public class ExampleCopyOf { 
     
  public static void main(String[] args)  
  { 
        int[] a1 = {1, 2, 3, 4, 5}; 
 
        // copy the array to a new array with the same length 
        int[] a2 = Arrays.copyOf(a1, a1.length); 
 
        System.out.println("Original Array: " + Arrays.toString(a1)); 
        System.out.println("Copied Array: " + Arrays.toString(a2)); 
    } 
} 
