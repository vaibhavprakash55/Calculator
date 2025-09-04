// Print multiplication of table

import java.util.Scanner;

public class multiplication {
    public static void main(String[] args) {
        
        Scanner in = new Scanner(System.in);

        System.out.print("Enter number n: ");
        int n = in.nextInt();

        int num = 1;
        while(num<=10){
            System.out.println(n + " x " + num + " = " + (num*n));
            num++;

        }
            
        }
    }
    

