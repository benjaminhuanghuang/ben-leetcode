# 53. Maximum Subarray

Difficulty: Easy

<https://leetcode.com/problems/maximum-subarray/>

Find the contiguous subarray within an array (containing at least one number) which has the largest sum.

For example, given the array [-2,1,-3,4,-1,2,1,-5,4],
the contiguous subarray [4,-1,2,1] has the largest sum = 6

Hints:
    nums[i] = max(nums[i - 1] + nums[i], nums[i])

## Think aloud

Step 1. Clarify the problem

"So I'm given an integer array, and I need to find the contiguous subarray with the largest sum, and return that sum. Let me check a few things first.
Can the array be empty? ... Okay, it has at least one element.

Can it contain negative numbers? ... Yes. So if everything is negative, the answer is just the largest single element, not zero, because the subarray has to contain at least one element. I'll keep that edge case in mind.
And I only need the sum, not the indices? ... Got it."

Step 2. Start with brute force

The most straightforward approach is to try every subarray. I pick a start index i, then extend the end index j from i to the end, keeping a running sum, and track the max.

That's O(n²) time and O(1) space. It works, but I think we can do better, because we're recomputing a lot of overlapping information."

Step 3. Find the key insight

Let me think about it differently. Instead of asking 'what's the best subarray overall,' let me ask: what's the best subarray that ends exactly at index i?
If I know the best sum ending at i-1, then for index i I really only have two choices. Either I extend that previous subarray by adding nums[i], or I throw it away and start fresh from nums[i].
And when would I throw it away? When the previous sum is negative, because carrying a negative sum forward can only make things worse.

So the recurrence is: current equals max of nums[i] and current plus nums[i]. And the answer is the max of current across all positions.

Since each step only depends on the previous one, I don't need a whole DP array. Two variables are enough. This is Kadane's algorithm."

Step 4. Write the code, narrating as you go

"I'll initialize both cur and best to nums[0], not zero, because of the all-negatives case I mentioned."

```ts
function maxSubArray(nums: number[]): number {
  let cur = nums[0];
  let best = nums[0];

  for (let i = 1; i < nums.length; i++) {
    cur = Math.max(nums[i], cur + nums[i]);
    best = Math.max(best, cur);
  }

  return best;
}
```

"Then I loop from index 1. At each step, I decide whether to extend or restart, and then update the global best."

Step 5. Walk through an example

"Let me trace through [-2, 1, -3, 4, -1, 2, 1, -5, 4].

Start: cur is -2, best is -2.
At 1: extending gives -1, restarting gives 1, so restart. cur is 1, best is 1.
At -3: extending gives -2, which beats -3. cur is -2.
At 4: extending gives 2, restarting gives 4, so restart. cur is 4, best is 4.
Then -1 gives 3, 2 gives 5, 1 gives 6. Best is now 6.
-5 drops it to 1, and 4 brings it to 5, but best stays 6.

So the answer is 6, from the subarray [4, -1, 2, 1]. That matches."

Step 6. Check edge cases

Let me sanity-check a couple of edge cases.

Single element, like [5]: the loop doesn't run, and I return 5. Good.

All negatives, like [-3, -1, -2]: cur goes -3, then -1 (restart), then -2... wait, -1 plus -2 is -3, and restarting gives -2, so cur is -2.
