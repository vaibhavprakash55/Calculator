// Print area of triangle

import java.util.Scanner;
public class areatriangle {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.print("Enter Length of tiangle: ");
        int l = in.nextInt();
        System.out.print("Enter breadth of triangle: ");
        int b = in.nextInt();

       double area = 0.5*(l*b);

       System.out.println("Area of triangle = " + area);
        
    }
    
}
