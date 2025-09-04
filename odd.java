// Print all odd number 

import java.util.Scanner;

public class odd {
    public static void main(String[] args) {
        
        Scanner in = new Scanner(System.in);

        System.out.println("Enter number n: ");
        int n = in.nextInt();

        int num = 1;
        while(num <= n){
            System.out.println(num);
            num = num+2;
        }
    }
    
}
