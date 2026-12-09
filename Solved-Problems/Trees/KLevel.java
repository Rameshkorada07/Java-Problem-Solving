public class KLevel {

    public static class Node {
        int data;
        Node left;
        Node right;

        public Node(int data) {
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

        public static void kLevel(Node root, int level, int k) {
            if(root == null) {
                return;
            }

            if(level == k) {
                System.out.print(root.data + " ");
                return;
            }
            kLevel(root.left, level+1,k);
            kLevel(root.right, level+1,k);
        }
    }
    public static void main(String[] args) {
         int nodes[] = {3, 4, 1, -1, -1, 2, -1, -1, 5, -1, -1};
         Node root = BinaryTree.buildTree(nodes);
         int k = 2;
         BinaryTree.kLevel(root, 1,k);
    }
}
