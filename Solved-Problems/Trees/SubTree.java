// Time complexity : O(n^2) : cuz for every node we are calculating height and diameter
public class SubTree {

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

        //Sub Tree of another tree
        public static boolean isIdentical(Node node, Node subRoot) {
            if(node == null && subRoot == null) {
                return true;
            } else if(node == null || subRoot == null || node.data != subRoot.data) {
                return false;
            }

            if(!isIdentical(node.left, subRoot.left)) {
                return false;
            }
            if(!isIdentical(node.right, subRoot.right)) {
                return false;
            }

            return true;
        }

        public static boolean isSubTree(Node root, Node subRoot) {
            if(root == null) {
                return false;
            }

            if(root.data == subRoot.data) {
                if(isIdentical(root, subRoot)) {
                    return true;
                }
            }

            return isSubTree(root.left, subRoot) || isSubTree(root.right, subRoot);
        }
    
    }
    public static void main(String[] args) {
        int nodes[] = {3, 4, 1, -1, -1, 2, -1, -1, 5, -1, -1};
        int subNodes[] = {4, 1, -1, -1, 2, -1, -1};

        Node root = BinaryTree.buildTree(nodes);
        BinaryTree.idx = -1;
        Node subRoot = BinaryTree.buildTree(subNodes);

        System.out.println(BinaryTree.isSubTree(root, subRoot));
    }
}
