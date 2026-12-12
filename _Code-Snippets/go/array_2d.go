package main

import "fmt"

func main() {
	rows, cols := 3, 4

	// Fill with constant: nested make/loop
	matrix := make([][]int, rows)
	for i := range matrix {
		matrix[i] = make([]int, cols)
	}
	fmt.Println(matrix)

	// Fill dynamically: set each cell based on its row/col index
	matrix2 := make([][]int, rows)
	for r := range matrix2 {
		matrix2[r] = make([]int, cols)
		for c := range matrix2[r] {
			matrix2[r][c] = r + c
		}
	}
	fmt.Println(matrix2)

	/*-------
	DP
	-------*/
	n := 10
	dp := make([][]int, n)
	for i := range dp {
		dp[i] = make([]int, n)
	}

	/*-------
	Graph
	-------*/
	graph := make([]map[int]struct{}, n)
	for i := range graph {
		graph[i] = make(map[int]struct{})
	}

	states := make([][]int, 10)
	for i := range states {
		states[i] = make([]int, 10)
		for j := range states[i] {
			states[i][j] = 6
		}
	}

	// Jagged/irregular rows are natural in Go since each row is its own slice
	answer := make([][]int, 10)
	for i := range answer {
		answer[i] = make([]int, 5)
	}

	// Function to create a 2D slice and fill it
	created := create2DArray(rows, cols, -1)
	_ = created

	/*
		Wrong! Sharing one row across all rows via make+copy-by-reference,
		e.g. filling a [][]int with the SAME inner slice instead of fresh ones.
		Modifying one element modifies all rows.
	*/
	sharedRow := make([]int, 4)
	wrong := make([][]int, 3)
	for i := range wrong {
		wrong[i] = sharedRow // all 3 rows reference sharedRow
	}
	wrong[0][0] = 99
	fmt.Println(wrong[1][0]) // 99 - bug!
}

func create2DArray(rows, cols, initialValue int) [][]int {
	arr := make([][]int, rows)
	for i := range arr {
		arr[i] = make([]int, cols)
		for j := range arr[i] {
			arr[i][j] = initialValue
		}
	}
	return arr
}
