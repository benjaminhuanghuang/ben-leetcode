import re

# string * N
s = "abc"
print(s * 3)  # abcabcabc

# Sort string
sorted_str = "".join(sorted(s))

# Replace character at specific index in a string (strings are immutable in Python)
def replace_char_at(s: str, index: int, replacement: str) -> str:
    if index < 0 or index >= len(s):
        raise IndexError("Index out of bounds")
    return s[:index] + replacement + s[index + 1:]

# Get char from ASCII code
print(chr(97))  # a
for k in range(26):
    print(chr(97 + k))  # a b c ... z

# Replace
s2 = ""
s2 = re.sub(r"[^a-zA-Z0-9]", "", s2).lower()

def is_only_letters(s: str) -> bool:
    return bool(re.fullmatch(r"[a-zA-Z]+", s))

def is_only_numbers(s: str) -> bool:
    return bool(re.fullmatch(r"[0-9]+", s))

def contains_letters_and_numbers(s: str) -> bool:
    return bool(re.search(r"[a-zA-Z]", s)) and bool(re.search(r"[0-9]", s))

def is_alphanumeric(s: str) -> bool:
    return bool(re.search(r"[a-zA-Z]", s)) or bool(re.search(r"[0-9]", s))

def is_alphanumeric2(c: str) -> bool:
    return ("a" <= c <= "z") or ("0" <= c <= "9")

# Python already has str.isalpha()/str.isdigit()/str.isalnum() built in;
# the regex helpers above mirror the JS-style approach.

"""--------------------------------
Convert a character to uppercase using ASCII values
---------------------------------"""
def to_upper_case_using_ascii(char: str) -> str:
    ascii_code = ord(char)
    # Check if the character is a lowercase letter (a-z)
    if 97 <= ascii_code <= 122:
        # Convert to uppercase by subtracting 32 from the ASCII code
        return chr(ascii_code - 32)
    # If the character is not a lowercase letter, return it as is
    return char

print(to_upper_case_using_ascii("a"))  # Output: 'A'
print(to_upper_case_using_ascii("z"))  # Output: 'Z'
print(to_upper_case_using_ascii("A"))  # Output: 'A'
print(to_upper_case_using_ascii("1"))  # Output: '1'

# split string / count whitespace-separated segments
def count_segments(s: str) -> int:
    return len(s.split())

print(count_segments("Hello, my name is John"))  # 5

# lowercase <-> uppercase via XOR bit trick (strings are immutable, so use a list)
S = ["a", "b", "c"]
i = 0
S[i] = chr(ord(S[i]) ^ (1 << 5))
# Backtrack
S[i] = chr(ord(S[i]) ^ (1 << 5))
