package exercise1;

public class Exercise1Test {
    public static void main(String[] args) {
        LinkedPositionalList<String> list = new LinkedPositionalList<>();
        
        // Add elements to the list
        PositionalList.Position<String> p1 = list.addFirst("Apple");
        PositionalList.Position<String> p2 = list.addLast("Banana");
        PositionalList.Position<String> p3 = list.addLast("Cherry");
        PositionalList.Position<String> p4 = list.addLast("Date");
        
        // Test indexOf method
        System.out.println("Testing indexOf method:");
        System.out.println("Index of 'Apple': " + list.indexOf(p1)); // Should be 0
        System.out.println("Index of 'Banana': " + list.indexOf(p2)); // Should be 1
        System.out.println("Index of 'Cherry': " + list.indexOf(p3)); // Should be 2
        System.out.println("Index of 'Date': " + list.indexOf(p4)); // Should be 3
        
        // Test with element in the middle
        System.out.println("\nTesting with new elements:");
        PositionalList.Position<String> p5 = list.addBefore(p3, "Blueberry");
        System.out.println("Index of 'Blueberry': " + list.indexOf(p5)); // Should be 2
        System.out.println("Index of 'Cherry' now: " + list.indexOf(p3)); // Should be 3
        System.out.println("Index of 'Date' now: " + list.indexOf(p4)); // Should be 4
        
        // Verify list contents
        System.out.println("\nList contents:");
        PositionalList.Position<String> current = list.first();
        while (current != null) {
            System.out.println(current.getElement());
            current = list.after(current);
        }
    }
}