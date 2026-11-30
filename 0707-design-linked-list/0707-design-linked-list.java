class MyLinkedList {
    class Node {
        int value;
        Node next;

        Node(int value) {
            this.value = value;
        }
    }

    Node head;
    int size;

    public MyLinkedList() {
        this.head = new Node(0);
        this.size = 0;
    }
    
    public int get(int index) {
        Node node = find(index);
        return node != null ? node.value : -1;
    }
    
    public void addAtHead(int val) {
        Node newNode = new Node(val);
        insert(head, newNode);
    }
    
    public void addAtTail(int val) {
        Node tail = find(size - 1);
        Node newNode = new Node(val);
        insert(tail, newNode);
    }
    
    public void addAtIndex(int index, int val) {
        Node prev = find(index - 1);
        if(prev == null) return;
        Node newNode = new Node(val);
        insert(prev, newNode);
    }
    
    public void deleteAtIndex(int index) {
        Node prev = find(index - 1);
        if(prev == null || prev.next == null) return;

        prev.next = prev.next.next;
        size--;
    }

    private Node find(int index) {
        if(index >= size) return null;
        int idx = -1;
        Node cur = head;
        while(cur != null) {
            if(idx == index) break;
            cur = cur.next;
            idx++;
        }
        return cur;
    }

    private void insert(Node prev, Node cur) {
        cur.next = prev.next;
        prev.next = cur;
        size++;
    }
}

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */