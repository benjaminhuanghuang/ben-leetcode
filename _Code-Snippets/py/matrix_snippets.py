# (row1, col1) and (row2, col2) are on the same diagonal
col1, row1, col2, row2 = 1, 1, 1, 1
# the angle is 45 degrees
attack = abs(col1 - col2) == abs(row1 - row2)

"""--------------------------------------------
cell is on the diagonal
Main Diagonal (Top-left to Bottom-right): row - col is constant
Anti-Diagonal (Top-right to Bottom-left): row + col is constant
--------------------------------------------"""
rows, cols = 3, 3
row, col = 1, 1
if row == col or row == cols - 1 - col:
    pass  # on the diagonal

# N*N matrix
def create_2d_matrix(rows: int, cols: int, default_value: int):
    return [[default_value] * cols for _ in range(rows)]

matrix = create_2d_matrix(rows, cols, 0)
