import java.util.stream.*;

public class ArrayReduceSnippets {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int mid = 8;

        // Calculate the count of numbers that are greater than or equal to mid
        int count = IntStream.of(nums).reduce(0, (acc, v) -> acc + (v >= mid ? 1 : 0));

        int sum = IntStream.of(nums).reduce(0, Integer::sum);

        // Equivalent plain loop (often simpler and faster in Java)
        int count2 = 0;
        for (int x : nums) {
            if (x >= mid) count2++;
        }
    }
}
