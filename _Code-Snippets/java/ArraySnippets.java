import java.util.*;
import java.util.stream.*;

public class ArraySnippets {
    public static void main(String[] args) {
        // Create array from a Map's values
        Map<Character, Character> map = new LinkedHashMap<>();
        map.put('}', '{');
        map.put(']', '[');
        map.put(')', '(');
        List<Character> openingBraces = new ArrayList<>(map.values());

        // Create array and fill with value
        int[] dp = new int[10];
        Arrays.fill(dp, 0);

        // 2D boolean array, all false by default (no explicit fill needed)
        int rows = 10, cols = 9;
        boolean[][] visited = new boolean[rows][cols];

        int[] nums = {1, 2, 3};
        boolean[] used = new boolean[nums.length];

        // Is element included in array?
        if (openingBraces.contains('(')) {
            // if is open brace
        }

        // loop through value, index
        int target = 9;
        for (int i = 0; i < nums.length; i++) {
            int v = nums[i];
        }

        // Sort
        // Sort number (primitive int[] has no custom Comparator, box to Integer[])
        Integer[] coins = {1, 2, 3};
        // descending
        Arrays.sort(coins, (a, b) -> b - a);

        // Sort string
        String str = "javascript";
        char[] chars = str.toCharArray();
        Arrays.sort(chars);
        String sortedStr = new String(chars);
        System.out.println(sortedStr); // Output: "aacijprstv"

        // Sort strings by element length
        String[] stringsArray = {"apple", "banana", "pear", "grapefruit", "orange"};
        Arrays.sort(stringsArray, Comparator.comparingInt(String::length));
        // Sort by length first, then alphabetically
        Arrays.sort(stringsArray, (a, b) -> {
            if (a.length() != b.length()) {
                return a.length() - b.length();
            }
            return a.compareTo(b);
        });

        // Sum
        int[] numbers = {1, 2, 3, 4, 5};
        int sum = Arrays.stream(numbers).sum();
        System.out.println(sum); // Output: 15

        // Max
        int max = Arrays.stream(nums).max().getAsInt();
    }
}
