// Print all even number b/w 1 to 100 

import java.util.Scanner;

public class even {
    public static void main(String[] args) {
        
        Scanner in  = new Scanner(System.in);

        System.out.println("Enter a number n: ");
        int n = in.nextInt();

        int num = 2;
        while(num <= n){     // agar 100 tk hii print karwana to n ki jagah 100 likh denge
            System.out.println(num);
            num = num+2;
        }

        
        
    }
}
