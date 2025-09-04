// Print sum of all natural number from 1 to n

import java.util.Scanner;
public class SumNat {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.print("Enter number n: ");
        int n = in.nextInt();

        int num = 1;
        int sum = 0;
        while(num<=n){
            sum = sum + num;
            num++;
        }
        System.out.println("Sum of natural no from 1 to " + n + " is: " +sum);

        
    }
    
}
