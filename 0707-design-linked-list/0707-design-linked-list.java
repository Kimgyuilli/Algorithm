class MyLinkedList {

    class Node {
        int val;
        Node next;
        Node(int val) {
            this.val = val;
        }
    }

    Node head = new Node(-1);
    int size = 0;
    
    public int get(int index) {
        if(index < 0 || index >= size) return -1;
        return findPrevNode(index).next.val;
    }
    
    public void addAtHead(int val) {
        addAtIndex(0, val);
    }
    
    public void addAtTail(int val) {
        addAtIndex(size, val);
    }
    
    public void addAtIndex(int index, int val) {
        if(index < 0 || index > size) return;
        Node prev = findPrevNode(index);
        Node node = new Node(val);
        if(prev.next != null) node.next = prev.next;
        prev.next = node;
        size++;
    }
    
    public void deleteAtIndex(int index) {
        if(index < 0 || index >= size) return;
        Node prev = findPrevNode(index);
        prev.next = prev.next.next;
        size--;
    }

    private Node findPrevNode(int index) { // index는 이 함수 호출 전 검증되어야 함
        Node cur = head;
        for(int idx = 0; idx < index; idx++) {
            cur = cur.next;
        }
        return cur;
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