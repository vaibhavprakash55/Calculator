// Print all natural number in reverse from n to 1

import java.util.Scanner;
public class reversenat {
    public static void main(String[] args) {
        
        Scanner in = new Scanner(System.in);
        
        System.out.print("Enter value of n:");
        int n = in.nextInt();

        int num = n;
        while(num>=1){
            System.out.println(num);
            num = num-1;
        }
    }
    
}
