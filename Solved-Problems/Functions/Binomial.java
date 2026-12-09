import java.util.*;
class Binomial {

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
        System.out.print("Enter n value : ");
        int n = sc.nextInt();
        System.out.print("Enter r value :");
        int r = sc.nextInt();

        int n_fact = factorial(n);
        int r_fact = factorial(r);
        int n_r_fact = factorial(n-r);
        int binomialCoefficient = n_fact / (r_fact * n_r_fact);
        System.out.println("The Bimomial coefficient C(" + n + ", " + r + ") is : " + binomialCoefficient);
        sc.close(); 
    }
} 
