# Data Structures & Algorithms — Amazon SDE II Interview Prep

## How to Use This Repository

This repo is designed for **pattern-based learning**. The goal is not to memorize solutions, but to:

1. **Recognize** the pattern from the problem statement
2. **Recall** the template/steps for that pattern
3. **Adapt** the template to the specific problem
4. **Explain** your thought process clearly during the interview

---

## The 5-Step Interview Framework

```
1. CLARIFY  → Ask about constraints, edge cases, input size
2. PATTERN  → Identify which pattern applies (see cheat sheet below)
3. APPROACH → Explain your high-level approach before coding
4. CODE     → Write clean code with good variable names
5. VERIFY   → Walk through an example, discuss time/space complexity
```

---

## Pattern Recognition Cheat Sheet

### When you see → Use this pattern

| Trigger Words in Problem | Pattern | Key Data Structure |
|---|---|---|
| "sorted array" + "find pair/target" | Two Pointers (converging) | Array |
| "subarray" + "sum/length" + "contiguous" | Sliding Window | Array + variables |
| "substring" + "unique/no repeating" | Sliding Window + HashSet | HashSet |
| "frequency" / "count" / "anagram" / "group by" | HashMap Counting | HashMap |
| "find complement" / "two sum" / "pair exists" | HashMap Lookup | HashMap |
| "matching brackets" / "valid nesting" / "undo" | Stack | Stack |
| "k-th largest/smallest" / "top k" / "stream" | Heap (PriorityQueue) | Min/Max Heap |
| "minimum/maximum" + "optimal" + "choices" | Dynamic Programming | dp[] array |
| "all combinations/permutations/subsets" | Backtracking | Recursion + list |
| "shortest path" / "level by level" / "min steps" | BFS | Queue |
| "connected components" / "island" / "path exists" | DFS | Recursion/Stack |
| "sorted" + "O(log n)" / "search" + "rotated" | Binary Search | Array |
| "linked list" + "cycle/middle/intersection" | Fast & Slow Pointers | Two pointers |
| "prefix/autocomplete" / "dictionary" / "wildcard" | Trie | TrieNode tree |
| "intervals" / "overlapping" / "merge" / "schedule" | Sort + Heap or Sweep Line | PriorityQueue |
| "dependency order" / "prerequisites" | Topological Sort | Queue + indegree[] |
| "cache" / "evict oldest" / "recent" | HashMap + Doubly Linked List | LRU design |
| "maximum in window" / "next greater element" | Monotonic Deque/Stack | Deque |
| "product except self" / "running sum" | Prefix/Suffix arrays | Extra arrays |

---

## Algorithms by Pattern (Detailed)

---

### 1. Two Pointers

**When to use:** Sorted arrays, finding pairs, in-place operations, palindromes.

**Template:**
```
left = 0, right = end
while left < right:
    if condition met → record answer
    if need bigger → move left right
    if need smaller → move right left
```

**Problems in this file:**
| Problem | LeetCode | Key Insight |
|---|---|---|
| Three Sum | #15 | Fix one, two-pointer on rest. Skip duplicates. |
| Two Sum II (sorted) | #167 | Classic converging pointers |
| Sorted Squares | #977 | Fill result from end (largest squares at edges) |
| Container With Most Water | #11 | Move shorter line inward |
| Trapping Rain Water | #42 | Track leftMax/rightMax, advance shorter side |
| Remove Duplicates | #26 | Slow/fast pointer, overwrite in-place |
| Reverse String | #344 | Swap from both ends |

**Amazon frequency:** Very High. Two Pointers shows up in ~30% of coding rounds.

---

### 2. Sliding Window

**When to use:** Contiguous subarray/substring problems, optimization over subarrays.

**Two variants:**

**Fixed-size window:**
```
1. Compute initial window sum (first k elements)
2. Slide: add right element, remove left element
3. Track max/min
```

**Variable-size window:**
```
1. Expand right pointer (grow window)
2. When window invalid → shrink left pointer
3. Track best valid window
```

**Problems in this file:**
| Problem | LeetCode | Key Insight |
|---|---|---|
| Max Sum Subarray of Size K | — | Fixed window, slide and track max |
| Min Size Subarray Sum | #209 | Variable window, shrink when sum >= target |
| Longest Substring Without Repeating | #3 | Variable window + HashSet for uniqueness |
| Minimum Window Substring | #76 | Variable window + two HashMaps, shrink when valid |
| Sliding Window Maximum | #239 | Monotonic deque for O(1) max lookup |

**Amazon frequency:** Very High. Especially #3, #76, and #209.

---

### 3. HashMap / HashSet

**When to use:** O(1) lookup needed, counting frequencies, finding complements.

**Problems in this file:**
| Problem | LeetCode | Key Insight |
|---|---|---|
| Two Sum | #1 | Store value→index, check complement |
| Group Anagrams | #49 | Sorted string as key |
| Majority Element | #169 | Count frequencies, find > n/2 |
| Sum of Unique Elements | #1748 | Count, sum those with count=1 |
| Valid Anagram | #242 | Sort both or count chars |

**Amazon frequency:** Very High. Two Sum is asked in ~20% of phone screens.

---

### 4. Stack

**When to use:** Matching pairs, undo operations, monotonic sequences, expression evaluation.

**Problems in this file:**
| Problem | LeetCode | Key Insight |
|---|---|---|
| Valid Parentheses | #20 | Push open, pop and match close |
| Min Stack | #155 | Parallel min stack tracks minimum at each state |

**Amazon frequency:** High. Valid Parentheses is a warm-up favorite.

---

### 5. Heap / Priority Queue

**When to use:** Top-K problems, streaming data, scheduling, merge K sorted things.

**Problems in this file:**
| Problem | LeetCode | Key Insight |
|---|---|---|
| Top K Frequent Elements | #347 | Count freq + min-heap of size k |
| Kth Largest Element | #215 | Min-heap of size k OR Quickselect O(n) avg |
| Meeting Rooms II | #253 | Min-heap of end times = active rooms |
| Merge K Sorted Lists | #23 | Can also use min-heap of k list heads |

**Amazon frequency:** Very High. Meeting Rooms II and Kth Largest map directly to Amazon systems.

---

### 6. Linked List

**When to use:** In-place operations, cycle detection, merge operations.

**Key patterns:**
- **Fast/Slow pointers:** cycle detection, find middle
- **Dummy head:** simplifies edge cases in merge/insert
- **Reverse:** prev/current/next pointer dance

**Problems in this file:**
| Problem | LeetCode | Key Insight |
|---|---|---|
| Has Cycle | #141 | Fast catches slow if cycle exists |
| Middle Node | #876 | When fast reaches end, slow is at middle |
| Reverse Linked List | #206 | prev=null, redirect current.next to prev |
| Merge Two Sorted Lists | #21 | Compare heads, advance smaller |
| Merge K Sorted Lists | #23 | Divide and conquer pairwise merge |

**Amazon frequency:** High. Reverse and Merge are building blocks for harder problems.

---

### 7. Binary Search

**When to use:** Sorted data, O(log n) requirement, search space reduction.

**Template:**
```
left = 0, right = n-1
while left <= right:
    mid = left + (right - left) / 2  // avoid overflow!
    if arr[mid] == target → return mid
    if arr[mid] < target → left = mid + 1
    else → right = mid - 1
```

**Problems in this file:**
| Problem | LeetCode | Key Insight |
|---|---|---|
| Binary Search | #704 | Classic template |
| Search in Rotated Sorted Array | #33 | Identify sorted half, check if target is in range |

**Amazon frequency:** High. Rotated array (#33) is a top Amazon pick — tests true understanding.

---

### 8. Trees (DFS/BFS)

**When to use:** Hierarchical data, path problems, level-order operations.

**Key patterns:**
- **DFS (recursive):** LCA, validate BST, diameter, max depth
- **BFS (queue):** level order, right side view, zigzag

**Problems in this file:**
| Problem | LeetCode | Key Insight |
|---|---|---|
| Lowest Common Ancestor | #236 | Recurse left/right, first node where both found |
| Level Order Traversal | #102 | BFS with queue, process level by level |
| Serialize/Deserialize | #297 | Preorder + "null" markers for unique encoding |

**Amazon frequency:** Very High. LCA and Level Order are top picks.

---

### 9. Graph (BFS/DFS)

**When to use:** Connected components, shortest path, traversal, grid problems.

**Problems in this file:**
| Problem | LeetCode | Key Insight |
|---|---|---|
| BFS | — | Queue + visited set, level by level |
| DFS | — | Recursion + visited set, go deep first |
| Number of Islands | #200 | DFS/BFS on grid, sink visited land |

**Amazon frequency:** Very High. Number of Islands is a top-5 Amazon question.

---

### 10. Dynamic Programming

**When to use:** Optimal substructure + overlapping subproblems, "minimum/maximum/count ways".

**How to identify DP:**
1. Can I break this into smaller subproblems?
2. Do subproblems overlap (same computation repeated)?
3. Is there an optimal substructure (optimal solution uses optimal sub-solutions)?

**Problems in this file:**
| Problem | LeetCode | Key Insight |
|---|---|---|
| Fibonacci | #509 | dp[i] = dp[i-1] + dp[i-2] |
| Climbing Stairs | #70 | Same as Fibonacci! |
| Coin Change | #322 | dp[i] = min(dp[i-coin]+1) for all coins |
| Max Subarray (Kadane) | #53 | dp[i] = max(nums[i], dp[i-1]+nums[i]) |
| LCS | #1143 | 2D DP, match → diagonal+1, else max(left,up) |
| Longest Palindromic Substring | #5 | Expand around center (not classic DP table) |

**Amazon frequency:** Very High. Coin Change and Kadane's are favorites.

---

### 11. Backtracking

**When to use:** "Generate all", "find all combinations/permutations", constraint satisfaction.

**Template:**
```
backtrack(result, current, choices, start):
    if goal reached → add current to result
    for i from start to end:
        make choice (add to current)
        backtrack(result, current, choices, i+1)  // or i for reuse
        undo choice (remove from current)
```

**Problems in this file:**
| Problem | LeetCode | Key Insight |
|---|---|---|
| Subsets | #78 | Include/exclude each element |
| Permutations | #46 | Try all unused elements at each position |
| Word Search | #79 | DFS on grid with backtracking (unmark visited) |

**Amazon frequency:** High. Word Search and Permutations are common.

---

### 12. Trie (Prefix Tree)

**When to use:** Prefix matching, autocomplete, dictionary with wildcards, word search.

**Structure:**
```
TrieNode:
    children[26]     // one slot per letter
    isEndOfWord      // marks complete words
```

**Problems in this file:**
| Problem | LeetCode | Key Insight |
|---|---|---|
| Word Dictionary | #211 | Trie + DFS for '.' wildcard matching |

**Amazon frequency:** High. Autocomplete is literally an Amazon product feature.

---

### 13. Intervals

**When to use:** Scheduling, overlapping ranges, merge operations.

**Key insight:** Almost always sort by start time first.

**Problems in this file:**
| Problem | LeetCode | Key Insight |
|---|---|---|
| Meeting Rooms II | #253 | Sort by start + min-heap of end times |
| Meeting Rooms II (sweep) | #253 | Separate starts/ends, count concurrent |

**Amazon frequency:** Very High. Scheduling = Amazon's core business (delivery, warehouse).

---

### 14. Design Problems

**When to use:** "Design a data structure that supports X in O(1)".

**Problems in this file:**
| Problem | LeetCode | Key Insight |
|---|---|---|
| LRU Cache | #146 | HashMap + Doubly Linked List |
| Min Stack | #155 | Parallel stack tracking minimums |
| Word Dictionary | #211 | Trie with DFS search |

**Amazon frequency:** Very High. LRU Cache is asked in ~15% of Amazon interviews.

---

## Top 15 Most Asked at Amazon SDE II (Ranked)

Based on frequency data from LeetCode discuss, Blind, and interview reports:

| Rank | Problem | Pattern | Why Amazon Asks It |
|---|---|---|---|
| 1 | Number of Islands (#200) | DFS/BFS Grid | Maps to warehouse/delivery zones |
| 2 | LRU Cache (#146) | Design | Core to caching systems at scale |
| 3 | Two Sum (#1) | HashMap | Warm-up, tests basic problem solving |
| 4 | Meeting Rooms II (#253) | Intervals + Heap | Scheduling = Amazon's business |
| 5 | Search in Rotated Sorted Array (#33) | Modified Binary Search | Tests deep understanding beyond templates |
| 6 | Minimum Window Substring (#76) | Sliding Window + HashMap | Hardest sliding window, proves pattern mastery |
| 7 | Longest Substring Without Repeating (#3) | Sliding Window | String processing at scale |
| 8 | Kth Largest Element (#215) | Quickselect / Heap | Streaming analytics, partial sorting |
| 9 | Top K Frequent Elements (#347) | Heap | Data analytics, recommendations |
| 10 | Coin Change (#322) | DP | Optimization problems |
| 11 | Trapping Rain Water (#42) | Two Pointers | Tests algorithmic thinking |
| 12 | Product of Array Except Self (#238) | Prefix/Suffix | Tests clever O(n) thinking |
| 13 | Group Anagrams (#49) | HashMap | String grouping/categorization |
| 14 | Word Search (#79) | Backtracking | Grid exploration |
| 15 | Serialize/Deserialize Tree (#297) | Tree DFS | Data serialization (APIs, storage) |

---

## How to Study (Recommended Order)

### Week 1: Foundation Patterns
1. Two Sum (HashMap)
2. Valid Parentheses (Stack)
3. Binary Search
4. Reverse Linked List
5. Merge Two Sorted Lists
6. Maximum Depth of Binary Tree

### Week 2: Core Patterns
7. Longest Substring Without Repeating (Sliding Window)
8. Three Sum (Two Pointers)
9. Number of Islands (DFS Grid)
10. Coin Change (DP)
11. BFS / Level Order Traversal
12. Top K Frequent Elements (Heap)

### Week 3: Amazon Favorites
13. LRU Cache (Design)
14. Meeting Rooms II (Intervals)
15. Search in Rotated Sorted Array (Modified Binary Search)
16. Minimum Window Substring (Advanced Sliding Window)
17. Kth Largest Element (Quickselect / Heap)
18. Group Anagrams (HashMap)
19. Product of Array Except Self (Prefix/Suffix)
20. Word Search (Backtracking)
21. Trapping Rain Water (Two Pointers)

### Week 4: Advanced + Polish
22. Merge K Sorted Lists (Divide & Conquer)
23. Sliding Window Maximum (Monotonic Deque)
24. Serialize/Deserialize Tree
25. Subsets + Permutations (Backtracking)
26. LCS (2D DP)
27. Word Dictionary / Trie
28. Longest Palindromic Substring

---

## Explaining Algorithms in Interviews

Use this structure when explaining your approach:

```
"I notice this problem is asking for [X], which suggests [PATTERN].

My approach:
1. [High-level step 1]
2. [High-level step 2]
3. [High-level step 3]

The time complexity will be O(___) because ___
The space complexity will be O(___) because ___

Let me code this up..."
```

### Example explanation for Meeting Rooms II:

> "I notice this is an interval scheduling problem asking for minimum resources.
> This suggests sorting by start time and using a min-heap to track active meetings.
>
> My approach:
> 1. Sort meetings by start time
> 2. Use a min-heap storing end times of active meetings
> 3. For each meeting: if it starts after the earliest ending meeting, reuse that room; otherwise allocate a new one
>
> The heap size at the end equals the minimum rooms needed.
> Time: O(n log n) for sorting and heap operations.
> Space: O(n) for the heap in the worst case."

---

## Common Follow-Up Questions

| After solving... | They might ask... |
|---|---|
| Two Sum | "What if the array is sorted?" (Two pointers) |
| Number of Islands | "What if we can't modify the grid?" (visited array) |
| LRU Cache | "How would you make this thread-safe?" (ConcurrentHashMap + locks) |
| Meeting Rooms II | "What if we also need to know WHICH room?" (store room ID in heap) |
| Coin Change | "What if we need the actual coins used?" (backtrack from dp array) |
| BFS | "What if edges have weights?" (Dijkstra's algorithm) |
| Sliding Window | "What about the minimum window substring?" (#76, harder variant) |
| Minimum Window Substring | "What if we need all minimum windows?" (collect all with same length) |
| Trie | "How would you implement autocomplete with ranking?" (Trie + frequency) |
| Search in Rotated Sorted Array | "What if there are duplicates?" (#81, worst case O(n)) |
| Kth Largest Element | "What if data is streaming?" (Use heap, can't use Quickselect) |
| Kth Largest Element | "Quickselect vs Heap tradeoffs?" (QS: O(n) avg but O(n²) worst; Heap: O(n log k) guaranteed) |

---

## Key Complexity Reference

| Pattern | Time | Space |
|---|---|---|
| Two Pointers | O(n) | O(1) |
| Sliding Window | O(n) | O(k) window size |
| HashMap Lookup | O(n) | O(n) |
| Stack | O(n) | O(n) |
| Heap (Top K) | O(n log k) | O(k) |
| Quickselect (Kth) | O(n) avg, O(n²) worst | O(1) |
| Binary Search | O(log n) | O(1) |
| Modified Binary Search | O(log n) | O(1) |
| DFS/BFS (graph) | O(V + E) | O(V) |
| DFS (grid) | O(m × n) | O(m × n) |
| DP (1D) | O(n) or O(n × m) | O(n) |
| DP (2D) | O(m × n) | O(m × n) |
| Backtracking | O(2^n) or O(n!) | O(n) |
| Trie | O(L) per operation | O(N × L) |
| Sort + Heap (intervals) | O(n log n) | O(n) |
| Merge Sort | O(n log n) | O(n) |

---

## Amazon Leadership Principles in Coding Interviews

Amazon evaluates LP signals even in coding rounds:

- **Dive Deep:** Ask clarifying questions, handle edge cases
- **Bias for Action:** Start coding once you have a plan (don't over-analyze)
- **Insist on Highest Standards:** Write clean code, good variable names
- **Are Right, A Lot:** Explain tradeoffs between approaches
- **Think Big:** Discuss scalability ("What if the input is 10M elements?")

---

## Running the Code

```bash
# Compile
javac Main.java

# Run (executes all algorithm demos)
java Main
```

Each algorithm prints its result so you can verify correctness.

---

## File Structure

```
Main.java          — All algorithms with detailed comments
README.md          — This study guide
pom.xml            — Maven config (for running tests)
src/test/          — Unit and property-based tests
```
