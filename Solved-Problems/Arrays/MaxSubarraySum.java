public class MaxSubarraySum {
    public static void maxSubArraySum(int arr[]) {
        int maxSum = Integer.MIN_VALUE;
        int currSum = 0;
        for(int i=0;i<=arr.length-1;i++) {
            for(int j=i;j<=arr.length-1;j++) {
                currSum = 0;
                for(int k=i; k<=j;k++) {
                    currSum += arr[k];
                }
                if(currSum > maxSum) {
                    maxSum = currSum;
                }
            }
        }
        System.out.println("Maximum Subarray Sum: " + maxSum);
    }
    public static void  main(String[] args) {
        int arr[] = {2, -1, 3, 4, -2, 1};
        maxSubArraySum(arr);
    }
}
