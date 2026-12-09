import java.util.*;
class BinaryTree {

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

    static class BinaryTreeClass {
        static int idx = -1;

        public static Node buildTree(int nodes[]) {
            idx++;

            if (nodes[idx] == -1) {
                return null;
            }

            Node newNode = new Node(nodes[idx]);
            newNode.left = buildTree(nodes);
            newNode.right = buildTree(nodes);

            return newNode;
        }

        public static void inOrder(Node root) {
            if(root == null) {
                return;
            }
            inOrder(root.left);
            System.out.print(root.data + " ");
            inOrder(root.right);
        }

        public static void preOrder(Node root) {
            if(root == null) {
                return;
            }
            System.out.print(root.data + " ");
            preOrder(root.left);
            preOrder(root.right);
        }

        public static void postOrder(Node root) {
            if(root == null) {
                return;
            }
            postOrder(root.left);
            postOrder(root.right);
            System.out.print(root.data + " ");
        }

        public static void levelOrder(Node root) {
            if(root == null) {
                return;
            }
            Queue<Node> q = new LinkedList<>();
            q.add(root);
            q.add(null);

            while(!q.isEmpty()) {
                Node currNode = q.remove();
                if(currNode == null) {
                    System.out.println();
                    if(!q.isEmpty()) {
                        q.add(null);
                    } 
                } else{
                    System.out.print(currNode.data + " ");
                    if(currNode.left != null) {
                        q.add(currNode.left);
                    }
                    if(currNode.right != null) {
                        q.add(currNode.right);
                    }
                }
            }
        }

        //Height of the Tree
        public static int heightOfTree(Node root) {
            if(root == null) {
                return 0;
            }

            int lh = heightOfTree(root.left);
            int rh = heightOfTree(root.right);

            int height = Math.max(lh, rh) + 1;
            return height;
        }

        //Total Nodes in a tree (Count Nodes)

        public static int countNodes(Node root) {
            if(root == null) {
                return 0;
            }

            int leftCount = countNodes(root.left);
            int rightCount = countNodes(root.right);

            return leftCount + rightCount + 1;
        }
    }

    public static void main(String[] args) {
        int nodes[] = {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, -1};
        BinaryTreeClass tree = new BinaryTreeClass();
        Node root = tree.buildTree(nodes);
        System.out.print("Preorder Traversal : ");
        tree.preOrder(root);
        System.out.print("\n");
        System.out.print("Inorder Traversal : ");
        tree.inOrder(root);
        System.out.print("\n");
        System.out.print("Postorder Traversal : ");
        tree.postOrder(root);
        System.out.print("\n");
        System.out.println("Level Order Traversal : ");
        tree.levelOrder(root);
        System.out.println("Height of the tree : " + tree.heightOfTree(root));
        System.out.println("Total Nodes in the tree : " + tree.countNodes(root));
    }
}