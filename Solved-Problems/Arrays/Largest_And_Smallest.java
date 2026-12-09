
public class Largest_And_Smallest {
    public static int getLargest(int nums[]) {
        int largest = Integer.MIN_VALUE; 
       for(int i=0;i<nums.length;i++) {
        if(nums[i] > largest) {
            largest = nums[i];
        }
    }
       return largest;
    }
    public static int getSmallest(int nums[]) {
        int smallest = Integer.MAX_VALUE;
        for(int i=0;i<nums.length;i++) {
            if(nums[i] < smallest) {
                smallest = nums[i];
            }
        }
        return smallest;
    }
    public static void main(String[] args) {
        int nums[] = {22,33,44,55,66,77,88,101,11,10};
        int largest = getLargest(nums);
        System.out.println("Largest element in the array is: " + largest);

        int smallest = getSmallest(nums);
        System.out.println("Smallest element in the array is: " + smallest);
    } 
}
