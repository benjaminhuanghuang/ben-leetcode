"""
collections.deque supports O(1) append/pop from both ends,
unlike list.pop(0)/list.insert(0, x), which are O(n).

append / pop     : add/remove from the end
appendleft / popleft : add/remove from the front
"""
from collections import deque

# Create an empty deque
dq = deque()

# Add elements to the end (append)
dq.append(1)
dq.append(2)

print(dq)  # Output: deque([1, 2])

# Add elements to the front (appendleft)
dq.appendleft(0)
print(dq)  # Output: deque([0, 1, 2])

# Remove elements from the front (popleft)
front_element = dq.popleft()
print(front_element)  # Output: 0
print(dq)  # Output: deque([1, 2])

# Remove elements from the end (pop)
last_element = dq.pop()
print(last_element)  # Output: 2
print(dq)  # Output: deque([1])
