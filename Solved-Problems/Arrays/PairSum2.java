public class PairSum2 {
    public static boolean findpair(int arr[], int target) {
        int bp = -1;
        int n = arr.length;
        //breaking point.
        for(int i=0;i<n;i++) {
            if(arr[i] > arr[i+1]) {
                bp = i;
                break;
            }
        }
        int lp = bp+1;
        int rp= bp;
        while(lp != rp) {
            //case:1
        if(arr[lp] + arr[rp] == target) {
            System.out.println("Pair found at index " + lp + " and " + rp);
            return true;
        }
        //case:2
        else if(arr[lp] + arr[rp] < target) {
            lp = (lp+1) % n;
        } else {
            rp = (n+rp-1) % n;
        }
        }
        

        return false;
    }
    public static void main(String[] args) {
        int arr[] = {11,15,6,8,9,10};
        int target = 17;
        System.out.println(findpair(arr,target));
    }
}
