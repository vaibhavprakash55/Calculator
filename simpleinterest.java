// Print Simple Intrest

import java.util.Scanner;
public class simpleinterest {
    public static void main(String[] args) {
        
        Scanner in = new Scanner(System.in);

        System.out.print("Enter Principle Amount: ");
        int p = in.nextInt();

        System.out.print("Enter Rate Amount: ");
        int r = in.nextInt();

        System.out.print("Enter Time: ");
        int t = in.nextInt();

        double SI = p*r*t;

        System.out.println("The Simple Interest is: "+SI);
    }
    
}
