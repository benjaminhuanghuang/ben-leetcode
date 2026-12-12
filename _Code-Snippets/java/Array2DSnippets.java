import java.util.*;

public class Array2DSnippets {
    public static void main(String[] args) {
        int rows = 3, cols = 4;

        // 2D array of primitives is zero-filled by default
        int[][] matrix = new int[rows][cols];
        System.out.println(Arrays.deepToString(matrix));

        /*-------
        DP
        -------*/
        int n = 10;
        int[][] dp = new int[n][n];

        /*-------
        Graph: adjacency list
        -------*/
        List<Set<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new HashSet<>());
        }

        // Or array-of-list form
        @SuppressWarnings("unchecked")
        List<Integer>[] graph2 = new List[n];
        for (int i = 0; i < n; i++) {
            graph2[i] = new ArrayList<>();
        }

        int[][] states = new int[10][10];
        for (int[] row : states) Arrays.fill(row, 6);

        // Jagged/irregular rows: each row can have a different length
        int[][] answer = new int[10][];
        for (int i = 0; i < answer.length; i++) {
            answer[i] = new int[5];
        }

        // Function to create a 2D array and fill it
        int[][] created = create2DArray(rows, cols, -1);

        /*
        Wrong! Every row points to the SAME array object.
        Modifying one element modifies all rows.
        */
        int[] sharedRow = new int[4];
        int[][] wrong = new int[3][];
        Arrays.fill(wrong, sharedRow); // all 3 rows reference sharedRow
        wrong[0][0] = 99;
        System.out.println(wrong[1][0]); // 99 - bug!
    }

    static int[][] create2DArray(int rows, int cols, int initialValue) {
        int[][] arr = new int[rows][cols];
        for (int[] row : arr) {
            Arrays.fill(row, initialValue);
        }
        return arr;
    }
}
