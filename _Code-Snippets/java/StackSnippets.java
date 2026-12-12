import java.util.*;

public class StackSnippets {
    public static void main(String[] args) {
        /*
            Use Deque as a Stack.
            java.util.Stack is legacy/synchronized - prefer ArrayDeque.
        */

        // Create an empty deque to use as a stack
        Deque<Integer> stack = new ArrayDeque<>();

        // Push elements onto the stack
        stack.push(1);
        stack.push(2);
        stack.push(3);

        System.out.println(stack); // Output: [3, 2, 1]

        // Peek at the top element of the stack without removing it
        int peek = stack.peek();
        System.out.println(peek); // Output: 3

        // Pop elements from the stack
        int poppedElement1 = stack.pop();
        System.out.println(poppedElement1); // Output: 3
        System.out.println(stack); // Output: [2, 1]

        int poppedElement2 = stack.pop();
        System.out.println(poppedElement2); // Output: 2
        System.out.println(stack); // Output: [1]

        // isEmpty check before pop/peek to avoid NoSuchElementException/EmptyStackException
        if (!stack.isEmpty()) {
            stack.peek();
        }
    }
}
