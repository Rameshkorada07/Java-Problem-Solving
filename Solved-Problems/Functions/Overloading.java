import java.util.*;
public class Overloading {
    //func take two integers and return their sum
    public static int sum(int a, int b) {
        return a+b;
    }
    //func take three integers and return their sum
    public static int sum(int a, int b, int c) {
        return a+b+c;
    }
    //func take two doubles and return their sum
    public static double sum(double a, double b) {
        return a+b;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter firsy number :");
        int a = sc.nextInt();
        System.out.print("Enter second number :");
        int b = sc.nextInt();
        System.out.print("Enter third number :");
        int c = sc.nextInt();
        System.out.print("Enter first double :");
        double d = sc.nextDouble();
        System.out.print("Enter second double :");
        double e = sc.nextDouble();

        // Call the sum function with two integers
        int sumInt = sum(a,b);
        System.out.println("Sum of two integers: " + sumInt);

        // Call the sum function with three integers
        int sumThreeInt = sum(a,b,c);
        System.out.println("Sum of three integers : " + sumThreeInt);

        // Call the sum function with two doubles
        double sumDouble = sum(d,e);
        System.out.println("Sum of two doubles : " + sumDouble);
        sc.close();
    }
}
