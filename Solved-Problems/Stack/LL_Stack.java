public class LL_Stack {

    static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    static class LinkedListStack {
        private Node top;
        public LinkedListStack() {
            this.top = null;
        }

        public boolean isEmpty() {
            return top == null;
        }

        public void push(int data) {
            Node newNode = new Node(data);
            newNode.next = top;
            top = newNode;
        }

        public int pop() {
            if(isEmpty()) {
                return -1;
            } else {
                int top = this.top.data;
                this.top = this.top.next;
                return top;
            }
        }
        public int peek() {
            if(isEmpty()) {
                return -1;
            } else {
                return top.data;
            }
        }
    }
    public static void main(String[] args) {
        LinkedListStack stack = new LinkedListStack();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        while(!stack.isEmpty()) {
            System.out.println(stack.peek());
            stack.pop();
        }
    }
}
