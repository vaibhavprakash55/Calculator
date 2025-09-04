//  First and last digit of a number

import java.util.Scanner;

public class digit {
    public static void main(String[] args) {
        
        Scanner in = new Scanner(System.in);
        System.out.println("Enter number n here: ");
        int n = in.nextInt();
        
        int lastdigit = n % 10;
        

        int firstdigit = n;
        while(firstdigit >= 10) {
            firstdigit = firstdigit / 10;
        }

       

        System.out.println("First digit = " + firstdigit);
        System.out.println("Last digit = " + lastdigit);
        
    }
        
}
