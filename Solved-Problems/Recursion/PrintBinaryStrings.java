// print all binary strings of length n with no two consecutive 1's
public class PrintBinaryStrings {
    public static void printBinaryStrings(int n, int lastDigit, String str) {
        if(n == 0) {
            System.out.println(str);
            return;
        }

        if(lastDigit == 0) {
            printBinaryStrings(n-1, 0, str+"0");
            printBinaryStrings(n-1, 1, str+"1");
        } else {
            printBinaryStrings(n-1, 0, str+"0");;
        }
    }
    public static void main(String[] args) {
        printBinaryStrings(3, 0, "");
    }
}
