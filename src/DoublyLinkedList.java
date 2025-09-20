public class DoublyLinkedList<E> {
    private static class Node<E> {
        private E element;
        private Node<E> prev;
        private Node<E> next;
        
        public Node(E e, Node<E> p, Node<E> n) {
            element = e;
            prev = p;
            next = n;
        }
        
        public E getElement() { return element; }
        public Node<E> getPrev() { return prev; }
        public Node<E> getNext() { return next; }
        public void setPrev(Node<E> p) { prev = p; }
        public void setNext(Node<E> n) { next = n; }
    }

    private Node<E> header;
    private Node<E> trailer;
    private int size = 0;

    public DoublyLinkedList() {
        header = new Node<>(null, null, null);
        trailer = new Node<>(null, header, null);
        header.setNext(trailer);
    }

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }
    public E first() {
        if (isEmpty()) return null;
        return header.getNext().getElement();
    }
    public E last() {
        if (isEmpty()) return null;
        return trailer.getPrev().getElement();
    }

    public void addFirst(E e) {
        addBetween(e, header, header.getNext());
    }

    public void addLast(E e) {
        addBetween(e, trailer.getPrev(), trailer);
    }

    private void addBetween(E e, Node<E> predecessor, Node<E> successor) {
        Node<E> newest = new Node<>(e, predecessor, successor);
        predecessor.setNext(newest);
        successor.setPrev(newest);
        size++;
    }

    public void concatenate(DoublyLinkedList<E> M) {
        if (M.isEmpty()) return;
        
        if (this.isEmpty()) {
            this.header = M.header;
            this.trailer = M.trailer;
        } else {
            Node<E> lastNode = this.trailer.getPrev();
            Node<E> firstNodeM = M.header.getNext();
            
            lastNode.setNext(firstNodeM);
            firstNodeM.setPrev(lastNode);
            
            this.trailer = M.trailer;
        }
        
        this.size += M.size;
    }

    public static void main(String[] args) {
        DoublyLinkedList<Integer> L = new DoublyLinkedList<>();
        DoublyLinkedList<Integer> M = new DoublyLinkedList<>();
        
        L.addLast(1);
        L.addLast(2);
        L.addLast(3);
        
        M.addLast(4);
        M.addLast(5);
        M.addLast(6);
        
        System.out.println("List L size: " + L.size());
        System.out.println("List M size: " + M.size());
        
        L.concatenate(M);
        
        System.out.println("After concatenation, L size: " + L.size());
        System.out.println("First element: " + L.first());
        System.out.println("Last element: " + L.last());
    }
}