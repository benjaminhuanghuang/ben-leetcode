"""
Using a list as a stack.
list.append()/list.pop() are both O(1) amortized and align well with stack operations.
"""

# Create an empty list to use as a stack
stack = []

# Push elements onto the stack
stack.append(1)
stack.append(2)
stack.append(3)

print(stack)  # Output: [1, 2, 3]

# Peek at the top element of the stack without removing it
peek = stack[-1]
print(peek)  # Output: 3

# Pop elements from the stack
popped_element1 = stack.pop()
print(popped_element1)  # Output: 3
print(stack)  # Output: [1, 2]

popped_element2 = stack.pop()
print(popped_element2)  # Output: 2
print(stack)  # Output: [1]

# Note: do NOT use list.pop(0) for a queue - that's O(n).
# For a FIFO queue or deque, use collections.deque instead (see deque_snippets.py).
