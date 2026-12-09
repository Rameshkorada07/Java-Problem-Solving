    import java.util.Scanner;
public class QuickSort {
    public static void quickSort(int arr[],int s,int e) {
        if(s >= e) {
            return;
        }
        int pivot = partition(arr,s,e);
        quickSort(arr, s, pivot-1);
        quickSort(arr, pivot+1, e);
    }

    public static int partition(int arr[],int s, int e) {
        int pivot = e;
        int i = s-1;
        for(int j=s;j<e;j++) {
            if(arr[j] <= arr[pivot]) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        i++;
        int temp = arr[pivot];
        arr[e] = arr[i];
        arr[i] = temp;

        return i;
    }
  
    public static void printArray(int arr[]) {
        for(int i=0;i<arr.length;i++) {
            System.out.print(arr[i] + " ");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int ary[] = new int[n];
        for(int i=0;i<ary.length;i++) {
            ary[i] = sc.nextInt();
        }
        quickSort(ary,0,ary.length-1);
        printArray(ary);
        sc.close();
    }
}


