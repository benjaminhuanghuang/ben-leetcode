import java.util.*;

public class DequeSnippets {
    public static void main(String[] args) {
        /*
            java.util.Deque works as both a stack and a double-ended queue.

            addLast / removeFirst : queue (FIFO)
            addFirst / removeLast : add/remove from the front/back for deque use
        */

        // Create an empty deque
        Deque<Integer> deque = new ArrayDeque<>();

        // Add elements to the end
        deque.addLast(1);
        deque.addLast(2);
        System.out.println(deque); // Output: [1, 2]

        // Add elements to the front
        deque.addFirst(0);
        System.out.println(deque); // Output: [0, 1, 2]

        // Remove elements from the front
        int frontElement = deque.removeFirst();
        System.out.println(frontElement); // Output: 0
        System.out.println(deque); // Output: [1, 2]

        // Remove elements from the end
        int lastElement = deque.removeLast();
        System.out.println(lastElement); // Output: 2
        System.out.println(deque); // Output: [1]

        // peekFirst / peekLast do not remove, and return null instead of throwing when empty
        Integer first = deque.peekFirst();
        Integer last = deque.peekLast();
    }
}
