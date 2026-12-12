package main

import (
	"fmt"
	"sort"
)

func main() {
	// Create slice from another map's values
	braceMap := map[rune]rune{'}': '{', ']': '[', ')': '('}
	openingBraces := make([]rune, 0, len(braceMap))
	for _, v := range braceMap {
		openingBraces = append(openingBraces, v)
	}

	// Create slice and fill with value
	dp := make([]int, 10)
	_ = dp

	// 2D bool slice (zero value is already false)
	rows, cols := 10, 9
	visited := make([][]bool, rows)
	for i := range visited {
		visited[i] = make([]bool, cols)
	}

	nums := []int{1, 2, 3}
	used := make([]bool, len(nums))
	_ = used

	// Is element included in slice? Go has no built-in "contains"; loop or use slices.Contains (Go 1.21+)
	found := false
	for _, b := range openingBraces {
		if b == '(' {
			found = true
			break
		}
	}
	_ = found

	// loop through value, index
	target := 9
	_ = target
	for i, v := range nums {
		_ = i
		_ = v
	}

	// Sort
	// Sort numbers descending
	coins := []int{1, 2, 3}
	sort.Slice(coins, func(a, b int) bool { return coins[a] > coins[b] })

	// Sort string
	s := "javascript"
	chars := []byte(s)
	sort.Slice(chars, func(a, b int) bool { return chars[a] < chars[b] })
	sortedStr := string(chars)
	fmt.Println(sortedStr) // Output: "aacijprstv"

	// Sort strings by element length
	stringsArray := []string{"apple", "banana", "pear", "grapefruit", "orange"}
	sort.Slice(stringsArray, func(a, b int) bool { return len(stringsArray[a]) < len(stringsArray[b]) })
	// Sort by length first, then alphabetically
	sort.Slice(stringsArray, func(a, b int) bool {
		if len(stringsArray[a]) != len(stringsArray[b]) {
			return len(stringsArray[a]) < len(stringsArray[b])
		}
		return stringsArray[a] < stringsArray[b]
	})

	// Sum
	numbers := []int{1, 2, 3, 4, 5}
	sum := 0
	for _, n := range numbers {
		sum += n
	}
	fmt.Println(sum) // Output: 15

	// Max
	max := nums[0]
	for _, n := range nums[1:] {
		if n > max {
			max = n
		}
	}
	// Go 1.21+ also has the builtin max(): max := max(nums[0], nums[1], nums[2])
}
