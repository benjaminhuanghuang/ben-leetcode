package main

import "fmt"

func main() {
	// Go has no built-in Set type; map[T]struct{} is the idiomatic equivalent.

	// Create a new set
	mySet := make(map[int]struct{})

	// Add values to the set
	mySet[1] = struct{}{}
	mySet[2] = struct{}{}
	mySet[3] = struct{}{}

	// Check if a value exists in the set
	_, ok := mySet[3]
	fmt.Println(ok) // Output: true
	_, ok = mySet[6]
	fmt.Println(ok) // Output: false

	// Create a set from a map's values
	bracesMap := map[rune]rune{'}': '{', ']': '[', ')': '('}
	opening := make(map[rune]struct{})
	for _, v := range bracesMap {
		opening[v] = struct{}{}
	}

	// Set <--> slice
	nums := []int{1, 2, 4, 5, 8, 7}
	arraySet := make(map[int]struct{})
	for _, n := range nums {
		arraySet[n] = struct{}{}
	}
	// Convert set back to a slice (order not guaranteed)
	uniqueSlice := make([]int, 0, len(arraySet))
	for n := range arraySet {
		uniqueSlice = append(uniqueSlice, n)
	}

	// Char set from a string
	charSet := make(map[rune]struct{})
	for _, c := range "hello world" {
		charSet[c] = struct{}{}
	}
	fmt.Println(len(charSet)) // number of distinct runes
}
