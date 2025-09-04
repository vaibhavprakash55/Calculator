// Write a program to calculate the final grade of a student based on the marks entered in 
// three subjects. Use the following grading scale: 
// Average >= 90: Grade A 
// Average >= 75: Grade B 
// Average >= 50: Grade C 
// Otherwise: Grade F

import java.util.Scanner;
public class garde {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter number here: ");
        int num = in.nextInt();

        if(num>=90){
            System.out.print("Grade A");
        }else if(num>=75){
            System.out.print("Grade B");
        }else if(num>=50){
            System.out.print("Grade C");
        }else{
            System.out.print("Grade F");
        }
        
    }
}
