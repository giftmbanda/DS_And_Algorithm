# Design Document: Interview Prep Algorithms

## Overview

This feature expands a single-file Java DSA interview preparation project (`Main.java`) by adding 14 new Amazon SDE II interview algorithms, refactoring existing algorithms for clarity, enforcing a strict coding style that prohibits compound assignment operators, and maintaining consistent structural organization.

The project is intentionally a single file to serve as a portable study reference. All algorithms are static methods in the `Main` class with helper classes (`ListNode`, `TreeNode`) defined before it. Each algorithm includes a standardized Javadoc comment block and a demonstration call in `main()`.

### Design Decisions

1. **Single-file architecture preserved**: The project remains a single `Main.java` file for portability and quick reference during interview prep.
2. **No external dependencies**: All algorithms use only `java.util.*` from the standard library.
3. **Expanded operator style**: All compound assignments (`+=`, `-=`, etc.) and increment/decrement operators (`i++`, `--j`) are replaced with expanded forms for readability and memorization.
4. **Static methods only**: All algorithm methods remain static (except the inner `MinStack` class) to allow direct invocation from `main()`.

## Architecture

The project follows a flat, single-file architecture:

```mermaid
graph TD
    A[Main.java] --> B[ListNode class]
    A --> C[TreeNode class]
    A --> D[Main class]
    D --> E[Algorithm Methods - static]
    D --> F[Inner Classes - MinStack]
    D --> G[main method - demonstrations]
    E --> E1[Existing 20 algorithms]
    E --> E2[14 New algorithms]
```

### File Structure Order

1. **Imports**: `java.util.*`
2. **Helper Classes**: `ListNode`, `TreeNode` (defined before `Main`)
3. **Main Class**:
   - Algorithm methods (static), each preceded by a Javadoc comment block
   - Inner classes (e.g., `MinStack`)
   - `main()` method with demonstration calls

### Algorithm Categories (Pattern Tags)

| Pattern | Existing Algorithms | New Algorithms |
|---------|-------------------|----------------|
| Two Pointers | threeSum, twoSum, sortedSquares, reverseString, removeDuplicates | Container With Most Water |
| Sliding Window | lengthOfLongestSubstring, maxSumSubarray, minSubArrayLen | — |
| Hashing | sumOfUniqueElements, getMajorityElement, twoSum1, isAnagram, getCharacterOccurrence | Top K Frequent Elements, Group Anagrams |
| DFS | — | DFS Graph Traversal, Number of Islands, Word Search |
| BFS | bfs | Binary Tree Level Order Traversal |
| Dynamic Programming | factorial, fibonacci | Maximum Subarray (Kadane's), Coin Change, Climbing Stairs |
| Backtracking | — | Word Search |
| Binary Search | binarySearch | — |
| Stack | isValidParentheses, MinStack | — |
| Linked List | hasCycle, middleNode | Reverse a Linked List |
| Divide and Conquer | mergeSortedArrays | Merge Sort |
| Greedy | — | — |

## Components and Interfaces

### Helper Classes

```java
class ListNode {
    int val;
    ListNode next;
    ListNode(int val) { this.val = val; }
}

class TreeNode {
    int val;
    TreeNode left, right;
    TreeNode(int val) { this.val = val; }
}
```

### New Algorithm Method Signatures

| # | Method Name | Signature | Pattern |
|---|-------------|-----------|---------|
| 1 | `dfs` | `static void dfs(Map<Integer, List<Integer>> graph, int node, Set<Integer> visited)` | DFS |
| 2 | `numIslands` | `static int numIslands(char[][] grid)` | DFS |
| 3 | `maxSubArray` | `static int maxSubArray(int[] nums)` | Dynamic Programming |
| 4 | `mergeSort` | `static int[] mergeSort(int[] arr)` | Divide and Conquer |
| 5 | `productExceptSelf` | `static int[] productExceptSelf(int[] nums)` | Two Pointers |
| 6 | `reverseLinkedList` | `static ListNode reverseLinkedList(ListNode head)` | Linked List |
| 7 | `levelOrder` | `static List<List<Integer>> levelOrder(TreeNode root)` | BFS |
| 8 | `topKFrequent` | `static int[] topKFrequent(int[] nums, int k)` | Hashing |
| 9 | `groupAnagrams` | `static List<List<String>> groupAnagrams(String[] strs)` | Hashing |
| 10 | `coinChange` | `static int coinChange(int[] coins, int amount)` | Dynamic Programming |
| 11 | `climbStairs` | `static int climbStairs(int n)` | Dynamic Programming |
| 12 | `maxArea` | `static int maxArea(int[] height)` | Two Pointers |
| 13 | `wordSearch` | `static boolean wordSearch(char[][] board, String word)` | Backtracking |
| 14 | `rotateArray` | `static void rotateArray(int[] nums, int k)` | Two Pointers |

### Helper Methods for New Algorithms

| Method | Purpose | Used By |
|--------|---------|---------|
| `dfsIsland(char[][] grid, int row, int col)` | Sink connected land cells | `numIslands` |
| `merge(int[] left, int[] right)` | Merge two sorted halves | `mergeSort` |
| `reverseSection(int[] nums, int start, int end)` | Reverse a subarray in-place | `rotateArray` |
| `searchWord(char[][] board, String word, int i, int j, int index)` | Backtrack search for word | `wordSearch` |

### Javadoc Comment Block Format

Every algorithm method must have this exact structure:

```java
/**
 * PROBLEM:
 * [ALGORITHM NAME] ([Pattern Category])
 *
 * IDEA:
 * [One-line summary of approach]
 *
 * WHY IT WORKS:
 * [Brief explanation of correctness]
 *
 * EXAMPLE:
 * Input: [sample input]
 * Output: [expected output]
 *
 * TIME COMPLEXITY: O(...)
 * SPACE COMPLEXITY: O(...)
 */
```

### Main Method Demonstration Format

Each test invocation follows this pattern:

```java
/*
 * =========================================
 * ALGORITHM NAME
 * =========================================
 */
System.out.println("ALGORITHM NAME:");
System.out.println(methodCall(sampleInput));
System.out.println();
```

## Data Models

### Core Data Structures Used

| Data Structure | Java Type | Used In |
|---------------|-----------|---------|
| Adjacency List (Graph) | `Map<Integer, List<Integer>>` | DFS, BFS |
| 2D Grid | `char[][]` | Number of Islands, Word Search |
| Linked List | `ListNode` | Reverse Linked List |
| Binary Tree | `TreeNode` | Level Order Traversal |
| Priority Queue (Min-Heap) | `PriorityQueue<Map.Entry<Integer,Integer>>` | Top K Frequent |
| HashMap | `Map<K, V>` | Group Anagrams, Top K Frequent, Coin Change |
| DP Array | `int[]` | Coin Change, Climbing Stairs, Kadane's |

### Coding Style Transformation Rules

All code must follow these transformation rules:

| Original Pattern | Expanded Form |
|-----------------|---------------|
| `sum += num` | `sum = sum + num` |
| `sum -= num` | `sum = sum - num` |
| `i++` | `i = i + 1` |
| `i--` | `i = i - 1` |
| `arr[i++] = val` | `arr[i] = val;` then `i = i + 1;` |
| `arr[k++] = a[i++]` | `arr[k] = a[i];` then `k = k + 1;` then `i = i + 1;` |
| `int i = 0, j = 0` | `int i = 0;` then `int j = 0;` |

## Correctness Properties

*A property is a characteristic or behavior that should hold true across all valid executions of a system — essentially, a formal statement about what the system should do. Properties serve as the bridge between human-readable specifications and machine-verifiable correctness guarantees.*

### Property 1: DFS visits all reachable nodes exactly once

*For any* connected graph represented as an adjacency list and any start node, running DFS from that node shall visit every reachable node exactly once (the visited set size equals the number of reachable nodes, and no node is processed twice).

**Validates: Requirements 1.1**

### Property 2: Number of Islands correctness

*For any* rectangular grid of '1' (land) and '0' (water) characters, `numIslands` shall return the same count as a reference BFS-based island counter operating on the same grid.

**Validates: Requirements 1.2**

### Property 3: Maximum Subarray (Kadane's) matches brute force

*For any* non-empty integer array, `maxSubArray` shall return a value equal to the maximum sum found by exhaustively checking all contiguous subarrays.

**Validates: Requirements 1.3**

### Property 4: Merge Sort produces a sorted permutation

*For any* integer array, `mergeSort` shall return an array that is (a) sorted in non-decreasing order and (b) a permutation of the input (contains exactly the same elements with the same frequencies).

**Validates: Requirements 1.4**

### Property 5: Product Except Self invariant

*For any* integer array of length ≥ 2 where no overflow occurs, `productExceptSelf[i]` shall equal the product of all elements in the array except `nums[i]`, computed without using division.

**Validates: Requirements 1.5**

### Property 6: Reverse Linked List round-trip

*For any* linked list, reversing it twice shall produce a list with the same values in the same order as the original.

**Validates: Requirements 1.6**

### Property 7: Level Order Traversal groups nodes by depth

*For any* binary tree, `levelOrder` shall return a list of lists where (a) every node in the tree appears exactly once across all lists, and (b) all nodes at depth d appear in the d-th list.

**Validates: Requirements 1.7**

### Property 8: Top K Frequent Elements correctness

*For any* integer array and valid k (1 ≤ k ≤ number of distinct elements), every element in the result of `topKFrequent` shall have a frequency greater than or equal to the frequency of every element not in the result.

**Validates: Requirements 1.8**

### Property 9: Group Anagrams correctness

*For any* array of strings, `groupAnagrams` shall produce groups where (a) all strings within the same group are anagrams of each other (same sorted characters), and (b) no two strings in different groups are anagrams of each other.

**Validates: Requirements 1.9**

### Property 10: Coin Change matches reference solution

*For any* set of coin denominations (each ≥ 1) and target amount (≥ 0), `coinChange` shall return the same result as a reference recursive solution with memoization (-1 if impossible, otherwise the minimum number of coins).

**Validates: Requirements 1.10**

### Property 11: Climbing Stairs equals Fibonacci

*For any* positive integer n, `climbStairs(n)` shall equal the (n+1)-th Fibonacci number (where fib(1)=1, fib(2)=1, fib(3)=2, ...).

**Validates: Requirements 1.11**

### Property 12: Container With Most Water matches brute force

*For any* integer array of heights with length ≥ 2, `maxArea` shall return a value equal to the maximum area found by exhaustively checking all pairs of lines.

**Validates: Requirements 1.12**

### Property 13: Word Search planted word detection

*For any* grid where a word has been deliberately planted along a valid path (adjacent cells, no cell reused), `wordSearch` shall return true for that word.

**Validates: Requirements 1.13**

### Property 14: Rotate Array round-trip

*For any* integer array of length n and any non-negative integer k, rotating the array by k positions and then by (n - (k % n)) positions shall produce the original array.

**Validates: Requirements 1.14**

## Error Handling

### Algorithm-Level Error Handling

| Scenario | Handling Strategy |
|----------|------------------|
| Empty array input | Return empty result or 0 as appropriate (e.g., `mergeSort([])` → `[]`) |
| Null input | Not handled — project assumes valid inputs per interview convention |
| Single-element array | Algorithms handle gracefully (e.g., `maxSubArray([5])` → `5`) |
| k > array length (rotate) | Use `k % n` to normalize |
| Amount = 0 (coin change) | Return 0 (base case) |
| Impossible coin change | Return -1 |
| Empty grid (islands) | Return 0 |
| Empty word (word search) | Return true (vacuously true) |
| Disconnected graph (DFS) | Only visits reachable component from start node |

### Compilation Errors

The file must compile cleanly with `javac Main.java`. Any compilation error is a blocking defect.

### Style Violations

Any remaining compound assignment operator, increment/decrement operator, or comma-separated declaration is a defect that must be fixed before the feature is complete.

## Testing Strategy

### Dual Testing Approach

This feature uses both unit tests and property-based tests for comprehensive coverage:

**Property-Based Tests** (for algorithm correctness):
- Library: **jqwik** (Java property-based testing framework, integrates with JUnit 5)
- Minimum 100 iterations per property test
- Each test references its design document property
- Tag format: `Feature: interview-prep-algorithms, Property {number}: {property_text}`

**Unit Tests** (for specific examples and structural checks):
- Framework: **JUnit 5**
- Verify each algorithm produces correct output for the documented example input
- Verify compilation succeeds
- Verify coding style compliance (no compound operators, no increment/decrement operators)

### Property-Based Test Plan

| Property | Test Method | Generator Strategy |
|----------|-------------|-------------------|
| 1: DFS visits all reachable | Generate random adjacency lists (5-20 nodes), run DFS, check visited set | Random connected graphs |
| 2: Islands correctness | Generate random m×n grids (1-10 × 1-10) of '0'/'1' | Random char grids |
| 3: Kadane's vs brute force | Generate random int arrays (1-50 elements, values -100 to 100) | Random int arrays |
| 4: Merge Sort permutation | Generate random int arrays (0-100 elements) | Random int arrays |
| 5: Product Except Self | Generate random int arrays (2-20 elements, values -10 to 10) | Small value arrays to avoid overflow |
| 6: Reverse list round-trip | Generate random linked lists (0-50 nodes) | Random int sequences |
| 7: Level Order depth grouping | Generate random binary trees (0-30 nodes) | Random tree structures |
| 8: Top K Frequent | Generate random arrays with known frequencies, random k | Arrays with controlled distributions |
| 9: Group Anagrams | Generate random string arrays (1-20 strings, length 1-5) | Random lowercase strings |
| 10: Coin Change vs reference | Generate random coin sets (1-5 coins, values 1-20) and amounts (0-50) | Small values for tractability |
| 11: Climbing Stairs = Fibonacci | Generate random n (1-30) | Random positive integers |
| 12: Max Area vs brute force | Generate random height arrays (2-30 elements, values 1-100) | Random positive int arrays |
| 13: Word Search planted word | Generate random grids, plant words along valid paths | Grids with planted paths |
| 14: Rotate round-trip | Generate random arrays (1-50 elements) and k values | Random arrays and rotation amounts |

### Unit Test Plan

| Test Category | What's Verified |
|---------------|----------------|
| Example-based correctness | Each algorithm produces documented example output |
| Compilation | `javac Main.java` exits with code 0 |
| Style: no compound operators | Source contains no `+=`, `-=`, `*=`, `/=`, `%=` in algorithm methods |
| Style: no increment/decrement | Source contains no `++` or `--` in algorithm methods |
| Style: no comma declarations | Source contains no `int a = 0, b = 0` patterns |
| Structure: static methods | All algorithm methods are `static` |
| Structure: class order | `ListNode` and `TreeNode` appear before `Main` class |
| Structure: comment format | Each method has PROBLEM, IDEA, WHY IT WORKS, EXAMPLE, TIME, SPACE fields |
| Structure: separator blocks | Each main() test has `=` separator of 40+ characters |

### Test Configuration

```xml
<!-- pom.xml or build.gradle dependency for jqwik -->
<dependency>
    <groupId>net.jqwik</groupId>
    <artifactId>jqwik</artifactId>
    <version>1.8.2</version>
    <scope>test</scope>
</dependency>
<dependency>
    <groupId>org.junit.jupiter</groupId>
    <artifactId>junit-jupiter</artifactId>
    <version>5.10.1</version>
    <scope>test</scope>
</dependency>
```

### Test Execution

```bash
# Compile the main file (smoke test)
javac Main.java

# Run property-based and unit tests
mvn test
# or
gradle test
```

