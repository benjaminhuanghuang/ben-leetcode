public class MatrixSnippets {
    public static void main(String[] args) {
        // (row1, col1) and (row2, col2) are on the same diagonal
        int col1 = 1, row1 = 1, col2 = 1, row2 = 1;
        // the angle is 45 degrees
        boolean attack = Math.abs(col1 - col2) == Math.abs(row1 - row2);

        /*--------------------------------------------*/
        // cell is on the diagonal
        // Main Diagonal (Top-left to Bottom-right): row - col is constant
        // Anti-Diagonal (Top-right to Bottom-left): row + col is constant
        /*--------------------------------------------*/
        int rows = 3, cols = 3;
        int row = 1, col = 1;
        if (row == col || row == cols - 1 - col) {
            // on the diagonal
        }

        // N*N matrix
        int[][] matrix = create2DMatrix(rows, cols, 0);
    }

    static int[][] create2DMatrix(int rows, int cols, int defaultValue) {
        int[][] matrix = new int[rows][cols];
        for (int[] row : matrix) {
            java.util.Arrays.fill(row, defaultValue);
        }
        return matrix;
    }
}
