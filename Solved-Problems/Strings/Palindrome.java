import java.util.Scanner;
class Palindrome {
    public static boolean isPalindrome(String str) {
        for(int i=0;i<str.length()/2;i++) {
            if(str.charAt(i) != str.charAt(str.length()-1-i)) {
                return false;
            }
        }
        return true;
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();
        System.out.println(isPalindrome(str) ? "The string is a palindrome." : "The string is not a palindrome.");
        sc.close();
    }
}

