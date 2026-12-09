// For a given integer array of size N. You have to find all the occurrences (indices) of a given element (Key) and print them. 
//Use a recursive function to solve this problem.
public class FindAllOccurances {
    public static void findAllOccurances(int arr[], int key, int i) {
        if(i == arr.length) {
            return;
        }
        if(arr[i] == key) {
            System.out.print(i+" ");
        }
        findAllOccurances(arr, key, i+1);;
    }
    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 2, 4, 2, 5};
        int key =5;
        findAllOccurances(arr,key,0);
    }
}
