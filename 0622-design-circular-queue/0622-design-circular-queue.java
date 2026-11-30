class MyCircularQueue {

    class Node {
        int value;
        Node next;

        Node(int value) {
            this.value = value;
        }
    }

    Node front, rear;
    int size = 0;
    int capacity;

    public MyCircularQueue(int k) {
        Node node = new Node(-1);
        this.front = this.rear = node;
        this.capacity = k;

        for(int i = 1; i < k; i++) {
            Node next = new Node(-1);
            node.next = next;
            node = next;
        }
        
        node.next = front;
    }
    
    public boolean enQueue(int value) {
        if(isFull()) return false;
        if(isEmpty()) {
            rear = front;
            front.value = value;
        } else {
            rear = rear.next;
            rear.value = value;
        }
        size++;
        return true;
    }
    
    public boolean deQueue() {
        if(isEmpty()) return false;
        front.value = -1;
        front = front.next;
        size--;
        return true;
    }
    
    public int Front() {
        return front.value;
    }
    
    public int Rear() {
        return rear.value;
    }
    
    public boolean isEmpty() {
        return size == 0;
    }
    
    public boolean isFull() {
        return size == capacity;
    }
}