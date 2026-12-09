public class PairSum {
    // Brute Force Approach (using pair method)
    public static boolean findPair(int arr[], int target) {
        for(int i=0;i<arr.length;i++) {
            for(int j=i+1;j<arr.length;j++) {
                if(arr[i] + arr[j] == target) {
                    System.out.println("Pair found at index " + i + " and " + j);
                    return true;
                }
            }
        }
        return false;
    }

    // Optimal Approach (using two pointer and binary search method)
    public static boolean findPairOptimal(int arr[], int target) {
        int lp=0;
        int rp=arr.length-1;
        while(lp < rp) {
            if(arr[lp] + arr[rp] == target) {
                System.out.println("Pair found at index " + lp + " and " + rp);
                return true;
            } else if(arr[lp] + arr[rp] < target) {
                lp++;
            } else {
                rp--;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int arr[] = {2,3,1,5,6,7,4};
        int target = 50;
        System.out.println(findPair(arr,target));
         System.out.println(findPairOptimal(arr,target));

    }
}
