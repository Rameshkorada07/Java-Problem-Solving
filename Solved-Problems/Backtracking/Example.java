class Example {
    public static void backtracking(int arr[], int i, int val) {
        //base case
        if(i == arr.length) {
            printArr(arr);
            return;
        }
        //recursion
        arr[i] = i+1;
        backtracking(arr, i+1, val);
        arr[i] -= val;
    }
    public static void printArr(int arr[]) {
        for(int i=0; i<arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int arr[] = new int[5];
        backtracking(arr,0,2);
        printArr(arr);
    }
}