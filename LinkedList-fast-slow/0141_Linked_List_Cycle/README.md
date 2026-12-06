# 141. Linked List Cycle

Difficulty: Easy

<https://leetcode.com/problems/linked-list-cycle>

Given a linked list, determine if it has a cycle in it.

Follow up:
Can you solve it without using extra space?

## Think aloud

Step 1. Restate the problem

I'm given the head of a singly linked list. I need to return true if some node's next pointer eventually points back to an earlier node, which forms a cycle. Otherwise, if I reach null, I return false.

Step 2. Clarify

Can the head be null? Then I just return false. Do I only need a boolean, not the node where the cycle starts? And am I allowed to modify the list? I'll assume no.

Step 3. Brute force: Hash Set

The straightforward way is to walk the list and store every node I visit in a Set. If I see a node that's already in the set, there's a cycle. If I hit null, there isn't. That's O(n) time but O(n) space. The follow-up usually asks for O(1) space, so let me think about that.

Step 4. Key insight: Floyd's tortoise and hare

I'll use two pointers: slow moves one step at a time, and fast moves two steps.

If there's no cycle, fast reaches null first and I'm done.

If there is a cycle, both pointers eventually end up inside it. Once they're both in the loop, fast gains exactly one node on slow every iteration. So the gap between them shrinks by one each step, which means it has to hit zero. Fast can't jump over slow, because the gap goes down by exactly one each time. So they're guaranteed to meet.

Step 5. Code

```js
function hasCycle(head) {
  let slow = head;
  let fast = head;

  // fast checks both fast and fast.next, since it moves two steps
  while (fast !== null && fast.next !== null) {
    slow = slow.next;
    fast = fast.next.next;
    if (slow === fast) return true; // compare node references, not values
  }
  return false;
}
```

Step 6. Dry run / Walk through an example

Let me trace 3 → 2 → 0 → -4, where -4 points back to 2.

Start: slow = 3, fast = 3.
Iteration 1: slow = 2, fast = 0.
Iteration 2: slow = 0, fast = 2 (fast went -4 → 2).
Iteration 3: slow = -4, fast = -4 (fast went 0 → -4). They meet, so I return true.

Now without a cycle, 1 → 2 → null: fast goes from 1 to null, the loop exits, and I return false.

Step 7. Complexity

Time is O(n). Without a cycle, fast reaches the end in n/2 steps. With a cycle, slow enters the loop within n steps, and then fast catches it in less than one full lap. Space is O(1), just two pointers.

Step 8. Edge cases

An empty list: fast is null, so I return false. A single node with no cycle: fast.next is null, so false. A single node pointing to itself: slow and fast are both back on that node after one iteration, so true. Also, I compare node references with ===, not values, because different nodes can have the same value.

The interviewer will likely ask: Why are slow and fast guaranteed to meet? Couldn't fast skip over slow? The answer: once both are inside the cycle, fast closes the gap by exactly one node per iteration, so the gap goes k, k−1, …, 1, 0 and never skips zero.

A common follow-up is LeetCode 142: Return the node where the cycle starts. After they meet, reset one pointer to head and move both one step at a time. They meet again at the cycle entrance, because the distance from head to the entrance equals the distance from the meeting point to the entrance, modulo the cycle length.
