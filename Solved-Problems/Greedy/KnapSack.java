import java.util.*;
public class KnapSack {
    public static void main(String[] args) {
        int val[] = {60,100,120};
        int weights[] = {10,20,30};
        int W = 50;

        double ratios[][] = new double[val.length][2];
        for(int i=0;i<val.length;i++) {
            ratios[i][0] = i;
            ratios[i][1] = val[i]/(double)weights[i];
        }

        Arrays.sort(ratios, Comparator.comparingDouble(o -> o[1]));

        int capacity = W;
        int finalVal = 0;
        for(int i= ratios.length-1;i>=0;i--) {
            int idx = (int)ratios[i][0];
            if(capacity >= weights[idx]) {
                finalVal += val[idx];
                capacity -= weights[idx];
            } else {
                finalVal += (ratios[i][1] * capacity);
                capacity = 0;
                break;
            }
        }
        System.out.println("Final Value :" + finalVal);
    }
}
