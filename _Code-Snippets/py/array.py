from functools import reduce

# Create list from another iterable (dict values)
brace_map = {"}": "{", "]": "[", ")": "("}
opening_braces = list(brace_map.values())

# Create list and fill with value
dp = [0] * 10

# 2D list fill
rows, cols = 10, 9
visited = [[False] * cols for _ in range(rows)]

nums = [1, 2, 3]
used = [False] * len(nums)

# Is element included in list?
if "(" in opening_braces:
    pass  # if is open brace

# loop through value, index
target = 9
for i, v in enumerate(nums):
    pass

# Sort
# Sort numbers
coins = [1, 2, 3]
coins.sort(reverse=True)  # descending
coins.sort(key=lambda x: -x)  # equivalent, custom key

# Sort string
s = "javascript"
sorted_str = "".join(sorted(s))
print(sorted_str)  # Output: "aacijprstv"

# Sort strings by element length
strings_array = ["apple", "banana", "pear", "grapefruit", "orange"]
strings_array.sort(key=len)
# Sort by length first, then alphabetically
strings_array.sort(key=lambda w: (len(w), w))

# Sum
numbers = [1, 2, 3, 4, 5]
total = sum(numbers)
print(total)  # Output: 15
total2 = reduce(lambda acc, cur: acc + cur, numbers, 0)

# Max
max_val = max(nums)
