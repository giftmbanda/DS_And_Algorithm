# Implementation Plan: Interview Prep Algorithms

## Overview

This plan implements 14 new Amazon SDE II interview algorithms in `Main.java`, refactors existing algorithms to comply with the expanded-operator coding style, and adds demonstration calls in `main()`. All work targets a single file with consistent Javadoc formatting and structural organization.

## Tasks

- [x] 1. Refactor existing algorithms for coding style compliance
  - [x] 1.1 Replace all compound assignment operators and increment/decrement operators in existing methods
    - Replace `+=`, `-=`, `*=`, `/=`, `%=` with expanded forms (e.g., `sum = sum + num`)
    - Replace `i++`, `i--`, `++i`, `--i` with `i = i + 1`, `i = i - 1`
    - Split inline compound expressions (e.g., `arr[j++] = arr[i]`) into separate statements
    - Replace comma-separated declarations (e.g., `int i = 0, j = 0`) with individual declarations
    - Ensure all for-loop initializers declare only one variable
    - Apply consistent 4-space indentation throughout
    - Verify existing main() demonstration outputs remain unchanged
    - _Requirements: 2.1, 2.4, 3.1, 3.2, 3.3, 3.4, 3.5, 3.6_

  - [x] 1.2 Improve variable naming and logical separation in existing methods
    - Replace single-letter variable names with descriptive names (except i, j, k in standard loops and short-scope variables ≤ 3 lines)
    - Add blank lines between variable initialization, loop blocks, conditional blocks, and return statements
    - Extract inner loop logic into named helper methods where inner loop body exceeds 5 statements
    - Ensure each existing Comment_Block follows the PROBLEM, IDEA, WHY IT WORKS, EXAMPLE, TIME COMPLEXITY, SPACE COMPLEXITY format
    - _Requirements: 2.2, 2.3, 2.5, 2.6_

- [x] 2. Implement graph and grid traversal algorithms
  - [x] 2.1 Implement DFS graph traversal
    - Add `static void dfs(Map<Integer, List<Integer>> graph, int node, Set<Integer> visited)` method
    - Use recursive approach visiting each neighbor not in visited set
    - Add Javadoc with pattern category "DFS"
    - Add demonstration call in main() with separator block
    - _Requirements: 1.1, 1.16, 1.17, 4.1, 4.4, 4.5, 4.6_

  - [x] 2.2 Implement Number of Islands
    - Add `static int numIslands(char[][] grid)` method
    - Add helper `static void dfsIsland(char[][] grid, int row, int col)` to sink connected land cells
    - Iterate grid, count islands by triggering DFS on unvisited '1' cells
    - Add Javadoc with pattern category "DFS"
    - Add demonstration call in main() with separator block
    - _Requirements: 1.2, 1.16, 1.17, 4.1, 4.4, 4.5, 4.6_

  - [x] 2.3 Write property test for DFS visits all reachable nodes exactly once
    - **Property 1: DFS visits all reachable nodes exactly once**
    - **Validates: Requirements 1.1**

  - [x] 2.4 Write property test for Number of Islands correctness
    - **Property 2: Number of Islands correctness**
    - **Validates: Requirements 1.2**

- [x] 3. Implement dynamic programming algorithms
  - [x] 3.1 Implement Maximum Subarray (Kadane's algorithm)
    - Add `static int maxSubArray(int[] nums)` method
    - Use Kadane's algorithm tracking current max and global max
    - Add Javadoc with pattern category "Dynamic Programming"
    - Add demonstration call in main() with separator block
    - _Requirements: 1.3, 1.16, 1.17, 4.1, 4.4, 4.5, 4.6_

  - [x] 3.2 Implement Coin Change
    - Add `static int coinChange(int[] coins, int amount)` method
    - Use bottom-up DP with array of size amount+1
    - Return -1 if amount cannot be made, otherwise minimum coins
    - Add Javadoc with pattern category "Dynamic Programming"
    - Add demonstration call in main() with separator block
    - _Requirements: 1.10, 1.16, 1.17, 4.1, 4.4, 4.5, 4.6_

  - [x] 3.3 Implement Climbing Stairs
    - Add `static int climbStairs(int n)` method
    - Use bottom-up DP iterating from base cases
    - Add Javadoc with pattern category "Dynamic Programming"
    - Add demonstration call in main() with separator block
    - _Requirements: 1.11, 1.16, 1.17, 4.1, 4.4, 4.5, 4.6_

  - [x] 3.4 Write property test for Maximum Subarray matches brute force
    - **Property 3: Maximum Subarray (Kadane's) matches brute force**
    - **Validates: Requirements 1.3**

  - [x] 3.5 Write property test for Coin Change matches reference solution
    - **Property 10: Coin Change matches reference solution**
    - **Validates: Requirements 1.10**

  - [x] 3.6 Write property test for Climbing Stairs equals Fibonacci
    - **Property 11: Climbing Stairs equals Fibonacci**
    - **Validates: Requirements 1.11**

- [x] 4. Implement divide and conquer and array algorithms
  - [x] 4.1 Implement Merge Sort
    - Add `static int[] mergeSort(int[] arr)` method
    - Add helper `static int[] merge(int[] left, int[] right)` to merge two sorted halves
    - Recursively split array, merge sorted halves
    - Add Javadoc with pattern category "Divide and Conquer"
    - Add demonstration call in main() with separator block
    - _Requirements: 1.4, 1.16, 1.17, 4.1, 4.4, 4.5, 4.6_

  - [x] 4.2 Implement Product Except Self
    - Add `static int[] productExceptSelf(int[] nums)` method
    - Use left and right pass arrays without division
    - Add Javadoc with pattern category "Two Pointers"
    - Add demonstration call in main() with separator block
    - _Requirements: 1.5, 1.16, 1.17, 4.1, 4.4, 4.5, 4.6_

  - [x] 4.3 Implement Rotate Array
    - Add `static void rotateArray(int[] nums, int k)` method
    - Add helper `static void reverseSection(int[] nums, int start, int end)` to reverse a subarray in-place
    - Use three-reversal approach: reverse all, reverse first k, reverse rest
    - Normalize k with `k % n`
    - Add Javadoc with pattern category "Two Pointers"
    - Add demonstration call in main() with separator block
    - _Requirements: 1.14, 1.16, 1.17, 4.1, 4.4, 4.5, 4.6_

  - [x] 4.4 Write property test for Merge Sort produces a sorted permutation
    - **Property 4: Merge Sort produces a sorted permutation**
    - **Validates: Requirements 1.4**

  - [x] 4.5 Write property test for Product Except Self invariant
    - **Property 5: Product Except Self invariant**
    - **Validates: Requirements 1.5**

  - [x] 4.6 Write property test for Rotate Array round-trip
    - **Property 14: Rotate Array round-trip**
    - **Validates: Requirements 1.14**

- [x] 5. Checkpoint - Verify compilation and existing tests
  - Ensure `javac Main.java` compiles without errors, ask the user if questions arise.

- [x] 6. Implement linked list and tree algorithms
  - [x] 6.1 Implement Reverse Linked List
    - Add `static ListNode reverseLinkedList(ListNode head)` method
    - Use iterative approach with prev, current, next pointers
    - Add Javadoc with pattern category "Linked List"
    - Add demonstration call in main() with separator block
    - _Requirements: 1.6, 1.16, 1.17, 4.1, 4.4, 4.5, 4.6_

  - [x] 6.2 Implement Binary Tree Level Order Traversal
    - Add `static List<List<Integer>> levelOrder(TreeNode root)` method
    - Use BFS with queue, process nodes level by level
    - Add Javadoc with pattern category "BFS"
    - Add demonstration call in main() with separator block
    - _Requirements: 1.7, 1.16, 1.17, 4.1, 4.4, 4.5, 4.6_

  - [x] 6.3 Write property test for Reverse Linked List round-trip
    - **Property 6: Reverse Linked List round-trip**
    - **Validates: Requirements 1.6**

  - [x] 6.4 Write property test for Level Order Traversal groups nodes by depth
    - **Property 7: Level Order Traversal groups nodes by depth**
    - **Validates: Requirements 1.7**

- [x] 7. Implement hashing-based algorithms
  - [x] 7.1 Implement Top K Frequent Elements
    - Add `static int[] topKFrequent(int[] nums, int k)` method
    - Use HashMap for frequency counting and PriorityQueue (min-heap) for top-k selection
    - Add Javadoc with pattern category "Hashing"
    - Add demonstration call in main() with separator block
    - _Requirements: 1.8, 1.16, 1.17, 4.1, 4.4, 4.5, 4.6_

  - [x] 7.2 Implement Group Anagrams
    - Add `static List<List<String>> groupAnagrams(String[] strs)` method
    - Use sorted string as HashMap key to group anagrams
    - Add Javadoc with pattern category "Hashing"
    - Add demonstration call in main() with separator block
    - _Requirements: 1.9, 1.16, 1.17, 4.1, 4.4, 4.5, 4.6_

  - [x] 7.3 Write property test for Top K Frequent Elements correctness
    - **Property 8: Top K Frequent Elements correctness**
    - **Validates: Requirements 1.8**

  - [x] 7.4 Write property test for Group Anagrams correctness
    - **Property 9: Group Anagrams correctness**
    - **Validates: Requirements 1.9**

- [x] 8. Implement two-pointer and backtracking algorithms
  - [x] 8.1 Implement Container With Most Water
    - Add `static int maxArea(int[] height)` method
    - Use two pointers from both ends, move the shorter line inward
    - Add Javadoc with pattern category "Two Pointers"
    - Add demonstration call in main() with separator block
    - _Requirements: 1.12, 1.16, 1.17, 4.1, 4.4, 4.5, 4.6_

  - [x] 8.2 Implement Word Search
    - Add `static boolean wordSearch(char[][] board, String word)` method
    - Add helper `static boolean searchWord(char[][] board, String word, int i, int j, int index)` for backtracking
    - Search each cell as starting point, backtrack marking visited cells
    - Add Javadoc with pattern category "Backtracking"
    - Add demonstration call in main() with separator block
    - _Requirements: 1.13, 1.16, 1.17, 4.1, 4.4, 4.5, 4.6_

  - [x] 8.3 Write property test for Container With Most Water matches brute force
    - **Property 12: Container With Most Water matches brute force**
    - **Validates: Requirements 1.12**

  - [x] 8.4 Write property test for Word Search planted word detection
    - **Property 13: Word Search planted word detection**
    - **Validates: Requirements 1.13**

- [x] 9. Checkpoint - Full compilation and style verification
  - Ensure `javac Main.java` compiles without errors
  - Verify no compound assignment operators (`+=`, `-=`, `*=`, `/=`, `%=`) remain in algorithm methods
  - Verify no increment/decrement operators (`++`, `--`) remain in algorithm methods
  - Verify no comma-separated declarations remain
  - Ensure all tests pass, ask the user if questions arise.

- [x] 10. Set up test infrastructure and write unit tests
  - [x] 10.1 Create test project configuration with JUnit 5 and jqwik dependencies
    - Create `pom.xml` (or `build.gradle`) with JUnit 5 and jqwik 1.8.2 dependencies
    - Configure test source directory
    - _Requirements: 1.15_

  - [x] 10.2 Write unit tests for all new algorithms
    - Test each new algorithm with its documented example input/output
    - Test compilation succeeds with `javac Main.java`
    - Test coding style compliance (no compound operators, no increment/decrement)
    - Test structural requirements (static methods, class order, comment format, separator blocks)
    - _Requirements: 1.15, 1.16, 1.17, 2.1, 3.1, 3.2, 3.3, 4.1, 4.2, 4.5, 4.6_

- [x] 11. Final checkpoint - Ensure all tests pass
  - Ensure all tests pass, ask the user if questions arise.

## Notes

- Tasks marked with `*` are optional and can be skipped for faster MVP
- Each task references specific requirements for traceability
- Checkpoints ensure incremental validation
- Property tests validate universal correctness properties from the design document
- Unit tests validate specific examples, style compliance, and structural organization
- All code uses Java with expanded operator style (no `+=`, `++`, etc.)
- The project remains a single `Main.java` file — test files are separate

## Task Dependency Graph

```json
{
  "waves": [
    { "id": 0, "tasks": ["1.1"] },
    { "id": 1, "tasks": ["1.2"] },
    { "id": 2, "tasks": ["2.1", "3.1", "4.1", "6.1", "7.1", "8.1"] },
    { "id": 3, "tasks": ["2.2", "3.2", "3.3", "4.2", "4.3", "6.2", "7.2", "8.2"] },
    { "id": 4, "tasks": ["2.3", "2.4", "3.4", "3.5", "3.6", "4.4", "4.5", "4.6", "6.3", "6.4", "7.3", "7.4", "8.3", "8.4"] },
    { "id": 5, "tasks": ["10.1"] },
    { "id": 6, "tasks": ["10.2"] }
  ]
}
```
