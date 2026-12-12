package main

import (
	"fmt"
	"regexp"
	"sort"
	"strings"
)

func main() {
	// string * N
	s := "abc"
	fmt.Println(strings.Repeat(s, 3)) // abcabcabc

	// Sort string
	chars := []byte(s)
	sort.Slice(chars, func(a, b int) bool { return chars[a] < chars[b] })
	sortedStr := string(chars)
	_ = sortedStr

	// Replace character at specific index in a string (strings are immutable in Go)
	fmt.Println(replaceCharAt(s, 1, "x")) // axc

	// Get char from ASCII code
	fmt.Println(string(rune(97))) // a
	for k := 0; k < 26; k++ {
		fmt.Println(string(rune(97 + k))) // a b c ... z
	}

	// Replace
	s2 := ""
	nonAlnum := regexp.MustCompile(`[^a-zA-Z0-9]`)
	s2 = strings.ToLower(nonAlnum.ReplaceAllString(s2, ""))
	_ = s2

	fmt.Println(toUpperCaseUsingASCII('a')) // Output: 'A'
	fmt.Println(toUpperCaseUsingASCII('z')) // Output: 'Z'
	fmt.Println(toUpperCaseUsingASCII('A')) // Output: 'A'
	fmt.Println(toUpperCaseUsingASCII('1')) // Output: '1'

	// split string / count whitespace-separated segments
	fmt.Println(countSegments("Hello, my name is John")) // 5

	// lowercase <-> uppercase via XOR bit trick
	S := []byte("abc")
	i := 0
	S[i] = S[i] ^ (1 << 5)
	// Backtrack
	S[i] = S[i] ^ (1 << 5)
}

var onlyLetters = regexp.MustCompile(`^[a-zA-Z]+$`)
var onlyNumbers = regexp.MustCompile(`^[0-9]+$`)
var hasLetter = regexp.MustCompile(`[a-zA-Z]`)
var hasNumber = regexp.MustCompile(`[0-9]`)

func isOnlyLetters(s string) bool {
	return onlyLetters.MatchString(s)
}

func isOnlyNumbers(s string) bool {
	return onlyNumbers.MatchString(s)
}

func containsLettersAndNumbers(s string) bool {
	return hasLetter.MatchString(s) && hasNumber.MatchString(s)
}

func isAlphanumeric(s string) bool {
	return hasLetter.MatchString(s) || hasNumber.MatchString(s)
}

func isAlphanumeric2(c byte) bool {
	return (c >= 'a' && c <= 'z') || (c >= '0' && c <= '9')
}

func replaceCharAt(s string, index int, replacement string) string {
	if index < 0 || index >= len(s) {
		panic("index out of bounds")
	}
	return s[:index] + replacement + s[index+1:]
}

// Convert a character to uppercase using ASCII values.
func toUpperCaseUsingASCII(c byte) byte {
	// Check if the character is a lowercase letter (a-z)
	if c >= 'a' && c <= 'z' {
		// Convert to uppercase by subtracting 32 from the ASCII code
		return c - 32
	}
	// If the character is not a lowercase letter, return it as is
	return c
}

func countSegments(s string) int {
	return len(strings.Fields(s))
}
