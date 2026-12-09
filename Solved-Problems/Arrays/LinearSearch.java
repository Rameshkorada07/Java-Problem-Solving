public class LinearSearch {
    public static int linearSearch(int nums[],int key) {
        for(int i=0; i< nums.length;i++) {
            if(nums[i] == key) {
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int nums[] = {22,11,45,67,89,90,12,34,56,78};
        int key = 90;
        int result = linearSearch(nums,key);
        if(result != -1) {
            System.out.println("Element " + key + " found at index " + result);
        } else {
            System.out.println("Element " + key + " not found in the array.");  
        }
    }
}
