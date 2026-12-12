package main

func main() {
	// (row1, col1) and (row2, col2) are on the same diagonal
	col1, row1, col2, row2 := 1, 1, 1, 1
	// the angle is 45 degrees
	attack := abs(col1-col2) == abs(row1-row2)
	_ = attack

	/*--------------------------------------------
	cell is on the diagonal
	Main Diagonal (Top-left to Bottom-right): row - col is constant
	Anti-Diagonal (Top-right to Bottom-left): row + col is constant
	--------------------------------------------*/
	rows, cols := 3, 3
	row, col := 1, 1
	if row == col || row == cols-1-col {
		// on the diagonal
	}

	// N*N matrix
	matrix := create2DMatrix(rows, cols, 0)
	_ = matrix
}

func abs(n int) int {
	if n < 0 {
		return -n
	}
	return n
}

func create2DMatrix(rows, cols, defaultValue int) [][]int {
	matrix := make([][]int, rows)
	for i := range matrix {
		matrix[i] = make([]int, cols)
		for j := range matrix[i] {
			matrix[i][j] = defaultValue
		}
	}
	return matrix
}
