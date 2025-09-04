// Problem Description: 
// Write a Java program to check whether a given number is even or odd. 
// Input Format: 
// • Integer n 
// Output Format: 
// • "Even" if the number is even 
// • "Odd" if the number is odd 
// Constraints: 
// • -10^6 ≤ n ≤ 10^6 
// Function Signature: 
// public static String checkEvenOdd(int n) 
// Example: 
// Input: 
// 7 
// Output: 
// Odd 
// Approach: 
// 1. Use modulus operator % 
// 2. If n % 2 == 0, return "Even", else "Odd" 

import java.util.Scanner;
public class checkevenodd {
    public static void main(String[] args) {
        Scanner in =new Scanner(System.in);

        System.out.print("Enter number here: ");
        int n = in.nextInt();

        if(n%2==0){
            System.out.println("Even");
        }else{
            System.out.println("Odd");
        }
        
    }
    
}
