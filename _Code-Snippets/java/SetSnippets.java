import java.util.*;

public class SetSnippets {
    public static void main(String[] args) {
        // Create a new Set
        Set<Integer> mySet = new HashSet<>();

        // Add values to the Set
        mySet.add(1);
        mySet.add(2);
        mySet.add(3);

        // Check if a value exists in the Set
        System.out.println(mySet.contains(3)); // Output: true
        System.out.println(mySet.contains(6)); // Output: false

        // Create a Set from a Map's values
        Map<Character, Character> bracesMap = new LinkedHashMap<>();
        bracesMap.put('}', '{');
        bracesMap.put(']', '[');
        bracesMap.put(')', '(');
        Set<Character> opening = new HashSet<>(bracesMap.values());

        // Set <--> Array/List
        int[] nums = {1, 2, 4, 5, 8, 7};
        Set<Integer> arraySet = new HashSet<>();
        for (int n : nums) arraySet.add(n);
        // Convert set back to a list/array
        List<Integer> uniqueList = new ArrayList<>(arraySet);
        Integer[] uniqueArray = arraySet.toArray(new Integer[0]);

        // Char set from a string
        Set<Character> charSet = new HashSet<>();
        for (char c : "hello world".toCharArray()) {
            charSet.add(c);
        }
        System.out.println(charSet); // Output: [h, e, l, o, (space), w, r, d] order not guaranteed

        // LinkedHashSet preserves insertion order; TreeSet keeps sorted order
        Set<Integer> insertionOrdered = new LinkedHashSet<>();
        Set<Integer> sorted = new TreeSet<>();
    }
}
