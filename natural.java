import java.util.Scanner;
public class natural {
    public static void main(String[] args) {
        
        Scanner in = new Scanner(System.in);

        System.out.print("Enter the value of n: ");
        int n = in.nextInt();
        
        int num = 1;
        while(num <= n){
            System.out.println(num);
            num = num+1;
        }
    }
    
}
