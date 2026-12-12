def is_even(n: int) -> bool:
    return not (n & 1)

print(is_even(4))  # True
print(is_even(5))  # False
