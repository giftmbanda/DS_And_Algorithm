# Implementation Plan: Additional Amazon Algorithms

## Overview

Add eight Amazon SDE interview algorithms to Main.java following the established coding style. Each algorithm is implemented as a static method (or inner class for LRU Cache), includes a full Javadoc block, and has a demo call in main(). Property-based tests (jqwik) and unit tests (JUnit 5) validate correctness.

## Tasks

- [x] 1. Implement LRU Cache inner class
  - [x] 1.1 Create the LRUCache inner class with Node, HashMap, and doubly-linked list
    - Add private inner class `Node` with key, value, prev, next fields
    - Add `LRUCache` inner class after MinStack with capacity, map, head, tail fields
    - Implement constructor, `get(int key)`, `put(int key, int value)`, `remove(Node)`, `addToHead(Node)` methods
    - Include full Javadoc block with PROBLEM/IDEA/WHY IT WORKS/EXAMPLE/TIME COMPLEXITY/SPACE COMPLEXITY
    - Follow Coding_Style: expanded forms in bodies, 4-space indentation
    - _Requirements: 1.1, 1.2, 1.3, 1.4, 1.5, 1.6, 1.7, 9.1, 9.2, 9.3, 9.4, 9.5_

  - [x] 1.2 Write property test for LRU Cache get correctness
    - **Property 1: LRU Cache Get Correctness**
    - Generate random sequences of put/get operations with random keys/values and capacities 1-20
    - Verify get returns correct value for existing keys and -1 for missing/evicted keys
    - **Validates: Requirements 1.2, 1.3**

  - [x] 1.3 Write property test for LRU Cache eviction policy
    - **Property 2: LRU Cache Eviction Policy**
    - Generate random operation sequences that force evictions
    - Verify the least recently used entry is evicted and that put refreshes recency
    - **Validates: Requirements 1.4, 1.5**

- [x] 2. Implement Trapping Rain Water
  - [x] 2.1 Create the `trap(int[] height)` static method
    - Implement two-pointer approach with leftMax and rightMax tracking
    - Handle edge case: return 0 for arrays with fewer than 3 elements or null input
    - Include full Javadoc block
    - Use expanded forms (`water = water + ...`, `left = left + 1`) in body
    - _Requirements: 2.1, 2.2, 2.3, 2.4, 2.6, 9.1, 9.2, 9.3, 9.4, 9.5_

  - [x] 2.2 Write property test for Trapping Rain Water
    - **Property 3: Trapping Rain Water Correctness**
    - Generate random non-negative integer arrays of length 0-100
    - Verify result matches naive O(n²) reference implementation using maxLeft/maxRight arrays
    - **Validates: Requirements 2.1**

- [x] 3. Implement Merge K Sorted Lists
  - [x] 3.1 Create the `mergeKLists(ListNode[] lists)` static method with helper
    - Implement divide-and-conquer approach merging pairs of lists iteratively
    - Add private static `mergeTwoLists(ListNode l1, ListNode l2)` helper method
    - Handle edge cases: null or empty input array returns null
    - Include full Javadoc block
    - Use expanded forms in body, i++ only in for-loop headers
    - _Requirements: 3.1, 3.2, 3.3, 3.4, 3.5, 3.7, 9.1, 9.2, 9.3, 9.4, 9.5_

  - [x] 3.2 Write property test for Merge K Sorted Lists
    - **Property 4: Merge K Sorted Lists Correctness**
    - Generate arrays of 1-10 pre-sorted linked lists with random lengths 0-20
    - Verify result is sorted and its multiset of values equals the union of input multisets
    - **Validates: Requirements 3.1, 3.4**

- [x] 4. Checkpoint - Ensure all tests pass
  - Ensure all tests pass, ask the user if questions arise.

- [x] 5. Implement Longest Palindromic Substring
  - [x] 5.1 Create the `longestPalindrome(String s)` static method with helper
    - Implement expand-around-center approach for both odd and even length palindromes
    - Add private static `expandAroundCenter(String s, int left, int right)` helper
    - Handle edge case: null or empty string returns ""
    - Include full Javadoc block
    - Use expanded forms in body
    - _Requirements: 4.1, 4.2, 4.3, 4.4, 4.5, 4.7, 9.1, 9.2, 9.3, 9.4, 9.5_

  - [x] 5.2 Write property test for Longest Palindromic Substring
    - **Property 5: Longest Palindromic Substring Correctness**
    - Generate random strings of length 0-50 from alphabet a-z
    - Verify result is a substring of input, is a palindrome, and is at least as long as any other palindromic substring
    - **Validates: Requirements 4.1, 4.4**

- [x] 6. Implement Subsets and Permutations
  - [x] 6.1 Create the `subsets(int[] nums)` static method with backtracking helper
    - Implement backtracking approach building subsets incrementally
    - Add private static `backtrackSubsets(List<List<Integer>> result, List<Integer> current, int[] nums, int start)` helper
    - Handle edge case: null input returns empty list
    - Include full Javadoc block
    - _Requirements: 5.1, 5.3, 5.5, 5.8, 9.1, 9.2, 9.3, 9.4, 9.5_

  - [x] 6.2 Create the `permute(int[] nums)` static method with backtracking helper
    - Implement backtracking approach trying each unused element at each position
    - Add private static `backtrackPermute(List<List<Integer>> result, List<Integer> current, int[] nums, boolean[] used)` helper
    - Handle edge case: null input returns empty list
    - Include full Javadoc block
    - _Requirements: 5.2, 5.4, 5.5, 5.8, 9.1, 9.2, 9.3, 9.4, 9.5_

  - [x] 6.3 Write property test for Subsets completeness
    - **Property 6: Subsets Completeness**
    - Generate random distinct integer arrays of length 0-8
    - Verify count equals 2^n, each subset contains only input elements without duplicates, and no two subsets are identical as sets
    - **Validates: Requirements 5.1, 5.3**

  - [x] 6.4 Write property test for Permutations completeness
    - **Property 7: Permutations Completeness**
    - Generate random distinct integer arrays of length 0-6
    - Verify count equals n!, each permutation contains exactly the input elements, and no two are identical as sequences
    - **Validates: Requirements 5.2, 5.4**

- [x] 7. Implement Longest Common Subsequence
  - [x] 7.1 Create the `longestCommonSubsequence(String text1, String text2)` static method
    - Implement bottom-up 2D dynamic programming with dp[m+1][n+1] table
    - Handle edge cases: null or empty strings return 0
    - Include full Javadoc block
    - Use expanded forms in body, i++ only in for-loop headers
    - _Requirements: 6.1, 6.2, 6.3, 6.4, 6.6, 9.1, 9.2, 9.3, 9.4, 9.5_

  - [x] 7.2 Write property test for Longest Common Subsequence
    - **Property 8: Longest Common Subsequence Correctness**
    - Generate random string pairs of length 0-20
    - Verify result matches naive recursive LCS and is between 0 and min(len1, len2) inclusive
    - **Validates: Requirements 6.1**

- [x] 8. Implement Sliding Window Maximum
  - [x] 8.1 Create the `maxSlidingWindow(int[] nums, int k)` static method
    - Implement monotonic deque approach maintaining indices in decreasing value order
    - Handle edge cases: null or empty array returns empty array
    - Return array of length (n - k + 1)
    - Include full Javadoc block
    - Use expanded forms in body
    - _Requirements: 7.1, 7.2, 7.3, 7.4, 7.5, 7.7, 9.1, 9.2, 9.3, 9.4, 9.5_

  - [x] 8.2 Write property test for Sliding Window Maximum
    - **Property 9: Sliding Window Maximum Correctness**
    - Generate random arrays of length 1-50 with valid k values
    - Verify result length is (n - k + 1) and each element equals the max in its window (verified against naive O(n*k) reference)
    - **Validates: Requirements 7.1, 7.4**

- [x] 9. Checkpoint - Ensure all tests pass
  - Ensure all tests pass, ask the user if questions arise.

- [x] 10. Implement Serialize and Deserialize Binary Tree
  - [x] 10.1 Create `serialize(TreeNode root)` and `deserialize(String data)` static methods with helpers
    - Implement preorder traversal with "null" markers for null nodes, comma-separated
    - Add private static `serializeHelper(TreeNode node, StringBuilder sb)` helper
    - Add private static `deserializeHelper(Queue<String> queue)` helper
    - Handle edge cases: null root serializes to "null", deserialize("null") returns null
    - Include full Javadoc blocks for both public methods
    - Use expanded forms in body
    - _Requirements: 8.1, 8.2, 8.3, 8.4, 8.5, 8.6, 8.8, 9.1, 9.2, 9.3, 9.4, 9.5_

  - [x] 10.2 Write property test for Serialize/Deserialize round trip
    - **Property 10: Serialize/Deserialize Binary Tree Round Trip**
    - Generate random binary trees of depth 0-5
    - Verify `deserialize(serialize(tree))` produces a structurally identical tree with same node values
    - **Validates: Requirements 8.5**

- [x] 11. Add demo blocks in main() for all eight algorithms
  - [x] 11.1 Add demo blocks for LRU Cache, Trapping Rain Water, Merge K Sorted Lists, and Longest Palindromic Substring
    - Add separator comment blocks matching existing format (`/* ========= ... ========= */`)
    - Create representative example calls for each algorithm
    - Print algorithm name and result, end each block with `System.out.println()`
    - _Requirements: 1.8, 2.5, 3.6, 4.6, 10.1, 10.2, 10.3, 10.4_

  - [x] 11.2 Add demo blocks for Subsets, Permutations, LCS, Sliding Window Maximum, and Serialize/Deserialize
    - Add separator comment blocks matching existing format
    - Create representative example calls for each algorithm
    - Print algorithm name and result, end each block with `System.out.println()`
    - _Requirements: 5.6, 5.7, 6.5, 7.6, 8.7, 10.1, 10.2, 10.3, 10.4_

- [x] 12. Write unit tests for all eight algorithms
  - [x] 12.1 Write unit tests for LRU Cache, Trapping Rain Water, and Merge K Sorted Lists
    - Test edge cases: capacity=1, null inputs, empty arrays, single-element inputs
    - Test known LeetCode examples for each algorithm
    - Test boundary conditions: get on non-existent key, eviction at capacity
    - _Requirements: 1.2, 1.3, 1.4, 1.5, 2.1, 2.2, 3.1, 3.3, 3.4_

  - [x] 12.2 Write unit tests for Longest Palindromic Substring, Subsets, and Permutations
    - Test edge cases: empty string, single character, all-same characters
    - Test known examples: "babad" → "bab", subsets of [1,2,3], permutations of [1,2,3]
    - Test boundary conditions: even-length palindromes, empty array inputs
    - _Requirements: 4.1, 4.2, 4.3, 4.4, 5.1, 5.2, 5.3, 5.4_

  - [x] 12.3 Write unit tests for LCS, Sliding Window Maximum, and Serialize/Deserialize
    - Test edge cases: empty strings, k=1, k=n, null trees
    - Test known examples: LCS of "abcde"/"ace" → 3, sliding window of [1,3,-1,-3,5,3,6,7] with k=3
    - Test boundary conditions: single-node tree, all-same-value array
    - _Requirements: 6.1, 6.2, 7.1, 7.2, 7.4, 8.4, 8.5_

- [x] 13. Final checkpoint - Ensure all tests pass
  - Ensure all tests pass, ask the user if questions arise.

## Notes

- Tasks marked with `*` are optional and can be skipped for faster MVP
- Each task references specific requirements for traceability
- Checkpoints ensure incremental validation
- Property tests validate universal correctness properties from the design document
- Unit tests validate specific examples and edge cases
- All code goes in Main.java following existing patterns (static methods, inner class for LRU Cache)
- Test files: `src/test/java/MainPropertyTest.java` (property tests) and `src/test/java/MainUnitTest.java` (unit tests)
- Coding style: i++ in for-loop headers only, expanded forms (x = x + 1) in bodies, 4-space indentation

## Task Dependency Graph

```json
{
  "waves": [
    { "id": 0, "tasks": ["1.1", "2.1", "7.1"] },
    { "id": 1, "tasks": ["1.2", "1.3", "2.2", "3.1", "5.1", "7.2"] },
    { "id": 2, "tasks": ["3.2", "5.2", "6.1", "6.2", "8.1"] },
    { "id": 3, "tasks": ["6.3", "6.4", "8.2", "10.1"] },
    { "id": 4, "tasks": ["10.2", "11.1", "11.2"] },
    { "id": 5, "tasks": ["12.1", "12.2", "12.3"] }
  ]
}
```
