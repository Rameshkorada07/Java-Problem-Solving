import java.util.Scanner;
public class MinMax {
    static class Pair {
        int min;
        int max;
    }

    public static Pair getMinMax(int arr[], int low, int high) {
        Pair minmax = new Pair();
        Pair mml = new Pair();
        Pair mmr = new Pair();
        int mid;

        if(high == low) {
            minmax.min = arr[low];
            minmax.max = arr[low];
            return minmax;
        }

        if(high == low+1) {
            if(arr[low] < arr[high]) {
                minmax.min = arr[low];
                minmax.max = arr[high];
            } else {
                minmax.min = arr[high];
                minmax.max = arr[low];
            }
            return minmax;
        }

        mid = (low + high) / 2;
        mml = getMinMax(arr, low, mid);
        mmr = getMinMax(arr, mid+1, high);

        minmax.min = (mml.min < mmr.min)? mml.min : mmr.min;
        minmax.max = (mml.max > mmr.max)? mml.max : mmr.max;

        return minmax;

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];

        for(int i=0;i<arr.length;i++) {
            arr[i] = sc.nextInt();
        }

        Pair minmax = getMinMax(arr,0,arr.length-1);
        System.out.println("Min : " + minmax.min);
        System.out.println("Max : " + minmax.max);
        sc.close();
    }
}
