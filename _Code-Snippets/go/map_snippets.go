package main

import "fmt"

func main() {
	// Create a map and add entries
	myMap := make(map[string]int)
	myMap["one"] = 1
	myMap["two"] = 2
	myMap["three"] = 3

	// Accessing values from the map
	fmt.Println(myMap["two"]) // Output: 2

	// Create a map from a literal
	myMap3 := map[string]string{
		"key1": "value1",
		"key2": "value2",
		"key3": "value3",
	}
	fmt.Println(myMap3["key1"]) // Output: 'value1'

	// Check if a key exists: the two-value form, not just myMap[key]
	// IMPORTANT: myMap["missing"] returns the zero value (0, "", etc.),
	// not nil/undefined, so you cannot distinguish "absent" from "zero value"
	// without the ", ok" form.
	_, ok := myMap["key1"]
	fmt.Println(ok) // Output: false
	_, ok = myMap["one"]
	fmt.Println(ok) // Output: true

	// Get default value if key doesn't exist
	val, ok := myMap["keyN"]
	if !ok {
		val = 0
	}
	_ = val

	/*------------------------------------
	Iterating over a map
	Note: Go deliberately randomizes map iteration order.
	------------------------------------*/
	for key, value := range myMap {
		fmt.Printf("Key: %s, Value: %d\n", key, value)
	}

	/*------------------------------------
	Word Pattern style lookups
	------------------------------------*/
	romanToIntMap := map[byte]int{'I': 1, 'V': 5, 'X': 10, 'L': 50, 'C': 100, 'D': 500, 'M': 1000}
	romanStr := "IVX"
	curr := romanToIntMap[romanStr[1]]
	_ = curr

	stMap := make(map[byte]byte)
	if _, exists := stMap['a']; !exists {
		// if 'a' is not in the map, add it
		stMap['a'] = 'b'
	}

	// Frequency counts: zero value (0) makes += safe without an existence check
	charFreq := make(map[byte]int)
	charFreq['a']++

	/*------------------------------------
	Get the "first" key
	Maps in Go have NO defined order - there is no reliable "first" key.
	Use a slice of keys alongside the map, or an ordered map library,
	if insertion order matters.
	------------------------------------*/
	wordCount := make(map[string]int)
	wordCount["one"] = 1
	wordCount["two"] = 2
	wordCount["three"] = 3

	var firstKey string
	for k := range wordCount {
		firstKey = k
		break // arbitrary - not the "first inserted" key
	}
	_ = firstKey
}
