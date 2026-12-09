class RotateKTimes {
    public static void reverse(int[] arr, int start, int end) {
        while(start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
    public static void rotate(int[] arr, int k) {
       int n = arr.length;
       k = k % arr.length;

       reverse(arr, 0, n-1);
       reverse(arr, 0, k-1);
       reverse(arr, k+1, n-1);
    }
    public static void main(String[] args) {
        int arr[] = {1,3,5,3,6,7,9};
        int k = 3;
        rotate(arr,k);

        for(int i=0;i<arr.length;i++) {
            System.out.print(arr[i] + " ");
        }
    }
}