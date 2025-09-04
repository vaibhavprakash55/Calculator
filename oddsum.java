// Print sum of all odd number from 1 to n

import java.util.Scanner;

public class oddsum {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        System.out.print("Enter number n here: ");
        int n = in.nextInt();

        int num = 1;
        int sum = 0;
        while(num<=n){
            if(num % 2 != 0 ){
                sum = sum + num;
            }
            num++;
        }
        System.out.println("Sum of all odd number from 1 to " + n + "is: " +sum);
        
    }
    
}
