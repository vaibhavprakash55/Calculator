//  Write a program to calculate the sum of all integers between 10 and 950 that are divisible 
// by both 6 and 9.

import java.util.Scanner;

public class Sumdivisible {
    public static void main(String[] args) {
        
        // Scanner in = new Scanner(System.in);

        // System.out.print("Enter number here: ");
        // int n = in.nextInt();

        int sum = 0;

        for(int i = 10; i<=950; i++ ){
            if(i%18==0){
                sum+=i;
            }
        System.out.println("Sum of number divisible by 6 and 9 is" +sum);
        }


        
    }
    
}
