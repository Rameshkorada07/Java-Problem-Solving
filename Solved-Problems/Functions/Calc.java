import java.util.*;
class Calc {
    // This function prints "Hello world!" to the console
    // It does not take any parameters and does not return any value
    public static void printHelloWorld() {
        System.out.println("Hello world!");
    }
    // This function takes two integers as input and returns their sum
    // It takes two parameters: a and b, both of type int
    public static int sum(int a, int b) {
        int sum = a + b;
        return sum;
    }
    // This function takes two integers as input and returns their product
    public static int product(int a,int b) {
        int product = a * b;
        return product;
    }

    public static void main(String args[]) {
        printHelloWorld();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        int a = sc.nextInt();
        System.out.print("Enter the second number: ");
        int b = sc.nextInt();
        int result = sum(a,b); // Call the sum function with a and b as arguments
        int product = product(a,b);
        System.out.println("The sum of " + a + " and " + b + " is : "+result);
        System.out.println("The product of " + a + " and " + b + " is : "+product);
        sc.close();
    }
}