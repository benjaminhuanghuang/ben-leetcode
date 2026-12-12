package main

import "fmt"

func isEven(n int) bool {
	return n&1 == 0
}

func main() {
	fmt.Println(isEven(4)) // true
	fmt.Println(isEven(5)) // false
}
