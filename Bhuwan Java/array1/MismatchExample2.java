package array1;

import java.util.Arrays; 
 
public class MismatchExample2{ 
    public static void main(String[] args) { 
        String[] array1 = {"apple", "banana", "cherry"}; 
        String[] array2 = {"apple", "berry", "cherry"}; 
 
        int mismatchIndex = Arrays.mismatch(array1, array2); 
        System.out.println("Mismatch index: " + mismatchIndex); 
    } 
} 
