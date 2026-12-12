from functools import reduce

nums = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]
mid = 8

# Calculate the count of numbers that are greater than or equal to mid
count = reduce(lambda acc, v: acc + (1 if v >= mid else 0), nums, 0)

total = reduce(lambda acc, v: acc + v, nums, 0)

# Equivalent, more idiomatic in Python: sum() with a generator expression
count2 = sum(1 for x in nums if x >= mid)
total2 = sum(nums)
