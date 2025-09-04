// Problem Description: 
// Write a Java program that takes two integers and performs the four basic arithmetic operations. 
// Input Format: 
// • First line: Integer a 
// • Second line: Integer b 
// Output Format: 
// • Four lines showing sum, difference, product, and quotient. 
// Constraints: 
// • -10^4 ≤ a, b ≤ 10^4 
// • Division by zero should be handled with an error message. 
// Function Signature: 
// public static void performOperations(int a, int b) 
// Example: 
// Input: 
// 10 
// 5 
// Output: 
// Sum: 15 
// Difference: 5 
// Product: 50 
// Quotient: 2 
// Approach: 
// 1. Use +, -, *, / operators 
// 2. Use if condition to check division by zero 


import java.util.Scanner;
public class calculator {
    public static void performOperations(int a, int b) {
        // Sum
        System.out.println("Sum: " + (a + b));

        // Difference
        System.out.println("Difference: " + (a - b));

        // Product
        System.out.println("Product: " + (a * b));

        // Quotient (check division by zero)
        if (b != 0) {
            System.out.println("Quotient: " + (a / b));
        } else {
            System.out.println("Error: Division by zero not allowed");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("Enter Second number: ");
        int b = sc.nextInt();

        // Call function
        performOperations(a, b);
    }
}