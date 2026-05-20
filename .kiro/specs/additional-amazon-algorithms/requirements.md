# Requirements Document

## Introduction

This feature adds eight additional Amazon SDE interview algorithms to the existing Main.java file. Each algorithm follows the established project conventions: static methods inside the Main class, Javadoc with PROBLEM/IDEA/WHY IT WORKS/EXAMPLE/TIME COMPLEXITY/SPACE COMPLEXITY sections, coding style with i++ in for-loop headers and expanded forms in bodies, and demo calls in main() with separator blocks.

## Glossary

- **Main_Class**: The public class `Main` in Main.java containing all static algorithm methods and the main() entry point
- **LRU_Cache**: An inner class within Main_Class implementing a Least Recently Used cache with O(1) get and put operations
- **Algorithm_Method**: A public static method within Main_Class implementing a specific algorithm
- **Javadoc_Block**: A documentation comment preceding each Algorithm_Method following the PROBLEM/IDEA/WHY IT WORKS/EXAMPLE/TIME COMPLEXITY/SPACE COMPLEXITY format
- **Demo_Block**: A section in main() that demonstrates an Algorithm_Method, preceded by a separator comment block
- **Separator_Comment**: A multi-line comment block using the pattern `/* ========= ... ========= */` followed by the algorithm name
- **ListNode**: The existing singly-linked list node class with val and next fields
- **TreeNode**: The existing binary tree node class with val, left, and right fields
- **Inner_Class**: A non-static class defined inside Main_Class (following the MinStack pattern)
- **Coding_Style**: The project convention using i++ in for-loop headers, expanded assignment forms (e.g., `x = x + 1`) in method bodies, no compound operators in bodies, and 4-space indentation

## Requirements

### Requirement 1: LRU Cache Implementation

**User Story:** As a developer preparing for Amazon SDE interviews, I want an LRU Cache implementation, so that I can practice the design pattern combining HashMap and doubly-linked list.

#### Acceptance Criteria

1. THE Main_Class SHALL contain an Inner_Class named `LRUCache` that implements a least recently used cache with a configurable capacity
2. WHEN the `get` method is called with a key that exists in the LRU_Cache, THE LRU_Cache SHALL return the associated value and mark the entry as most recently used
3. WHEN the `get` method is called with a key that does not exist in the LRU_Cache, THE LRU_Cache SHALL return -1
4. WHEN the `put` method is called and the LRU_Cache is at capacity, THE LRU_Cache SHALL evict the least recently used entry before inserting the new entry
5. WHEN the `put` method is called with a key that already exists, THE LRU_Cache SHALL update the value and mark the entry as most recently used
6. THE LRU_Cache SHALL provide O(1) time complexity for both get and put operations
7. THE LRU_Cache SHALL include a Javadoc_Block preceding the class definition
8. THE main() method SHALL contain a Demo_Block for LRU_Cache with a Separator_Comment

### Requirement 2: Trapping Rain Water Implementation

**User Story:** As a developer preparing for Amazon SDE interviews, I want a Trapping Rain Water solution, so that I can practice the two-pointer technique for elevation map problems.

#### Acceptance Criteria

1. THE Main_Class SHALL contain an Algorithm_Method named `trap` that accepts an integer array of elevation heights and returns the total units of trapped rain water
2. WHEN the input array has fewer than 3 elements, THE Algorithm_Method SHALL return 0
3. THE Algorithm_Method SHALL compute the trapped water using a two-pointer approach with O(n) time complexity and O(1) space complexity
4. THE Algorithm_Method SHALL include a Javadoc_Block
5. THE main() method SHALL contain a Demo_Block for Trapping Rain Water with a Separator_Comment
6. THE Algorithm_Method SHALL follow the Coding_Style conventions

### Requirement 3: Merge K Sorted Lists Implementation

**User Story:** As a developer preparing for Amazon SDE interviews, I want a Merge K Sorted Lists solution, so that I can practice divide-and-conquer and priority queue patterns with linked lists.

#### Acceptance Criteria

1. THE Main_Class SHALL contain an Algorithm_Method named `mergeKLists` that accepts an array of ListNode heads and returns a single merged sorted ListNode list
2. THE Algorithm_Method SHALL reuse the existing ListNode class
3. WHEN the input array is empty or null, THE Algorithm_Method SHALL return null
4. WHEN the input array contains lists of varying lengths, THE Algorithm_Method SHALL merge all nodes in sorted order
5. THE Algorithm_Method SHALL include a Javadoc_Block
6. THE main() method SHALL contain a Demo_Block for Merge K Sorted Lists with a Separator_Comment
7. THE Algorithm_Method SHALL follow the Coding_Style conventions

### Requirement 4: Longest Palindromic Substring Implementation

**User Story:** As a developer preparing for Amazon SDE interviews, I want a Longest Palindromic Substring solution, so that I can practice the expand-around-center technique.

#### Acceptance Criteria

1. THE Main_Class SHALL contain an Algorithm_Method named `longestPalindrome` that accepts a string and returns the longest palindromic substring
2. WHEN the input string is empty, THE Algorithm_Method SHALL return an empty string
3. WHEN multiple palindromic substrings share the longest length, THE Algorithm_Method SHALL return the first one found
4. THE Algorithm_Method SHALL handle both odd-length and even-length palindromes
5. THE Algorithm_Method SHALL include a Javadoc_Block
6. THE main() method SHALL contain a Demo_Block for Longest Palindromic Substring with a Separator_Comment
7. THE Algorithm_Method SHALL follow the Coding_Style conventions

### Requirement 5: Subsets and Permutations Implementation

**User Story:** As a developer preparing for Amazon SDE interviews, I want Subsets and Permutations solutions, so that I can practice backtracking patterns.

#### Acceptance Criteria

1. THE Main_Class SHALL contain an Algorithm_Method named `subsets` that accepts an integer array and returns all possible subsets (the power set)
2. THE Main_Class SHALL contain an Algorithm_Method named `permute` that accepts an integer array and returns all possible permutations
3. THE `subsets` method SHALL return 2^n subsets for an input array of length n, including the empty set and the full set
4. THE `permute` method SHALL return n! permutations for an input array of length n with distinct elements
5. EACH Algorithm_Method SHALL include a Javadoc_Block
6. THE main() method SHALL contain a Demo_Block for Subsets with a Separator_Comment
7. THE main() method SHALL contain a Demo_Block for Permutations with a Separator_Comment
8. EACH Algorithm_Method SHALL follow the Coding_Style conventions

### Requirement 6: Longest Common Subsequence Implementation

**User Story:** As a developer preparing for Amazon SDE interviews, I want a Longest Common Subsequence solution, so that I can practice 2D dynamic programming.

#### Acceptance Criteria

1. THE Main_Class SHALL contain an Algorithm_Method named `longestCommonSubsequence` that accepts two strings and returns the length of the longest common subsequence
2. WHEN either input string is empty, THE Algorithm_Method SHALL return 0
3. THE Algorithm_Method SHALL use a bottom-up dynamic programming approach with a 2D table
4. THE Algorithm_Method SHALL include a Javadoc_Block
5. THE main() method SHALL contain a Demo_Block for Longest Common Subsequence with a Separator_Comment
6. THE Algorithm_Method SHALL follow the Coding_Style conventions

### Requirement 7: Sliding Window Maximum Implementation

**User Story:** As a developer preparing for Amazon SDE interviews, I want a Sliding Window Maximum solution, so that I can practice the monotonic deque pattern.

#### Acceptance Criteria

1. THE Main_Class SHALL contain an Algorithm_Method named `maxSlidingWindow` that accepts an integer array and a window size k, and returns an array of maximum values for each sliding window position
2. WHEN the input array is empty, THE Algorithm_Method SHALL return an empty array
3. THE Algorithm_Method SHALL use a deque-based approach to achieve O(n) time complexity
4. THE Algorithm_Method SHALL return an array of length (n - k + 1) where n is the input array length
5. THE Algorithm_Method SHALL include a Javadoc_Block
6. THE main() method SHALL contain a Demo_Block for Sliding Window Maximum with a Separator_Comment
7. THE Algorithm_Method SHALL follow the Coding_Style conventions

### Requirement 8: Serialize and Deserialize Binary Tree Implementation

**User Story:** As a developer preparing for Amazon SDE interviews, I want a Serialize/Deserialize Binary Tree solution, so that I can practice tree traversal and string encoding patterns.

#### Acceptance Criteria

1. THE Main_Class SHALL contain an Algorithm_Method named `serialize` that accepts a TreeNode root and returns a string representation of the binary tree
2. THE Main_Class SHALL contain an Algorithm_Method named `deserialize` that accepts a string representation and returns the reconstructed TreeNode root
3. THE Algorithm_Methods SHALL reuse the existing TreeNode class
4. WHEN the `serialize` method receives a null root, THE Algorithm_Method SHALL return a representation that `deserialize` can reconstruct as null
5. WHEN `deserialize` is called on the output of `serialize`, THE Algorithm_Method SHALL produce a tree structurally identical to the original tree with the same node values
6. EACH Algorithm_Method SHALL include a Javadoc_Block
7. THE main() method SHALL contain a Demo_Block for Serialize/Deserialize Binary Tree with a Separator_Comment
8. EACH Algorithm_Method SHALL follow the Coding_Style conventions

### Requirement 9: Coding Style Compliance

**User Story:** As a developer maintaining consistency in the codebase, I want all new algorithms to follow the established coding style, so that the file remains uniform and readable.

#### Acceptance Criteria

1. THE Main_Class SHALL use `i++` syntax exclusively within for-loop headers for all new Algorithm_Methods
2. THE Main_Class SHALL use expanded assignment forms (e.g., `x = x + 1`) in all new method bodies instead of compound operators
3. THE Main_Class SHALL use 4-space indentation for all new code
4. EACH new Algorithm_Method SHALL be declared as `public static` within Main_Class
5. EACH new Javadoc_Block SHALL contain PROBLEM, IDEA, WHY IT WORKS, EXAMPLE, TIME COMPLEXITY, and SPACE COMPLEXITY sections

### Requirement 10: Demo Integration

**User Story:** As a developer running the program, I want all new algorithms demonstrated in main(), so that I can verify correctness by running the file.

#### Acceptance Criteria

1. THE main() method SHALL contain Demo_Blocks for all eight new algorithms appended after the existing demo blocks
2. EACH Demo_Block SHALL be preceded by a Separator_Comment matching the existing format
3. EACH Demo_Block SHALL print the algorithm name followed by the result of a representative example call
4. EACH Demo_Block SHALL end with a `System.out.println()` call to produce a blank line separator
