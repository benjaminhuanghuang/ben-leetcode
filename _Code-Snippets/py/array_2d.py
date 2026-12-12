# Fill with constant: list comprehension (nested)
rows, cols = 3, 4
matrix = [[0] * cols for _ in range(rows)]
print(matrix)

"""
Fill dynamically: nested comprehension using the row/col index
"""
matrix2 = [[r + c for c in range(cols)] for r in range(rows)]
print(matrix2)

"""-------
DP
-------"""
n = 10
dp = [[0] * n for _ in range(n)]

"""-------
Graph
-------"""
graph = [set() for _ in range(n)]

states = [[6] * 10 for _ in range(10)]

# Jagged/irregular rows are natural in Python since rows are independent lists
answer = [[0] * 5 for _ in range(10)]

# Function to create a 2D array and fill it
def create_2d_array(rows: int, cols: int, initial_value: int):
    return [[initial_value] * cols for _ in range(rows)]

"""
Wrong! [[0] * cols] * rows makes every row point to the SAME list object.
Modifying one element modifies all rows.
"""
wrong = [[0] * 4] * 3
wrong[0][0] = 99
print(wrong[1][0])  # 99 - bug!
