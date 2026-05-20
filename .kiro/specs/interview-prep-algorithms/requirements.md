# Requirements Document

## Introduction

This feature expands and refines a Java-based DSA interview preparation file targeting Amazon SDE II (intermediate level) coding interviews. The goal is to add frequently asked Amazon algorithms, refactor existing code for clarity and memorization, and enforce a consistent coding style that avoids compound assignment operators.

## Glossary

- **Main_File**: The single Java source file (`Main.java`) containing all algorithm implementations and helper classes
- **Algorithm_Method**: A static method in the Main class implementing a specific DSA problem solution
- **Comment_Block**: The Javadoc-style comment above each Algorithm_Method explaining the problem, idea, reasoning, example, and complexity
- **Coding_Style**: The set of formatting conventions applied to all Algorithm_Methods, including the prohibition of compound assignment operators
- **New_Algorithm**: An Algorithm_Method not currently present in the Main_File that addresses a frequently asked Amazon SDE II interview topic
- **Refactored_Algorithm**: An existing Algorithm_Method rewritten for improved clarity and simplicity without changing its correctness

## Requirements

### Requirement 1: Add New Amazon SDE II Interview Algorithms

**User Story:** As an interview candidate, I want additional frequently asked Amazon SDE II algorithms added to the Main_File, so that I have a comprehensive study reference covering key topics.

#### Acceptance Criteria

1. WHEN the Main_File is updated, THE Main_File SHALL contain a New_Algorithm for Depth-First Search graph traversal using recursion
2. WHEN the Main_File is updated, THE Main_File SHALL contain a New_Algorithm for Number of Islands using DFS grid traversal
3. WHEN the Main_File is updated, THE Main_File SHALL contain a New_Algorithm for Maximum Subarray sum using Kadane's algorithm
4. WHEN the Main_File is updated, THE Main_File SHALL contain a New_Algorithm for Merge Sort using divide and conquer
5. WHEN the Main_File is updated, THE Main_File SHALL contain a New_Algorithm for Product of Array Except Self without using division
6. WHEN the Main_File is updated, THE Main_File SHALL contain a New_Algorithm for Reverse a Linked List iteratively
7. WHEN the Main_File is updated, THE Main_File SHALL contain a New_Algorithm for Binary Tree Level Order Traversal using BFS
8. WHEN the Main_File is updated, THE Main_File SHALL contain a New_Algorithm for Top K Frequent Elements using a HashMap and priority queue
9. WHEN the Main_File is updated, THE Main_File SHALL contain a New_Algorithm for Group Anagrams using sorted-key HashMap grouping
10. WHEN the Main_File is updated, THE Main_File SHALL contain a New_Algorithm for Coin Change using bottom-up dynamic programming
11. WHEN the Main_File is updated, THE Main_File SHALL contain a New_Algorithm for Climbing Stairs using dynamic programming
12. WHEN the Main_File is updated, THE Main_File SHALL contain a New_Algorithm for Container With Most Water using two pointers
13. WHEN the Main_File is updated, THE Main_File SHALL contain a New_Algorithm for Word Search using backtracking on a 2D grid
14. WHEN the Main_File is updated, THE Main_File SHALL contain a New_Algorithm for Rotate Array by k positions in-place using reversal
15. WHEN the Main_File is updated, THE Main_File SHALL compile without errors using `javac Main.java` with all existing and new algorithms present
16. WHEN a New_Algorithm is added, THE New_Algorithm SHALL include a Javadoc comment containing: PROBLEM description, IDEA summary, WHY IT WORKS explanation, EXAMPLE with sample input and expected output, TIME COMPLEXITY in Big-O notation, and SPACE COMPLEXITY in Big-O notation
17. WHEN a New_Algorithm is added, THE main() method SHALL contain a demonstration call for that algorithm that prints the algorithm name and its output for the documented example input

### Requirement 2: Refactor Existing Algorithms for Clarity

**User Story:** As an interview candidate, I want existing algorithms refactored to be simpler and clearer, so that I can understand and memorize them more easily.

#### Acceptance Criteria

1. THE each Refactored_Algorithm SHALL produce identical output to the original Algorithm_Method for the same input, verified by the existing main method test cases passing with unchanged printed results
2. THE each Refactored_Algorithm SHALL use descriptive variable names instead of single-letter names, except for loop index variables (i, j, k) in standard iteration patterns and short-lived variables whose scope is 3 lines or fewer
3. THE each Refactored_Algorithm SHALL separate logical steps with blank lines between: variable initialization, loop/iteration blocks, conditional blocks, and return statements
4. WHEN a Refactored_Algorithm uses a loop, THE Refactored_Algorithm SHALL use expanded assignment forms (e.g., `sum = sum + num` instead of `sum += num`) and avoid combining multiple operations in a single expression (e.g., `arr[k++] = a[i++]` shall be split into separate assignment and increment statements)
5. THE each Comment_Block SHALL follow the existing format: PROBLEM, IDEA, WHY IT WORKS, EXAMPLE, TIME COMPLEXITY, SPACE COMPLEXITY
6. WHEN a Refactored_Algorithm contains a nested loop, THE Refactored_Algorithm SHALL extract the inner logic into a named helper method if the inner loop body exceeds 5 statements

### Requirement 3: Enforce Coding Style Conventions

**User Story:** As an interview candidate, I want a consistent coding style across all algorithms, so that the code is uniform and easier to read during study sessions.

#### Acceptance Criteria

1. THE Main_File SHALL use expanded assignment expressions (e.g., `sum = sum + num`) instead of compound assignment operators (`+=`, `-=`, `*=`, `/=`, `%=`) in all Algorithm_Methods
2. THE Main_File SHALL use expanded increment expressions (e.g., `i = i + 1`) instead of increment operators (both `i++` and `++i`) in all Algorithm_Methods
3. THE Main_File SHALL use expanded decrement expressions (e.g., `i = i - 1`) instead of decrement operators (both `i--` and `--i`) in all Algorithm_Methods
4. IF an increment, decrement, or compound assignment operator appears inline within an expression (e.g., `arr[i++]`, `result[index--]`, `arr[j++] = arr[i]`), THEN THE Main_File SHALL split it into two separate statements: one performing the operation on the variable and one using the variable's value
5. THE Main_File SHALL declare each variable on its own line rather than using comma-separated declarations, including within for-loop initializers (e.g., `int i = 0, j = 0` becomes two separate declaration statements before the loop, or the loop is restructured to initialize one variable)
6. THE Main_File SHALL use consistent indentation of 4 space characters (not tabs) throughout all Algorithm_Methods

### Requirement 4: Maintain Structural Organization

**User Story:** As an interview candidate, I want the file to remain well-organized, so that I can quickly locate specific algorithms during review.

#### Acceptance Criteria

1. THE Main_File SHALL keep all Algorithm_Methods as static methods inside the Main class
2. THE Main_File SHALL keep the ListNode and TreeNode helper classes defined before the Main class
3. WHEN a New_Algorithm is added, THE Main_File SHALL include a test invocation in the main method that prints the algorithm name, calls the method with sample input, and prints the returned result
4. WHEN a New_Algorithm is added, THE Comment_Block SHALL include the pattern category as one of the following: Two Pointers, Sliding Window, Hashing, DFS, BFS, Dynamic Programming, Backtracking, Binary Search, Stack, Linked List, Divide and Conquer, or Greedy
5. THE Main_File SHALL separate each test invocation in the main method with a section comment block consisting of a line of at least 40 "=" characters surrounding the algorithm name
6. WHEN a New_Algorithm is added, THE Comment_Block SHALL contain the following fields in order: PROBLEM, IDEA, WHY IT WORKS, EXAMPLE (with Input and Output), TIME COMPLEXITY, and SPACE COMPLEXITY
