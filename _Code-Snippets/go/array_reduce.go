package main

func main() {
	nums := []int{1, 2, 3, 4, 5, 6, 7, 8, 9, 10}
	mid := 8

	// Go has no built-in reduce; a plain loop is the idiomatic equivalent
	// of JS's Array.prototype.reduce.
	count := 0
	for _, v := range nums {
		if v >= mid {
			count++
		}
	}

	sum := 0
	for _, v := range nums {
		sum += v
	}
	_ = count
	_ = sum
}
