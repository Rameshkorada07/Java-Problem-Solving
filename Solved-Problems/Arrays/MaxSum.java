public class MaxSum {
    public static int maxSum(int[] arr, int k) {
        int left = 0;
        int sum = 0;
        int ans = Integer.MIN_VALUE;

        for(int right=0;right<arr.length;right++) {
            sum += arr[right];

            if(right-left + 1 == k) {
                ans = Math.max(ans, sum);
                sum = arr[left];
                left++;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int arr[] = {2,3,1,2,5};
        int ans = maxSum(arr,3);
        System.out.println(ans);
    }
}