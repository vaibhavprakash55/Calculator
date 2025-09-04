import java.util.Scanner;

public class swap {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter value of a: ");
        int a = in.nextInt();
        System.out.print("Enter value of b: ");
        int b = in.nextInt();

        int temp = a;
        a = b;
        b = temp;

        System.out.println("Value of a after swapping: "+a);
        System.out.println("Value of b after swapping: "+b);
    }
    
}
