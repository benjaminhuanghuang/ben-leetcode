# Create a dict (Python's dict is insertion-ordered since 3.7)
my_map = {}

# Adding entries to the dict
my_map["one"] = 1
my_map["two"] = 2
my_map["three"] = 3

# Accessing values from the dict
print(my_map["two"])  # Output: 2

# Create a dict from key-value pairs
my_map3 = dict([
    ("key1", "value1"),
    ("key2", "value2"),
    ("key3", "value3"),
])

# Accessing values in the dict
print(my_map3["key1"])  # Output: 'value1'

# .values() / .keys() return views, not copies
values = my_map.values()
keys = my_map.keys()

# Check if a key exists in the dict
print("key1" in my_map)  # Output: False
print("one" in my_map)  # Output: True

# Get default value if key doesn't exist
my_map.get("keyN", 0)

"""------------------------------------
Iterating over a dict
------------------------------------"""
m = {}
m["one"] = 1
m["two"] = 2
m["three"] = 3

for key, value in m.items():
    print(f"Key: {key}, Value: {value}")

"""------------------------------------
Word Pattern style lookups
------------------------------------"""
roman_to_int_map = {"I": 1, "V": 5, "X": 10, "L": 50, "C": 100, "D": 500, "M": 1000}
roman_str = "IVX"
curr = roman_to_int_map[roman_str[1]]

st_map = {}
if "a" not in st_map:
    # if 'a' is not in the map, add it
    st_map["a"] = "b"

# Use a defaultdict or .get(key, 0) + 1 for frequency counts
char_freq = {}
char_freq["a"] = char_freq.get("a", 0) + 1

from collections import defaultdict
char_freq2 = defaultdict(int)
char_freq2["a"] += 1

"""------------------------------------
Get the "first" key
dict preserves insertion order since Python 3.7, so this is well-defined.
------------------------------------"""
word_count = {}
word_count["one"] = 1
word_count["two"] = 2
word_count["three"] = 3

first_key = next(iter(word_count))
