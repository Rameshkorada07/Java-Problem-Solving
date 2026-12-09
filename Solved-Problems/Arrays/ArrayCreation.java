class ArrayCreation {
    public static void update(int marks[]) {
        for(int i=0;i<marks.length;i++) {
            marks[i] += 10; // Increment each element by 10
        }
    }
    public static void main(String args[]) {
        int marks[] = new int[5];
        int nums[] = {10,20,30};
        String fruits[] = {"Apple", "Banana", "Cherry"};

        // Displaying the contents of the arrays
        System.out.println("Marks array:");
        for (int i = 0; i < marks.length; i++) {
            System.out.println("marks[" + i + "] = " + marks[i]);
        }
        System.out.println("\nNums array:");
        for (int i = 0; i < nums.length; i++) {
            System.out.println("nums[" + i + "] = " + nums[i]);
        }
        System.out.println("\nFruits array:");
        for (int i = 0; i < fruits.length; i++) {
            System.out.println("fruits[" + i + "] = " + fruits[i]);
        }
        update(nums);
        System.out.println("\nUpdated Nums array:");
        for (int i = 0; i < nums.length; i++) {
            System.out.println("marks[" + i + "] = " + nums[i]);
        }
    }
}