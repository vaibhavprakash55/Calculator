
import java.util.Scanner;
public class factorial{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = in.nextInt();

        int fact = 1;
        if(n<0){
            System.out.print("Factorial not defined for negative integars");
        }else if(n==0){
            System.out.print("The factorial of 0 is 1");
        }else{
            for(int i = 1; i<=n; i++){
                fact = fact*i;
            }
        }
        System.out.println("Factorial of " + n+ "is: "+fact);
    }
    
}
