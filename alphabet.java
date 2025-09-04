// Print all alphabetsb from a to z
import java.util.Scanner;

public class alphabet {
    public static void main(String[] args) {

       Scanner in = new Scanner(System.in);
       
        System.out.print("Enter start letter: ");
        char ch = in.next().toLowerCase().charAt(0);  // normalize to lowercase

        while (ch <= 'z') {
            System.out.println(ch);
            ch++;
        }
        in.close();
    }
}