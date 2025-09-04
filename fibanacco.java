// Fibanacoo series upto N

import java.util.Scanner;
public class fibanacco {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        System.out.print("Enter number here: ");
        int n = in.nextInt();
        int a = 0;
        int b = 1;
        int sum = a+b;
        System.out.print("Fibanaaco Seires: " +a + " " +b);
        for(int i = 2; i<n; i++){
            int c = a+b;
            System.out.print(" "+c);

            a = b;
            b = c;
        }
         
        System.out.println("Sum of Fibonacci till n "+n+"terms is "+sum);
    }
    
}
