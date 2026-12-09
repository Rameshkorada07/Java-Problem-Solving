//Diameter of a tree : no. of nodes in the longest path between two leaves.
// Time complexity : O(n^2) : cuz for every node we are calculating height and diameter
public class DiameterOfTree {

    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    public static class BinaryTree {
        static int idx = -1;

        public static Node buildTree(int nodes[]) {
            idx++;

            if(nodes[idx] == -1) {
                return null;
            }

            Node newNode = new Node(nodes[idx]);
            newNode.left = buildTree(nodes);
            newNode.right = buildTree(nodes);

            return newNode;
        }

        public static int height(Node root) {
            if(root == null) {
                return 0;
            }

            int lh = height(root.left);
            int rh = height(root.right);

            return Math.max(lh, rh) + 1;
        }

        //Approach 1 : O(n^2)
        public static int diameter(Node root) {
            if(root == null) {
                return 0;
            }

            int leftDiam = diameter(root.left);
            int leftHt = height(root.left);
            int rightDiam = diameter(root.right);
            int rightHt = height(root.right);

            int selfDiam = leftHt + rightHt + 1;

            return Math.max(selfDiam, Math.max(leftDiam, rightDiam));
        }

        //Approach 2 : O(n)
        static class Info {
            int diam;
            int ht;

            public Info(int diam, int ht) {
                this.diam = diam;
                this.ht = ht;
            }
        }

        public static Info diameter2(Node root) {
            if(root == null) {
                return new Info(0,0);
            }

            Info leftInfo = diameter2(root.left);
            Info rightInfo = diameter2(root.right);

            int diam = Math.max(Math.max(leftInfo.diam, rightInfo.diam), leftInfo.ht + rightInfo.ht + 1);
            int ht = Math.max(leftInfo.ht, rightInfo.ht) + 1;

            return new Info(diam, ht);
        }
    
    }
    public static void main(String[] args) {
        int nodes[] = {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, -1};


        Node root = BinaryTree.buildTree(nodes);

        System.out.println(root.data);

        System.out.println("Diameter of the tree (approach 1) : " + BinaryTree.diameter(root));

        System.out.println("Diameter of the tree (approach 2) : " + BinaryTree.diameter2(root).diam);

        System.out.println("Height of the tree : " + BinaryTree.diameter2(root).ht);
    }
}
