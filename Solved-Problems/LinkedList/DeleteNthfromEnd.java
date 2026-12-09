class DeleteNthfromEnd {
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

    
    //printing the linked list
    public void print() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.print("null\n");
    }

    public static void main(String[] args) {
        LinkedList list = new LinkedList();
        list.addFirst(2);
        list.addFirst(1);
        list.addLast(4);
        list.addLast(5);
        list.addAtIndex(3, 2);
        list.print();
        list.deleteNthFromEnd(3);
        list.print();
    }
}