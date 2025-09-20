public class SinglyLinkedList<E> {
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
    
    public SinglyLinkedList() {}
    
    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }
    public E first() {
        if (isEmpty()) return null;
        return head.getElement();
    }
    public E last() {
        if (isEmpty()) return null;
        return tail.getElement();
    }
    
    public void addFirst(E e) {
        head = new Node<>(e, head);
        if (size == 0)
            tail = head;
        size++;
    }
    
    public void addLast(E e) {
        Node<E> newest = new Node<>(e, null);
        if (isEmpty())
            head = newest;
        else
            tail.setNext(newest);
        tail = newest;
        size++;
    }
    
    public E removeFirst() {
        if (isEmpty()) return null;
        E answer = head.getElement();
        head = head.getNext();
        size--;
        if (size == 0)
            tail = null;
        return answer;
    }

    public void swapNodes(Node<E> node1, Node<E> node2) {
        if (node1 == node2) return;
        
        Node<E> prev1 = null, prev2 = null, current = head;
        
        while (current != null && (prev1 == null || prev2 == null)) {
            if (current.getNext() == node1) prev1 = current;
            if (current.getNext() == node2) prev2 = current;
            current = current.getNext();
        }
        
        if (node1 == head) prev1 = null;
        if (node2 == head) prev2 = null;
        
        if (prev1 != null) 
            prev1.setNext(node2);
        else 
            head = node2;
        
        if (prev2 != null) 
            prev2.setNext(node1);
        else 
            head = node1;
        
        Node<E> temp = node1.getNext();
        node1.setNext(node2.getNext());
        node2.setNext(temp);
        
        if (tail == node1) 
            tail = node2;
        else if (tail == node2) 
            tail = node1;
    }
    
    public Node<E> getNodeAt(int index) {
        if (index < 0 || index >= size) return null;
        
        Node<E> current = head;
        for (int i = 0; i < index; i++) {
            current = current.getNext();
        }
        return current;
    }
    
    public void printList() {
        Node<E> current = head;
        while (current != null) {
            System.out.print(current.getElement() + " ");
            current = current.getNext();
        }
        System.out.println();
    }

    public static void main(String[] args) {
        SinglyLinkedList<Integer> list = new SinglyLinkedList<>();
        
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.addLast(4);
        list.addLast(5);
        
        System.out.println("Original list:");
        list.printList();
        
        Node<Integer> node1 = list.getNodeAt(1);
        Node<Integer> node2 = list.getNodeAt(3);
        
        System.out.println("Swapping nodes with values: " + node1.getElement() + " and " + node2.getElement());
        
        list.swapNodes(node1, node2);
        
        System.out.println("List after swapping:");
        list.printList();
    }
}