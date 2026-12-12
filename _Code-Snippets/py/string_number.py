# Helper function to check if a string is a numeric value.
def is_numeric(token: str) -> bool:
    try:
        float(token)
        return True
    except ValueError:
        return False

# Unlike JS's parseFloat/parseInt, Python's float()/int() raise ValueError
# if ANY part of the string is not a valid number - they do not stop early.
s = "123"
num = int(s)
print(num)  # 123

num2 = float("123.45")
print(num2)  # 123.45

try:
    float("12x3.45xxx")  # raises ValueError
except ValueError:
    pass

# Manual partial parse: stop at the first non-digit character
# (equivalent to JS's parseFloat("12x3.45xxx") -> 12)
def parse_leading_int(s: str) -> int:
    i, n = 0, len(s)
    while i < n and s[i].isdigit():
        i += 1
    return int(s[:i]) if i > 0 else 0

print(parse_leading_int("12x3.45xxx"))  # 12
