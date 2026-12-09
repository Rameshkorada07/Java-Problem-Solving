// import java.util.Scanner;
// class DynamicBinaryTree {

//     //TreeNode structure
//     static class TreeNode {
//         int val;
//         TreeNode left;
//         TreeNode right;

//         TreeNode(int val) {
//             this.val = val;
//             this.left = null;
//             this.right = null;
//         }
//     }

//     TreeNode root; // Root Node

//     //function to insert data into tree dynamically.
//     TreeNode insert(TreeNode root, int val) {
//         //if tree is empty, create root.
//         if(root == null) {
//             return new TreeNode(val);
//         }

//         //insert into left subtree
//         if(root.left == null) {
//             root.left = new TreeNode(val);
//             return root;
//         }

//         //insert into right subtree
//         if(root.right == null) {
//             root.right = new TreeNode(val);
//             return root;
//         }

//         //recursively search for all empty positions
//         insert(root.left, val);
//         return root;
//     }

//     //inorder traversal
//     void inOrder(TreeNode root) {
//         if(root == null) {
//             return;
//         }

//         inOrder(root.left);
//         System.out.print(root.val + " ");
//         inOrder(root.right);
//     }

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         DynamicBinaryTree tree = new DynamicBinaryTree();

//         System.out.println("Enter no. of nodes : ");
//         int n = sc.nextInt();

//         System.out.println("Enter " + n + " nodes : ");

//         for(int i = 0;i<n; i++) {
//             int val = sc.nextInt();
//             tree.root = tree.insert(tree.root, val);
//         }

//         System.out.println("In-Order Traversal : ");
//         tree.inOrder(tree.root);
//         sc.close();
//     }
// }









import java.util.Scanner;

class DynamicBinaryTree {

    // TreeNode structure
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    TreeNode root;

    // Recursively insert node at its level-order position
    TreeNode insert(TreeNode root, int val, int position) {

        // If tree is empty, create root
        if (root == null) {
            return new TreeNode(val);
        }

        // Even position -> go left
        if (position % 2 == 0) {
            root.left = insert(root.left, val, position / 2);
        }

        // Odd position -> go right
        else {
            root.right = insert(root.right, val, position / 2);
        }

        return root;
    }

    // Inorder traversal
    void inOrder(TreeNode root) {

        if (root == null) {
            return;
        }

        inOrder(root.left);

        System.out.print(root.val + " ");

        inOrder(root.right);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        DynamicBinaryTree tree = new DynamicBinaryTree();

        System.out.print("Enter no. of nodes: ");
        int n = sc.nextInt();

        System.out.println("Enter " + n + " nodes:");

        for (int i = 1; i <= n; i++) {

            int val = sc.nextInt();

            tree.root = tree.insert(tree.root, val, i);
        }

        System.out.println("In-Order Traversal:");

        tree.inOrder(tree.root);

        sc.close();
    }
}

