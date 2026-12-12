package main

import (
	"container/list"
	"fmt"
)

func main() {
	/*
		Go has no built-in Deque type. container/list (doubly linked list)
		or a slice (with the caveat that removing from the front is O(n)
		unless you track an offset) both work.

		PushBack / Remove(Back)   : add/remove from the end
		PushFront / Remove(Front) : add/remove from the front
	*/

	// Create an empty deque
	dq := list.New()

	// Add elements to the end
	dq.PushBack(1)
	dq.PushBack(2)
	printList(dq) // Output: [1 2]

	// Add elements to the front
	dq.PushFront(0)
	printList(dq) // Output: [0 1 2]

	// Remove elements from the front
	frontElement := dq.Front()
	dq.Remove(frontElement)
	fmt.Println(frontElement.Value) // Output: 0
	printList(dq)                   // Output: [1 2]

	// Remove elements from the end
	lastElement := dq.Back()
	dq.Remove(lastElement)
	fmt.Println(lastElement.Value) // Output: 2
	printList(dq)                  // Output: [1]
}

func printList(l *list.List) {
	vals := make([]int, 0, l.Len())
	for e := l.Front(); e != nil; e = e.Next() {
		vals = append(vals, e.Value.(int))
	}
	fmt.Println(vals)
}
