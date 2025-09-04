// Print sum of first and last digit 

import java.util.Scanner;

public class sumdigit {
    public static void main(String[] args) {
        
        Scanner in = new Scanner(System.in);
        System.out.println("Enter number n here: ");
        int n = in.nextInt();
        
        int lastdigit = n % 10;
        int sum = 0;

        int firstdigit = n;
        while(firstdigit >= 10) {
            firstdigit = firstdigit / 10;
        }

        sum = sum + firstdigit + lastdigit;

        System.out.println("First digit = " + firstdigit);
        System.out.println("Last digit = " + lastdigit);
        System.out.println("Sum of first and last digit is: " +sum);
    }
        
}

    

