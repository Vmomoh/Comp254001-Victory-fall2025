public class CircularlyLinkedList<E> implements Cloneable {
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

    private Node<E> tail = null;
    private int size = 0;
    
    public CircularlyLinkedList() {}
    
    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }
    public E first() {
        if (isEmpty()) return null;
        return tail.getNext().getElement();
    }
    public E last() {
        if (isEmpty()) return null;
        return tail.getElement();
    }
    
    public void rotate() {
        if (tail != null)
            tail = tail.getNext();
    }
    
    public void addFirst(E e) {
        if (size == 0) {
            tail = new Node<>(e, null);
            tail.setNext(tail);
        } else {
            Node<E> newest = new Node<>(e, tail.getNext());
            tail.setNext(newest);
        }
        size++;
    }
    
    public void addLast(E e) {
        addFirst(e);
        tail = tail.getNext();
    }
    
    public E removeFirst() {
        if (isEmpty()) return null;
        Node<E> head = tail.getNext();
        if (head == tail) 
            tail = null;
        else 
            tail.setNext(head.getNext());
        size--;
        return head.getElement();
    }

    public CircularlyLinkedList<E> clone() throws CloneNotSupportedException {
        CircularlyLinkedList<E> other = (CircularlyLinkedList<E>) super.clone();
        
        if (size > 0) {
            other.tail = new Node<>(tail.getElement(), null);
            other.tail.setNext(other.tail);
            
            Node<E> walk = tail.getNext();
            Node<E> otherTail = other.tail;
            
            while (walk != tail) {
                Node<E> newest = new Node<>(walk.getElement(), otherTail.getNext());
                otherTail.setNext(newest);
                otherTail = newest;
                walk = walk.getNext();
            }
            
            other.tail = otherTail;
            other.size = size;
        }
        
        return other;
    }
    
    public void printList() {
        if (isEmpty()) {
            System.out.println("List is empty");
            return;
        }
        
        Node<E> current = tail.getNext();
        do {
            System.out.print(current.getElement() + " ");
            current = current.getNext();
        } while (current != tail.getNext());
        System.out.println();
    }

    public static void main(String[] args) {
        try {
            CircularlyLinkedList<Integer> original = new CircularlyLinkedList<>();
            
            original.addLast(1);
            original.addLast(2);
            original.addLast(3);
            original.addLast(4);
            
            System.out.println("Original list:");
            original.printList();
            
            CircularlyLinkedList<Integer> cloned = original.clone();
            
            System.out.println("Cloned list:");
            cloned.printList();
            
            original.addLast(5);
            System.out.println("After adding 5 to original:");
            System.out.print("Original: ");
            original.printList();
            System.out.print("Cloned: ");
            cloned.printList();
            
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
        }
    }
}