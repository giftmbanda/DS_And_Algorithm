# Design Document

## Overview

This design adds eight Amazon SDE interview algorithms to the existing `Main.java` file. All algorithms are implemented as `public static` methods within the `Main` class (except LRU Cache, which is an inner class following the MinStack pattern). The implementation reuses existing `ListNode` and `TreeNode` classes, follows the established coding style (i++ in for-loop headers, expanded forms in bodies, 4-space indentation), and includes Javadoc blocks with all six required sections.

## Architecture

### Single-File Architecture

All code resides in `Main.java` with the following structure:

```
Main.java
├── ListNode class (existing, reused)
├── TreeNode class (existing, reused)
└── Main class
    ├── Existing algorithm methods (threeSum, factorial, etc.)
    ├── Existing MinStack inner class
    ├── NEW: LRUCache inner class
    ├── NEW: trap() method
    ├── NEW: mergeKLists() method
    ├── NEW: longestPalindrome() method
    ├── NEW: subsets() method
    ├── NEW: permute() method
    ├── NEW: longestCommonSubsequence() method
    ├── NEW: maxSlidingWindow() method
    ├── NEW: serialize() method
    ├── NEW: deserialize() method
    └── main() method (with new demo blocks appended)
```

### Design Decisions

- **LRU Cache as inner class**: Follows the MinStack pattern already established in the codebase. Non-static inner class with its own data structures.
- **No new dependencies**: All algorithms use only `java.util.*` which is already imported.
- **Method ordering**: New methods are added after existing methods but before `main()`. LRUCache inner class is placed after MinStack.
- **Helper methods**: Where needed (e.g., `expandAroundCenter` for palindrome), helpers are private static methods placed immediately after their parent method.

## Components and Interfaces

### 1. LRUCache Inner Class

```java
class LRUCache {
    private int capacity;
    private Map<Integer, Node> map;
    private Node head;
    private Node tail;

    private class Node {
        int key;
        int value;
        Node prev;
        Node next;
    }

    public LRUCache(int capacity) { ... }
    public int get(int key) { ... }
    public void put(int key, int value) { ... }
    private void remove(Node node) { ... }
    private void addToHead(Node node) { ... }
}
```

**Data Structure**: HashMap for O(1) key lookup + doubly-linked list for O(1) recency tracking. The head of the list represents most recently used; the tail represents least recently used.

### 2. Trapping Rain Water — `trap(int[] height)`

**Approach**: Two-pointer technique. Maintain `leftMax` and `rightMax` while converging pointers inward. Water at each position is determined by `min(leftMax, rightMax) - height[i]`.

```java
public static int trap(int[] height) {
    if (height == null || height.length < 3) return 0;

    int left = 0;
    int right = height.length - 1;
    int leftMax = 0;
    int rightMax = 0;
    int water = 0;

    while (left < right) {
        if (height[left] < height[right]) {
            if (height[left] >= leftMax) {
                leftMax = height[left];
            } else {
                water = water + (leftMax - height[left]);
            }
            left = left + 1;
        } else {
            if (height[right] >= rightMax) {
                rightMax = height[right];
            } else {
                water = water + (rightMax - height[right]);
            }
            right = right - 1;
        }
    }

    return water;
}
```

### 3. Merge K Sorted Lists — `mergeKLists(ListNode[] lists)`

**Approach**: Divide and conquer. Repeatedly merge pairs of lists until one remains. Uses the existing merge-two-lists logic as a building block.

```java
public static ListNode mergeKLists(ListNode[] lists) {
    if (lists == null || lists.length == 0) return null;

    int interval = 1;
    while (interval < lists.length) {
        for (int i = 0; i + interval < lists.length; i = i + interval * 2) {
            lists[i] = mergeTwoLists(lists[i], lists[i + interval]);
        }
        interval = interval * 2;
    }

    return lists[0];
}

private static ListNode mergeTwoLists(ListNode l1, ListNode l2) { ... }
```

### 4. Longest Palindromic Substring — `longestPalindrome(String s)`

**Approach**: Expand around center. For each character (and each pair of adjacent characters), expand outward while characters match. Track the longest palindrome found.

```java
public static String longestPalindrome(String s) {
    if (s == null || s.isEmpty()) return "";

    int start = 0;
    int end = 0;

    for (int i = 0; i < s.length(); i++) {
        int len1 = expandAroundCenter(s, i, i);       // odd-length
        int len2 = expandAroundCenter(s, i, i + 1);   // even-length
        int len = Math.max(len1, len2);
        if (len > end - start) {
            start = i - (len - 1) / 2;
            end = i + len / 2;
        }
    }

    return s.substring(start, end + 1);
}

private static int expandAroundCenter(String s, int left, int right) { ... }
```

### 5. Subsets — `subsets(int[] nums)`

**Approach**: Backtracking. Build subsets incrementally by choosing to include or exclude each element.

```java
public static List<List<Integer>> subsets(int[] nums) {
    List<List<Integer>> result = new ArrayList<>();
    backtrackSubsets(result, new ArrayList<>(), nums, 0);
    return result;
}

private static void backtrackSubsets(List<List<Integer>> result, List<Integer> current, int[] nums, int start) { ... }
```

### 6. Permutations — `permute(int[] nums)`

**Approach**: Backtracking. Build permutations by trying each unused element at each position.

```java
public static List<List<Integer>> permute(int[] nums) {
    List<List<Integer>> result = new ArrayList<>();
    backtrackPermute(result, new ArrayList<>(), nums, new boolean[nums.length]);
    return result;
}

private static void backtrackPermute(List<List<Integer>> result, List<Integer> current, int[] nums, boolean[] used) { ... }
```

### 7. Longest Common Subsequence — `longestCommonSubsequence(String text1, String text2)`

**Approach**: Bottom-up 2D dynamic programming. Build a table where `dp[i][j]` represents the LCS length of `text1[0..i-1]` and `text2[0..j-1]`.

```java
public static int longestCommonSubsequence(String text1, String text2) {
    if (text1 == null || text2 == null || text1.isEmpty() || text2.isEmpty()) return 0;

    int m = text1.length();
    int n = text2.length();
    int[][] dp = new int[m + 1][n + 1];

    for (int i = 1; i <= m; i++) {
        for (int j = 1; j <= n; j++) {
            if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                dp[i][j] = dp[i - 1][j - 1] + 1;
            } else {
                dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
            }
        }
    }

    return dp[m][n];
}
```

### 8. Sliding Window Maximum — `maxSlidingWindow(int[] nums, int k)`

**Approach**: Monotonic deque. Maintain a deque of indices where values are in decreasing order. The front of the deque is always the maximum for the current window.

```java
public static int[] maxSlidingWindow(int[] nums, int k) {
    if (nums == null || nums.length == 0) return new int[]{};

    int n = nums.length;
    int[] result = new int[n - k + 1];
    Deque<Integer> deque = new ArrayDeque<>();

    for (int i = 0; i < n; i++) {
        // Remove indices outside the window
        while (!deque.isEmpty() && deque.peekFirst() < i - k + 1) {
            deque.pollFirst();
        }
        // Remove smaller elements from back
        while (!deque.isEmpty() && nums[deque.peekLast()] < nums[i]) {
            deque.pollLast();
        }
        deque.offerLast(i);
        if (i >= k - 1) {
            result[i - k + 1] = nums[deque.peekFirst()];
        }
    }

    return result;
}
```

### 9. Serialize/Deserialize Binary Tree — `serialize(TreeNode root)` / `deserialize(String data)`

**Approach**: Preorder traversal with null markers. Serialize uses preorder DFS writing node values separated by commas, with "null" for null nodes. Deserialize reconstructs the tree by reading values in the same order.

```java
public static String serialize(TreeNode root) {
    StringBuilder sb = new StringBuilder();
    serializeHelper(root, sb);
    return sb.toString();
}

private static void serializeHelper(TreeNode node, StringBuilder sb) { ... }

public static TreeNode deserialize(String data) {
    Queue<String> queue = new LinkedList<>(Arrays.asList(data.split(",")));
    return deserializeHelper(queue);
}

private static TreeNode deserializeHelper(Queue<String> queue) { ... }
```

### Method Interfaces

All new public methods follow the same pattern as existing methods:

| Method | Input | Output |
|--------|-------|--------|
| `LRUCache.get(int key)` | integer key | integer value or -1 |
| `LRUCache.put(int key, int value)` | integer key, integer value | void |
| `trap(int[] height)` | integer array | integer (total water) |
| `mergeKLists(ListNode[] lists)` | array of ListNode heads | single merged ListNode head |
| `longestPalindrome(String s)` | string | string (longest palindrome) |
| `subsets(int[] nums)` | integer array | List of List of Integer |
| `permute(int[] nums)` | integer array | List of List of Integer |
| `longestCommonSubsequence(String text1, String text2)` | two strings | integer (LCS length) |
| `maxSlidingWindow(int[] nums, int k)` | integer array + window size | integer array |
| `serialize(TreeNode root)` | TreeNode root | string |
| `deserialize(String data)` | string | TreeNode root |

## Data Models

### LRUCache Internal Node

```java
private class Node {
    int key;
    int value;
    Node prev;
    Node next;

    Node(int key, int value) {
        this.key = key;
        this.value = value;
    }
}
```

The LRUCache maintains:
- `HashMap<Integer, Node> map` — O(1) key-to-node lookup
- `Node head, tail` — sentinel nodes for the doubly-linked list (head = most recent, tail = least recent)
- `int capacity` — maximum number of entries

### Existing Data Models (Reused)

- **ListNode**: `int val`, `ListNode next` — used by `mergeKLists`
- **TreeNode**: `int val`, `TreeNode left`, `TreeNode right` — used by `serialize`/`deserialize`

## Error Handling

| Scenario | Handling |
|----------|----------|
| `trap(null)` or `trap(arr)` where `arr.length < 3` | Return 0 |
| `mergeKLists(null)` or `mergeKLists(new ListNode[]{})` | Return null |
| `longestPalindrome(null)` or `longestPalindrome("")` | Return "" |
| `subsets(null)` | Return empty list |
| `permute(null)` | Return empty list |
| `longestCommonSubsequence` with null/empty string | Return 0 |
| `maxSlidingWindow(null, k)` or empty array | Return empty array |
| `serialize(null)` | Return "null" string |
| `deserialize("null")` | Return null TreeNode |
| `LRUCache.get(nonexistentKey)` | Return -1 |

## Testing Strategy

### Property-Based Tests (jqwik)

Property-based tests validate universal correctness properties across randomly generated inputs. Each property test runs a minimum of 100 iterations.

| Property | Generator Strategy |
|----------|-------------------|
| LRU Cache get correctness | Random sequences of put/get operations with random keys/values and capacities 1-20 |
| LRU Cache eviction policy | Random operation sequences that force evictions, verify correct entry is evicted |
| Trapping Rain Water | Random non-negative integer arrays of length 0-100, verified against naive O(n²) reference |
| Merge K Sorted Lists | Random arrays of 1-10 pre-sorted linked lists with random lengths 0-20 |
| Longest Palindromic Substring | Random strings of length 0-50 from alphabet a-z, verify result is palindrome and maximal |
| Subsets completeness | Random distinct integer arrays of length 0-8, verify count = 2^n and all valid |
| Permutations completeness | Random distinct integer arrays of length 0-6, verify count = n! and all valid |
| LCS correctness | Random string pairs of length 0-20, verified against naive recursive reference |
| Sliding Window Maximum | Random arrays of length 1-50 with valid k, verified against naive O(n*k) reference |
| Serialize/Deserialize round trip | Random binary trees of depth 0-5, verify structural equality after round trip |

### Unit Tests (JUnit 5)

Unit tests cover specific examples, edge cases, and boundary conditions:

- **Edge cases**: null inputs, empty arrays/strings, single-element inputs
- **Known examples**: Classic examples from LeetCode/interview problems
- **Boundary conditions**: capacity=1 for LRU Cache, k=1 and k=n for sliding window, all-same-height for rain water

### Test Framework

- **Property tests**: jqwik 1.8.2 (already configured in pom.xml)
- **Unit tests**: JUnit Jupiter 5.10.1 (already configured in pom.xml)
- **Test location**: `src/test/java/`

## Correctness Properties

*A property is a characteristic or behavior that should hold true across all valid executions of a system—essentially, a formal statement about what the system should do. Properties serve as the bridge between human-readable specifications and machine-verifiable correctness guarantees.*

### Property 1: LRU Cache Get Correctness

For any sequence of put operations on an LRU Cache, calling get with a key that was put (and not yet evicted) shall return the value associated with that key, and calling get with a key that was never put (or has been evicted) shall return -1.

**Validates: Requirements 1.2, 1.3**

### Property 2: LRU Cache Eviction Policy

For any LRU Cache at capacity, when a new key is inserted, the least recently used entry (the entry that has gone the longest without being accessed by get or put) shall be the one evicted. Updating an existing key via put shall refresh its recency, protecting it from eviction.

**Validates: Requirements 1.4, 1.5**

### Property 3: Trapping Rain Water Correctness

For any non-negative integer array representing elevation heights, the `trap` method shall return a value equal to the sum over each index i of `max(0, min(maxLeft[i], maxRight[i]) - height[i])`, where `maxLeft[i]` is the maximum height to the left of i (inclusive) and `maxRight[i]` is the maximum height to the right of i (inclusive).

**Validates: Requirements 2.1**

### Property 4: Merge K Sorted Lists Correctness

For any array of individually sorted linked lists, the result of `mergeKLists` shall be a single sorted linked list whose multiset of values equals the union of the multisets of values from all input lists.

**Validates: Requirements 3.1, 3.4**

### Property 5: Longest Palindromic Substring Correctness

For any non-empty string, the result of `longestPalindrome` shall be (a) a substring of the input, (b) a palindrome, and (c) at least as long as any other palindromic substring of the input.

**Validates: Requirements 4.1, 4.4**

### Property 6: Subsets Completeness

For any integer array of length n with distinct elements, the `subsets` method shall return exactly 2^n lists, each list shall contain only elements from the input array without duplicates, and no two lists in the result shall be identical (as sets).

**Validates: Requirements 5.1, 5.3**

### Property 7: Permutations Completeness

For any integer array of length n with distinct elements, the `permute` method shall return exactly n! lists, each list shall be a rearrangement containing exactly the same elements as the input, and no two lists in the result shall be identical (as sequences).

**Validates: Requirements 5.2, 5.4**

### Property 8: Longest Common Subsequence Correctness

For any two strings, the `longestCommonSubsequence` method shall return a value equal to the result of a naive recursive LCS computation, and the result shall be between 0 and `min(text1.length(), text2.length())` inclusive.

**Validates: Requirements 6.1**

### Property 9: Sliding Window Maximum Correctness

For any non-empty integer array of length n and valid window size k (1 ≤ k ≤ n), the `maxSlidingWindow` method shall return an array of length (n - k + 1) where each element at index i equals the maximum value in `nums[i..i+k-1]`.

**Validates: Requirements 7.1, 7.4**

### Property 10: Serialize/Deserialize Binary Tree Round Trip

For any binary tree (including null), `deserialize(serialize(tree))` shall produce a tree that is structurally identical to the original with the same node values at every position.

**Validates: Requirements 8.5**
