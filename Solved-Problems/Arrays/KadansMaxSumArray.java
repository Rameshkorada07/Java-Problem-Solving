public class KadansMaxSumArray {
    public static void kadans(int arr[]) {
        int ms = Integer.MIN_VALUE;
        int cs = 0;
        for(int i=0; i<arr.length;i++) {
            cs += arr[i];
            if(cs < 0) {
                cs = 0;
            }
            ms = Math.max(cs,ms);
        }
        System.out.println("Maximum Subarray Sum using Kadane's Algorithm: " + ms);
    }
    public static void main(String[] args) {
        int arr[] = {2, -1, 3, 4, -2, 1};
        kadans(arr);
    }
}
