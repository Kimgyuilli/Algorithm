class MyHashMap {
    
    class Node {
        int key;
        int value;
        Node next;

        Node(int key, int value, Node next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    private final int SIZE = 1_009;
    private final Node[] buckets = new Node[SIZE];
    
    public void put(int key, int value) {
        int i = index(key);
        for(Node n = buckets[i]; n != null; n = n.next) {
            if(n.key == key) {
                n.value = value;
                return;
            }
        }
        buckets[i] = new Node(key, value, buckets[i]);
    }
    
    public int get(int key) {
        int i = index(key);
        for(Node n = buckets[i]; n != null; n = n.next) {
            if(n.key == key) {
                return n.value;
            }
        }
        return -1;
    }
    
    public void remove(int key) {
        int i = index(key);
        Node prev = null;
        Node cur = buckets[i];

        while(cur != null) {
            if(cur.key == key) {
                if(prev == null){ 
                    buckets[i] = cur.next;
                } else {
                    prev.next = cur.next;
                }
                return;
            }
            prev = cur;
            cur = cur.next;
        }
    }

    private int index(int key) {
        return key % SIZE;
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */