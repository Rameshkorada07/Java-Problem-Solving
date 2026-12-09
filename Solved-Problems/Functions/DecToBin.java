import java.util.*;
public class DecToBin {
     public static void decToBim(int decNum) {
        int myDec = decNum;
        int pow = 0;
        int binNum = 0;

        while(decNum > 0) {
            int rem = decNum % 2;
            binNum = binNum + (rem * (int)Math.pow(10,pow));
            pow++;
            decNum = decNum / 2;
        }
        System.out.println("Binary of " + myDec + " is : " + binNum);
     }

     public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any number : ");
        int decNum = sc.nextInt();
        decToBim(decNum);
        sc.close();
     }
}
