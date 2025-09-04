// Problem Description: 
// Write a Java program to take a user’s name and age as input and print them in a single formatted sentence. 
// Input Format: 
// • First line: String name 
// • Second line: Integer age 
// Output Format: 
// • A single line in the format: "Hello <name>, you are <age> years old." 
// Constraints: 
// • 1 ≤ age ≤ 120 
// • Name length ≤ 50 characters 
// Function Signature: 
// public static void displayUserInfo(String name, int age) 
// Example: 
// Input: 
// Amit 
// 25 
// Output: 
// Hello Amit, you are 25 years old. 
// Explanation: 
// • Read input from Scanner 
// • Use System.out.printf or string concatenation for output 
// Approach: 
// 1. Import java.util.Scanner 
// 2. Read the inputs 
// 3. Display formatted output using System.out.println

import java.util.Scanner;
public class input {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter Name: ");
        String name = sc.nextLine();

        System.out.println("Enter age: ");
        int age = sc.nextInt();

        System.out.println("Hello "+name +"  You are " +age +" year old");
        
    }
    
}
