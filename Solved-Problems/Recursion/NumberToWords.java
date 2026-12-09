//You are given a number (eg - 2019), convert it into a String of english like
//"two zero one nine". Use a recursive function to solve this problem.
//NOTE - The digits of the number will only be in the range 0-9 and the last digit of a number can't be 0.

public class NumberToWords {
    static String digits[] = {"Zero", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine"};
    public static void wordConversion(int num) {
        if(num == 0) {
            return;
        }
        
        int lastDigit = num % 10;
        wordConversion(num/10);
        System.out.print(digits[lastDigit] + " ");
    }
    public static void main(String[] args) {
        int num = 2004;
        wordConversion(num);
    }
}
