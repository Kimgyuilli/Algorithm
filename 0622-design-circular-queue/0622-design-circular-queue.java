class MyCircularQueue {

    class Node {
        int value;
        Node next;
        Node(int value) {
            this.value = value;
        }
    }

    private Node front, rear;
    private int capacity;
    private int size = 0;

    public MyCircularQueue(int k) {
        this.capacity = k;
    }
    
    public boolean enQueue(int value) {
        if(isFull()) return false;
        Node newNode = new Node(value);
        if(isEmpty()) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
        return true;
    }
    
    public boolean deQueue() {
        if(isEmpty()) return false;
        front = front.next;
        size--;
        return true;
    }
    
    public int Front() {
        if(isEmpty()) return -1;
        return front.value;
    }
    
    public int Rear() {
        if(isEmpty()) return -1;
        return rear.value;
    }
    
    public boolean isEmpty() {
        return size == 0;
    }
    
    public boolean isFull() {
        return capacity == size;
    }
}

/**
 * Your MyCircularQueue object will be instantiated and called as such:
 * MyCircularQueue obj = new MyCircularQueue(k);
 * boolean param_1 = obj.enQueue(value);
 * boolean param_2 = obj.deQueue();
 * int param_3 = obj.Front();
 * int param_4 = obj.Rear();
 * boolean param_5 = obj.isEmpty();
 * boolean param_6 = obj.isFull();
 */