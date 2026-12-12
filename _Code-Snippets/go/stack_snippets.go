package main

import "fmt"

func main() {
	/*
		Go has no built-in Stack type; a slice works well as one.
	*/

	// Create an empty slice to use as a stack
	stack := []int{}

	// Push elements onto the stack
	stack = append(stack, 1)
	stack = append(stack, 2)
	stack = append(stack, 3)

	fmt.Println(stack) // Output: [1 2 3]

	// Peek at the top element of the stack without removing it
	peek := stack[len(stack)-1]
	fmt.Println(peek) // Output: 3

	// Pop elements from the stack
	poppedElement1 := stack[len(stack)-1]
	stack = stack[:len(stack)-1]
	fmt.Println(poppedElement1) // Output: 3
	fmt.Println(stack)          // Output: [1 2]

	poppedElement2 := stack[len(stack)-1]
	stack = stack[:len(stack)-1]
	fmt.Println(poppedElement2) // Output: 2
	fmt.Println(stack)          // Output: [1]

	// Always check len(stack) > 0 before peeking/popping to avoid a panic.
}
