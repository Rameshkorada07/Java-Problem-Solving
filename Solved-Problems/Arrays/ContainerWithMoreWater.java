public class ContainerWithMoreWater {
    // Brute Force Approach (using pair method)
    public static int maxStoredWater(int heights[]) {
        int maxwater = 0;
        for(int i =0;i<heights.length;i++) {
            for(int j=0;j<heights.length;j++) {
                int ht = Math.min(heights[i], heights[j]);
                int wt = j-i;
                int currentwater = ht * wt;
                maxwater = Math.max(maxwater, currentwater);
            }
        }
        return maxwater;
    }

    // Optimal Approach (using two pointer method)
    public static int maxStoredWaterOptimal(int heights[]) {
        int maxwater = 0;
        int lp = 0;
        int rp = heights.length-1;
        while(lp < rp) {
            int ht = Math.min(heights[lp], heights[rp]);
            int wt = rp - lp;
            int currentwater = ht * wt;
            maxwater = Math.max(maxwater,currentwater);
            if(heights[lp] < heights[rp]) {
                lp++;
            } else {
                rp--;
            }
        }
        return maxwater;
    }
    public static void main(String[] args) {
        int heights[] = {1,8,6,2,5,4,8,3,7};
        System.out.println(maxStoredWater(heights));
        System.out.println(maxStoredWaterOptimal(heights));
    }
}
