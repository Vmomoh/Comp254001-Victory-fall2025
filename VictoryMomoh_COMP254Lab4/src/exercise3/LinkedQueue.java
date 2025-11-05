package exercise3;

public class LinkedQueue<E> {
    private static class Node<E> {
        private E element;
        private Node<E> next;
        
        public Node(E e, Node<E> n) {
            element = e;
            next = n;
        }
        
        public E getElement() { return element; }
        public Node<E> getNext() { return next; }
        public void setNext(Node<E> n) { next = n; }
    }
    
    private Node<E> head = null;
    private Node<E> tail = null;
    private int size = 0;
    
    public LinkedQueue() {}
    
    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }
    
    public E first() {
        if (isEmpty()) return null;
        return head.getElement();
    }
    
    public void enqueue(E e) {
        Node<E> newNode = new Node<>(e, null);
        if (isEmpty()) {
            head = newNode;
        } else {
            tail.setNext(newNode);
        }
        tail = newNode;
        size++;
    }
    
    public E dequeue() {
        if (isEmpty()) return null;
        E answer = head.getElement();
        head = head.getNext();
        size--;
        if (size == 0) {
            tail = null;
        }
        return answer;
    }
    
    /**
     * Concatenates another queue to the end of this queue in O(1) time.
     * After concatenation, Q2 becomes empty.
     */
    public void concatenate(LinkedQueue<E> Q2) {
        if (Q2.isEmpty()) return;
        
        if (this.isEmpty()) {
            // If this queue is empty, just take Q2's head and tail
            this.head = Q2.head;
            this.tail = Q2.tail;
        } else {
            // Link this queue's tail to Q2's head
            this.tail.setNext(Q2.head);
            this.tail = Q2.tail;
        }
        
        // Update size
        this.size += Q2.size;
        
        // Empty Q2
        Q2.head = null;
        Q2.tail = null;
        Q2.size = 0;
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Node<E> current = head;
        while (current != null) {
            sb.append(current.getElement());
            if (current.getNext() != null) {
                sb.append(", ");
            }
            current = current.getNext();
        }
        sb.append("]");
        return sb.toString();
    }
    
    public static void main(String[] args) {
        // Test the concatenate method
        LinkedQueue<Integer> Q1 = new LinkedQueue<>();
        LinkedQueue<Integer> Q2 = new LinkedQueue<>();
        
        // Fill both queues
        for (int i = 1; i <= 3; i++) {
            Q1.enqueue(i);
        }
        for (int i = 4; i <= 6; i++) {
            Q2.enqueue(i);
        }
        
        System.out.println("Before concatenation:");
        System.out.println("Q1: " + Q1 + " (size: " + Q1.size() + ")");
        System.out.println("Q2: " + Q2 + " (size: " + Q2.size() + ")");
        
        // Perform concatenation
        Q1.concatenate(Q2);
        
        System.out.println("\nAfter concatenation:");
        System.out.println("Q1: " + Q1 + " (size: " + Q1.size() + ")");
        System.out.println("Q2: " + Q2 + " (size: " + Q2.size() + ")");
        
        // Verify the order is correct
        System.out.println("\nDequeuing from Q1 (should be 1,2,3,4,5,6):");
        while (!Q1.isEmpty()) {
            System.out.print(Q1.dequeue() + " ");
        }
        
        // Test edge cases
        System.out.println("\n\nTesting edge cases:");
        
        // Case 1: Concatenating empty queue to non-empty queue
        LinkedQueue<String> Q3 = new LinkedQueue<>();
        LinkedQueue<String> Q4 = new LinkedQueue<>();
        
        Q3.enqueue("A");
        Q3.enqueue("B");
        Q3.concatenate(Q4); // Q4 is empty
        
        System.out.println("After concatenating empty queue:");
        System.out.println("Q3: " + Q3);
        System.out.println("Q4: " + Q4);
        
        // Case 2: Concatenating non-empty queue to empty queue
        LinkedQueue<String> Q5 = new LinkedQueue<>();
        LinkedQueue<String> Q6 = new LinkedQueue<>();
        
        Q6.enqueue("X");
        Q6.enqueue("Y");
        Q5.concatenate(Q6);
        
        System.out.println("After concatenating to empty queue:");
        System.out.println("Q5: " + Q5);
        System.out.println("Q6: " + Q6);
    }
}