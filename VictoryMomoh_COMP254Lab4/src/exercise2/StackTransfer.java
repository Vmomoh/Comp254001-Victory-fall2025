package exercise2;

import java.util.Stack;

public class StackTransfer {
    
    /**
     * Transfers all elements from stack S onto stack T, so that the element 
     * that starts at the top of S is the first to be inserted onto T, and 
     * the element at the bottom of S ends up at the top of T.
     */
    public static <E> void transfer(Stack<E> S, Stack<E> T) {
        // Use a temporary stack to reverse the order
        Stack<E> temp = new Stack<>();
        
        // First transfer from S to temp (this reverses the order)
        while (!S.isEmpty()) {
            temp.push(S.pop());
        }
        
        // Then transfer from temp to T (this reverses again, restoring original order)
        while (!temp.isEmpty()) {
            T.push(temp.pop());
        }
    }
    
    public static void main(String[] args) {
        // Test the transfer method
        Stack<Integer> S = new Stack<>();
        Stack<Integer> T = new Stack<>();
        
        // Fill stack S with some values
        for (int i = 1; i <= 5; i++) {
            S.push(i);
        }
        
        System.out.println("Before transfer:");
        System.out.println("Stack S: " + S);
        System.out.println("Stack T: " + T);
        
        // Perform transfer
        transfer(S, T);
        
        System.out.println("\nAfter transfer:");
        System.out.println("Stack S: " + S);
        System.out.println("Stack T: " + T);
        
        // Verify the order is maintained
        System.out.println("\nVerifying order in T (should be 1,2,3,4,5 from bottom to top):");
        Stack<Integer> temp = new Stack<>();
        while (!T.isEmpty()) {
            temp.push(T.pop());
        }
        while (!temp.isEmpty()) {
            int value = temp.pop();
            System.out.print(value + " ");
            T.push(value); // Restore T
        }
        
        // Additional test with strings
        System.out.println("\n\nTesting with strings:");
        Stack<String> S2 = new Stack<>();
        Stack<String> T2 = new Stack<>();
        
        S2.push("Hello");
        S2.push("World");
        S2.push("Java");
        
        System.out.println("Before transfer:");
        System.out.println("Stack S2: " + S2);
        System.out.println("Stack T2: " + T2);
        
        transfer(S2, T2);
        
        System.out.println("After transfer:");
        System.out.println("Stack S2: " + S2);
        System.out.println("Stack T2: " + T2);
    }
}