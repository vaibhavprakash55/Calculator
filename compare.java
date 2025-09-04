// Write a Java program to find the largest of three numbers entered by the user. 
// Input Format: 
// • Three integers: a, b, c 
// Output Format: 
// • A single integer (largest number) 
// Constraints: 
// • -10^6 ≤ a, b, c ≤ 10^6 
// Function Signature: 
// public static int findLargest(int a, int b, int c) 
// Example: 
// Input: 
// 5 
// 9 
// 2 
 
// Output: 
// 9 
// Approach: 
// 1. Use if-else conditions OR Math.max() 
// 2. Compare values step by step

import java.util.Scanner;
public class compare {
    public static void main(String[] args) {
        
        Scanner in = new Scanner(System.in);

        System.out.print("Enter number here (A): ");
        int a = in.nextInt();
        System.out.print("Enter number here (B): ");
        int b = in.nextInt();
        System.out.print("Enter number here (C): ");
        int c = in.nextInt();

        if(a >= b && a >= c){
            System.out.println("A is maximum");
        } else if(b >= a && b >= c){
            System.out.println("B is maximum");
        } else {
            System.out.println("C is maximum");
        }
    }
}
