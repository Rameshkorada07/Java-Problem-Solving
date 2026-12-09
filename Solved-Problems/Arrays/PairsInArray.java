public class PairsInArray {
    public static void pairsInArray(int nums[] ) {
        int tp=0;
        for(int i=0;i<=nums.length-1;i++) {
            int curr = nums[i];
            for(int j=i+1;j<=nums.length-1;j++) {
                System.out.print("(" + curr + "," +nums[j] + ")");
                tp++;
            }
            System.out.println();
        }
        System.out.println("Total number of pairs in the array is : " + tp);
    }
    public static void main(String[] args) {
        int nums[] = {6, 3, 5, 2, 4};
        pairsInArray(nums);
    }
}
