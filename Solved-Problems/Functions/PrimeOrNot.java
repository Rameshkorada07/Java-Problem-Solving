import java.util.*;
public class PrimeOrNot {

    public static boolean isPrime(int n) {
        if(n == 2) {
            return true; // 2 is prime
        }
        boolean isPrime = true; // Assume n is prime
         for(int i=2; i<n-1; i++) {
            if(n % i == 0) {
                isPrime = false; // n is divisible by i, so it's not prime
                break; // No need to check further
            }
         }
         return isPrime; // Return the result
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num = sc.nextInt();
        boolean result = isPrime(num);
        if(result) {
            System.out.println(num + " is a prime number.");
        } else {
            System.out.println(num + " is not a prime number.");
        }
        sc.close();
    }
}
