import java.util.*;
public class BinToDec {
    public static void binToDec(int binNum) {
        int myNum = binNum;
        int pow = 0;
        int decNum = 0;
        while(binNum > 0) {
            int lastNum = binNum % 10;
            decNum = decNum + (lastNum * (int)Math.pow(2,pow));
            pow++;
            binNum = binNum / 10;
        }
        System.out.println("Decimal of " + myNum + " is : " + decNum);
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in); 
        System.out.print("Enter a Binary number : ");
        int binNum = sc.nextInt();
        binToDec(binNum);
        sc.close();
    }
    
}
