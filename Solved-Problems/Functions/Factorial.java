import java.util.*;
class Factorial {

    // This function calculates the factorial of a number
    public static int factorial(int n) {
        if(n == 0 || n == 1) {
            return 1;
        } else {
            for(int i = n-1; i>=1;i--) {
                n*=i;
            }
        }
        return n;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to calculate its factorial: ");
        int num = sc.nextInt();
        int result = factorial(num); // Call the factorial function with num as argument
        System.out.println("The factorial of " + num + " is : " + result);
        sc.close();
    }
} 
