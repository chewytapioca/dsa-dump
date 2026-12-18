import java.util.*;
// Leetcode 146: LRU CACHE
// One entry in the doubly linked list
class Node {
    int key, value;      // store the key too, so on eviction we know which map entry to delete
    Node prev, next;     // pointers both ways let us unlink any node in O(1)
    Node(int key, int value) {
        this.key = key;      // set the key
        this.value = value;  // set the value
    }
}

class LRUCache {
    private int capacity;                              // max number of entries before we evict
    private Map<Integer, Node> map = new HashMap<>();  // key -> its node, so we find any node in O(1)
    private Node head, tail;                           // dummy sentinels: head side = most recent, tail side = least recent

    public LRUCache(int capacity) {
        this.capacity = capacity;  // save the limit
        head = new Node(0, 0);     // dummy head, never holds real data
        tail = new Node(0, 0);     // dummy tail, never holds real data
        head.next = tail;          // empty list: head points to tail
        tail.prev = head;          // and tail points back to head
        // The sentinels mean remove/insert never have to check for null neighbors
    }

    // get and put must each run in O(1) average time.
    // Real-world use: caching expensive lookups (database results, web pages, images)
    // with limited memory, where recently used items are likely to be used again.
    public int get(int key) {
        if (!map.containsKey(key)) {  // O(1) hash lookup
            return -1;                // not in cache
        }
        Node node = map.get(key);     // grab the node directly, no list search
        remove(node);                 // unlink it from its current spot
        insertAtFront(node);          // move it to the front: it's now the most recently used
        return node.value;            // return the cached value
    }

    public void put(int key, int value) {
        if (map.containsKey(key)) {        // key already cached: update it
            Node node = map.get(key);      // find its node
            node.value = value;            // overwrite the value
            remove(node);                  // unlink it
            insertAtFront(node);           // mark as most recently used
        } else {                           // new key
            if (map.size() == capacity) {  // cache is full, so evict first
                Node lru = tail.prev;      // the real node just before the tail is the least recently used
                remove(lru);               // unlink it from the list
                map.remove(lru.key);       // delete it from the map (this is why Node stores the key)
            }
            Node newNode = new Node(key, value);  // make the new entry
            insertAtFront(newNode);               // new items start as most recently used
            map.put(key, newNode);                // register it in the map
        }
    }

    // Unlink a node by connecting its neighbors to each other: O(1)
    private void remove(Node node) {
        node.prev.next = node.next;  // the left neighbor now skips over node
        node.next.prev = node.prev;  // the right neighbor now points back past node
    }

    // Put a node right after the head (the most recent spot): O(1)
    private void insertAtFront(Node node) {
        node.next = head.next;   // node points forward to the old first node
        node.prev = head;        // node points back to head
        head.next.prev = node;   // old first node points back to node
        head.next = node;        // head points forward to node
        // Order matters: head.next must be read before it is overwritten on the last line
    }
}

// Time:  O(1) average for get and put (a hash lookup plus a fixed number of pointer updates)
// Space: O(capacity) for the map plus the list nodes