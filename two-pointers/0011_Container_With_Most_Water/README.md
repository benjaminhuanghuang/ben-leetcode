# 11. Container With Most Water

<https://leetcode.com/problems/container-with-most-water/>

Given n non-negative integers a1, a2, ..., an, where each represents a point at coordinate (i, ai). n vertical
lines are drawn such that the two endpoints of line i is at (i, ai) and (i, 0). Find two lines, which together
with x-axis forms a container, such that the container contains the most water.

Note: You may not slant the container.

## Think aloud

Step 1. Restate the problem

"So each element is the height of a vertical line at that index. I pick two lines, and together with the x-axis they form a container. The water level can't go above the shorter line, so the area is min(h[i], h[j]) * (j - i). I need the max over all pairs."

Step 2. Clarify

"Can I assume at least two elements? And heights are non-negative integers? And I just return the area, not the indices? Great."

Step 3. Brute force

"The obvious approach is to check every pair. That's O(n²) time, O(1) space. With n up to 10⁵ that's about 10¹⁰ operations, which is too slow, so I need something better."

Step 4. Key insight

"Let me start with the widest container, left at 0 and right at n − 1. Any other container will be narrower, so the only way to beat this is with a taller limiting height.

Now, which pointer do I move? Say the left line is shorter. It's the bottleneck. If I kept left fixed and moved right inward, the width would shrink and the height would still be capped by the left line. So every container that uses this left line is no better than the one I just measured. That means I can safely drop it and move left forward.

Same logic the other way: if the right side is shorter, I move right. If they're equal, I can move either one, because a better container would need both ends to be taller than this height.

Each step removes one line for good, so this is a single pass."

Step 5. Code

```js
function maxAreaBrute(height) {
  let best = 0;
  for (let i = 0; i < height.length; i++) {
    for (let j = i + 1; j < height.length; j++) {
      best = Math.max(best, Math.min(height[i], height[j]) * (j - i));
    }
  }
  return best;
}
```

Step 6. Dry run

"Let me trace [1, 8, 6, 2, 5, 4, 8, 3, 7].

L=0 (1), R=8 (7): area 1 × 8 = 8. Left is shorter, so L++.
L=1 (8), R=8 (7): area 7 × 7 = 49. Right is shorter, so R--.
L=1 (8), R=7 (3): area 3 × 6 = 18. R--.
L=1 (8), R=6 (8): area 8 × 5 = 40. They're equal, so R--.
…the rest are all smaller. The answer is 49."

Step 7. Complexity

Time is O(n), because the pointers move toward each other and each iteration moves one of them. Space is O(1).

Step 8. Edge cases

"Two elements: the loop runs once and returns that area. All zeros: returns 0. Equal heights at both ends: the tie case is handled by the else. To test, I'd also compare it against the brute force on random small arrays."

The interviewer will almost always ask "Why is it safe to move the shorter pointer?" The answer is Step 4: every container that uses the shorter line is no wider than the one you just measured, and its height is capped by that line. So none of them can be bigger, and you can drop that line.
