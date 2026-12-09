public class RA_Stack {
    static class ArrayStack {
        private int maxSize;
        private int[] stack;
        private int top;

        public ArrayStack(int size) {
            this.maxSize = size;
            this.stack = new int[maxSize];
            this.top = -1;
        }

        public boolean isEmpty() {
            return top == -1;
        }

        public void push(int data) {
            if(top == maxSize-1) {
                System.out.println("Stack Overflow");
            } else {
                stack[++top] = data;
            }
        }

        public int pop() {
            if(isEmpty()) {
                return -1;
            } else {
                return stack[top--];
            }
        }

        public int peek() {
            if(isEmpty()) {
                return -1;
            } else {
                return stack[top];
        }
    }
}
    public static void main(String[] args) {
        ArrayStack stack = new ArrayStack(5);
        stack.push(1);
        stack.push(2);
        stack.push(3);
        while(!stack.isEmpty()) {
            System.out.println(stack.peek());
            stack.pop();
        }

    }
}

