package main

import (
	"fmt"
	"strconv"
	"unicode"
)

func main() {
	// strconv.Atoi / strconv.ParseFloat return an error if ANY part of the
	// string is not a valid number (unlike JS's parseFloat/parseInt, which
	// parse as much as they can and stop at the first invalid character).
	s := "123"
	num, err := strconv.Atoi(s)
	fmt.Println(num, err) // 123 <nil>

	f, err := strconv.ParseFloat("123.45", 64)
	fmt.Println(f, err) // 123.45 <nil>

	_, err = strconv.ParseFloat("12x3.45xxx", 64)
	fmt.Println(err) // non-nil error

	fmt.Println(isNumeric("123.45"))  // true
	fmt.Println(isNumeric("12x3.45")) // false

	// Manual partial parse: stop at the first non-digit character
	// (equivalent to JS's parseFloat("12x3.45xxx") -> 12)
	fmt.Println(parseLeadingInt("12x3.45xxx")) // 12
}

func isNumeric(token string) bool {
	_, err := strconv.ParseFloat(token, 64)
	return err == nil
}

func parseLeadingInt(s string) int {
	i, n := 0, len(s)
	for i < n && unicode.IsDigit(rune(s[i])) {
		i++
	}
	if i == 0 {
		return 0
	}
	v, _ := strconv.Atoi(s[:i])
	return v
}
