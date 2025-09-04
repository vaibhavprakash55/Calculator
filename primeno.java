import java.util.Scanner;
public class primeno {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = in.nextInt();
        if (n <= 1) {
            System.out.println("Not Prime");
        } else {
            for (int i = 2; i <= Math.sqrt(n); i++) {
                if (n % i == 0) {
                    System.out.println("Not Prime");
           
        }
    }
    System.out.println("Prime");
    
}
    }
    
}
