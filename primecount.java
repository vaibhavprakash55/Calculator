// Write a Java program to count and display the total number of prime numbers between 1 
// and 1000.

public class primecount {
    public static void main(String[] args) {
         int count = 0;  // total prime numbers counter

        System.out.println("Prime numbers between 1 and 1000 are: ");

        for (int num = 2; num <= 1000; num++) {
            boolean isPrime = true;

            // check divisibility
            for (int i = 2; i * i <= num; i++) {
                if (num % i == 0) {
                    isPrime = false; // not prime
                    break;
                }
            }

            if (isPrime) {
                System.out.print(num + " ");
                count++;
            }
        }

        System.out.println("\nTotal prime numbers between 1 and 1000 = " + count);
    }
}
        
   
