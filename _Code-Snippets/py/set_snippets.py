# Create a new set
my_set = set()

# Add values to the set
my_set.add(1)
my_set.add(2)
my_set.add(3)

# Check if a value exists in the set
print(3 in my_set)  # Output: True
print(6 in my_set)  # Output: False

# Create a set from a dict's values
braces_map = {"}": "{", "]": "[", ")": "("}
opening = set(braces_map.values())

# Set <--> list
nums = [1, 2, 4, 5, 8, 7]
array_set = set(nums)
# Convert set back to a list
unique_list = list(array_set)

# Char set from a string
char_set = set("hello world")
print(char_set)  # Output: {'h', 'e', 'l', 'o', ' ', 'w', 'r', 'd'} order not guaranteed

# set() has no insertion-order guarantee; use dict.fromkeys(...) to dedupe
# while preserving order (dicts are insertion-ordered since Python 3.7)
ordered_unique = list(dict.fromkeys(nums))
