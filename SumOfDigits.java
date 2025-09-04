// Print sum of digits of number 

import java.util.Scanner;

public class SumOfDigits {
    public static void main(String[] args) {
        
        Scanner in = new Scanner(System.in);
        System.out.print("Enter number n: ");
        int n = in.nextInt();
        
        int sum = 0;
        int digit;

        // Loop to calculate sum of digits
        while(n > 0) {
            digit = n % 10;      // last digit nikalo
            sum = sum + digit;   // sum me add karo
            n = n / 10;          // last digit hatao
        }

        System.out.println("Sum of digits = " + sum);
    }
}
