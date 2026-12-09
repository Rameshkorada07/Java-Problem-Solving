import java.util.Scanner;
public class PrimeOptimized {
    public static boolean isprime(int n) {
        if(n == 2) {
            return true;
        }
        for(int i=2;i<= Math.sqrt(n);i++) {
            if(n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        boolean result = isprime(num);
        if(result) {
            System.out.println(num + " is a prime number.");
        } else {
            System.out.println(num + " is not a prime number.");
        }
        sc.close();
    }
}
