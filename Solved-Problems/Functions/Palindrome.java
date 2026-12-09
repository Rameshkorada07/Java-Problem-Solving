import java.util.*;
public class Palindrome {
    public static int palindrome(int num) {
        int rev = 0;
        while(num > 0) {
            int lastnum = num % 10;
            rev = rev * 10 + lastnum;
            num = num / 10;
        }
        return rev;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num = sc.nextInt();
        int reverse = palindrome(num);
        
        if(num == reverse) {
            System.out.println(num + " is a palindrome");
        } else {
            System.out.println(num + " is not a palindrome");
        }
        sc.close();
    }
}
