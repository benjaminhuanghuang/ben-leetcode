import random

# Random index in the list
lst = [1, 2, 3, 4, 5]
v = random.choice(lst)  # directly picks an element
v2 = lst[random.randrange(len(lst))]  # equivalent, by index

# [0, 1)
print(random.random())

# 0 to 9
random_int = random.randrange(10)

# 1 to 10
random_int = random.randint(1, 10)  # randint is inclusive on both ends

# N to M (inclusive)
N, M = 20, 30
random_int = random.randint(N, M)
