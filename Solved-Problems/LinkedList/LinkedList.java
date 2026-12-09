class LinkedList {
    // Node class
    class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node head;
    public static Node tail;
    public static int size;

    //adding elements at the beginning
    public void addFirst(int data) {
        Node newNode = new Node(data);
        size++;
        if (head == null) {
            head = tail = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
    }
    
    //adding elements at the end
    public void addLast(int data) {
        Node newNode = new Node(data);
        size++;
        if (head == null) {
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        tail = newNode;
    }

    //Adding elements at a specific index
    public void addAtIndex(int data, int idx) {
        if(idx == 0) {
            addFirst(data);
            return;
        }
        Node newNode = new Node(data);
        size++;
        Node temp = head;
        int i=0;
        while(i < idx-1) {
            temp = temp.next;
            i++;
        }
        newNode.next = temp.next;
        temp.next = newNode;
    }

    //Remove elements from the beginning
    public int removeFirst() {
        if(size == 0) {
            System.out.println("LinkedList is empty.");
            return Integer.MIN_VALUE;
        } else if(size == 1) {
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }
        int val = head.data;
        head = head.next;
        size--;
        return val;
    }

    //Remove elements from the end
    public int removeLast() {
        if(size == 0) {
            System.out.println("LinkedList is empty.");
            return Integer.MIN_VALUE;
        } else if(size == 1) {
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }
        Node prev = head;
        for(int i=0;i<size-2;i++) {
            prev =prev.next;
        }
        int val = prev.next.data;
        prev.next = null;
        tail = prev;
        size--;
        return val;
    }

    //Search an element in the linked list (iterative)
    public int iterativeSearch(int key) {
        Node temp = head;
        int i=0;
        while(temp != null) {
            if(temp.data == key) {
                return i;
            }
            temp = temp.next;
            i++;
        }
        return -1;
    }

    //Helper function for recursive search
    public int helper(Node head, int key) {
        if(head == null) {
            return -1;
        }
        if(head.data == key) {
            return 0;
        }
        int idx = helper(head.next, key);
        if(idx == -1) {
            return -1;
        }
        return idx + 1;
    }
    //Search an element in the linked list (recursive)
    public int recursiveSearch(int key) {
        return helper(head,key);
    }
    
    //printing the linked list
    public void print() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.print("null\n");
    }

    //Reverse a linked list
    public void reverse() {
        Node prev = null;
        Node curr = tail =  head;
        Node next;
        while(curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;
    }

    //delete Nth node from end (problem function) 
    public void deleteNthFromEnd(int n) {
        if(size == n) {
            head.next = head;
            return;
        }
       Node prev = head;
       int i = 1;
       int idx = size - n;
       while(i < idx) {
        prev = prev.next;
        i++;
       }
       prev.next = prev.next.next;
       return;

    }

    public static void main(String[] args) {
        LinkedList list = new LinkedList();
        list.addFirst(2);
        list.addFirst(1);
        list.addLast(4);
        list.addLast(5);
        list.addAtIndex(3, 2);
        list.print();
        // System.out.println(size);
        // System.out.println("First element is removed "+ list.removeFirst());
        // System.out.println("Last element is removed "+ list.removeLast());
        // list.print();
        // System.out.println(size);
        // System.out.println("Index of 3 is: "+ list.iterativeSearch(3));
        // System.out.println("Index of 10 is: "+ list.iterativeSearch(10));
        // System.out.println("Index of 4 is: "+ list.recursiveSearch(4));
        // System.out.println("Index of 15 is: "+ list.recursiveSearch(15));
        // list.reverse();
        // list.print();
        list.deleteNthFromEnd(3);
        list.print();
    }
}