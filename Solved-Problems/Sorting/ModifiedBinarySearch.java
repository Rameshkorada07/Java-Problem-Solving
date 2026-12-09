public class ModifiedBinarySearch {
    public static int search(int arr[], int tar, int s, int e) {

        int mid = s + (e-s)/2;
        if(arr[mid] == tar) {
            return mid;
        }
        //mid on L1
        if(arr[s] <= arr[mid]) {
            if(arr[s] <= tar && tar <= mid) {
                return search(arr, tar, s, mid-1);
            } else {
                return search(arr, tar, mid+1, e);
            }
        }
        //mid on L2
        else {
            if(arr[mid] <= tar && tar <= e) {
                return search(arr, tar, mid+1, e);
            } else {
                return search(arr, tar, s, mid-1);
            }
        }
    }
    public static void main(String[] args) {
        int arr[] = {4,5,6,0,1,2};
        int target = 0;
        int index = search(arr,target,0,arr.length-1);
        System.err.println(index);
    }
}
