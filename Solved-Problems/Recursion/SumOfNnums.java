public class SumOfNnums {
    public static int calSum(int n) {
        if(n == 1) {
            return 1;
        }
        int sm = n + calSum(n-1);
        return sm;
    }
    public static void main(String[] args) {
        int n = 10;
        int sum = calSum(n);
        System.out.println(sum);
    }
}
