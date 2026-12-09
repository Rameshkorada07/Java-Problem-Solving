import java.util.ArrayList;
class A_Stack {
    static class ArrayStack {
        public static ArrayList<Integer> stack = new ArrayList<>();

        public static boolean isEmpty() {
            return stack.size() == 0;
        }

        public static void push(int data) {
            stack.add(data);
        }

        public static int pop() {
            if(isEmpty()) {
                return -1;
            } else {
                int top = stack.get(stack.size() - 1);
                stack.remove(stack.size() - 1);
                return top;
            }
        }

        public static int peek() {
            if(isEmpty()) {
                return -1;
            } else {
                return stack.get(stack.size() - 1);
            }
        }
    }
    public static void main(String[] args) {
        ArrayStack.push(1);
        ArrayStack.push(2);
        ArrayStack.push(3);
        while(!ArrayStack.isEmpty()) {
            System.out.println(ArrayStack.peek());
            ArrayStack.pop();
        }
    }
}