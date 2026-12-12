package main

import (
	"fmt"
	"math/rand"
)

func main() {
	// Random index in the slice
	list := []int{1, 2, 3, 4, 5}
	v := list[rand.Intn(len(list))]
	_ = v

	// [0, 1)
	fmt.Println(rand.Float64())

	// 0 to 9
	randomInt := rand.Intn(10)

	// 1 to 10
	randomInt = rand.Intn(10) + 1

	// N to M (inclusive)
	N, M := 20, 30
	randomInt = rand.Intn(M-N+1) + N
	_ = randomInt
}
