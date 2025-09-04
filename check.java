// Check number is +ve, -ve or zero

import java.util.Scanner;
public class check {
    public static void main(String[] args) {
        
        Scanner in = new Scanner(System.in);

        System.out.print("Enter number: ");
        int n =in.nextInt();

        if(n>0){
            System.out.print("Number is positive");
        }else if(n<0){
            System.out.print("Number is negative");
        }else{
            System.out.print("Number is zero");
        }
        // System.out.println(n);  // isko likhne se statement ke saath saath number bhi print ho jaa rha
    }
    
    
}
