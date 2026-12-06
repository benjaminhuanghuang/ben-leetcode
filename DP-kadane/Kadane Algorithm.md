# Kadane' Algorithm

Kadane's Algorithm is an efficient algorithm to find the maximum sum of a contiguous subarray within a one-dimensional numeric array.

It operates in O(n) time complexity, making it highly efficient for this problem.
Space complexity is O(1)

## DP State

dp[i] = 以 nums[i] 结尾的最大子数组和

## State Transition

对于每个位置，有两种选择：

- 从当前位置重新开始一个 subarray。
- 接着之前的 subarray 继续累加。

dp[i] = max(nums[i], dp[i-1] + nums[i])

## explanation of Kadane's Algorithm

- Initialization:

Initialize two variables: `maxEndingHere` and `maxSoFar`.
Set both to the first element of the array.

- Iterate through the array:

For each element in the array (starting from the second element):
Update maxEndingHere to be the maximum of the current element alone or the current element added to maxEndingHere.
Update maxSoFar to be the maximum of maxSoFar and maxEndingHere.

- Return the result:

maxSoFar will hold the maximum sum of a contiguous subarray.
