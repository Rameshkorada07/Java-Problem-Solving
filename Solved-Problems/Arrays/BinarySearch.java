// public class BinarySearch {
//     public static int binarySearch(int nums[],int key) {
//         int start = 0;
//         int end = nums.length - 1;
//         while(start <= end) {
//             int mid = start + (end - start) / 2;
//             if(nums[mid] == key) {
//                 return mid;
//             }
//             if(nums[mid] < key) {
//                 start = mid + 1;
//             }
//             if(nums[mid] > key) {
//                 end = mid - 1;
//             }
//         }
//         return -1;
//     } 
//     public static void main(String[] args) {
//         int[] nums = {1, 3, 5, 7, 9, 11, 12, 13, 15};
//         int key = 13;
//         int result = binarySearch(nums,key);
//         if(result != -1) {
//             System.out.println("Element " + key + " found at index " + result);
//         } else {
//             System.out.println("Element " + key + " not found in the array");
//         }
//     }
// }

import java.util.Scanner;

class BinarySearch {
  public static int binarySearch(int arr[], int key) {
    int start = 0;
    int end = arr.length-1;
    while(start <= end) {
      int mid = start + (end - start) /2;
      if(arr[mid] == key) {
        return mid;
      }
      if(arr[mid] > key) {
        end = mid-1;
      }
      if(arr[mid] < key) {
        start = mid+1;
      }
    }
    return -1;
  }
  
  public static void printArray(int[] arr) {
    for(int i=0;i<arr.length;i++) {
      System.out.print(arr[i] + " ");
    }
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter array size : ");
    int size = sc.nextInt();
    int arr[] = new int[size];
    for(int i=0;i<size;i++) {
      arr[i] = sc.nextInt();
    }
    System.out.print("Enter key: ");
    int key = sc.nextInt();
    int result = binarySearch(arr,key);
    if(result != -1) {
            System.out.println("Element " + key + " found at index " + result);
    } else {
            System.out.println("Element " + key + " not found in the array");
    }
    sc.close();
  }
}
