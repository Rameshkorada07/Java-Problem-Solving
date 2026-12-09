public class FirstOccurance {
    public static int firstOccurance(int arr[], int key, int i) {
        if(i == arr.length) {
            return -1;
        }
        if(arr[i] == key) {
            return i;
        }
        return firstOccurance(arr, key, i+1);
    }
    public static void main(String[] args) {
        int arr[] = {3,5,7,2,3,6,2,0};
        int key =2 ;
        int index = firstOccurance(arr,key,0);
        System.out.println(index);
     }
}
