import java.util.*;

class ListNode {
    int val;
    ListNode next;
    ListNode(int val) { this.val = val; }
}

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode(int val) { this.val = val; }
}

/**
 * ╔═══════════════════════════════════════════════════════════════════════════╗
 * ║              MAIN CLASS CONTAINING ALL DSA PATTERNS                      ║
 * ║              Amazon SDE II Interview Preparation                         ║
 * ╚═══════════════════════════════════════════════════════════════════════════╝
 *
 * Purpose:
 * - Practice common interview algorithms
 * - Learn patterns (two pointers, sliding window, hashing, recursion, DP, etc.)
 * - Build pattern recognition: read problem → identify pattern → code solution
 *
 * ┌─────────────────────────────────────────────────────────────────────────┐
 * │                    PATTERN RECOGNITION CHEAT SHEET                       │
 * ├─────────────────────────────────────────────────────────────────────────┤
 * │                                                                         │
 * │  TRIGGER WORDS → PATTERN → DATA STRUCTURE                               │
 * │                                                                         │
 * │  "sorted array" + "find pair/target"                                    │
 * │      → Two Pointers (left/right converging)                             │
 * │                                                                         │
 * │  "subarray" + "sum/length" + "contiguous"                               │
 * │      → Sliding Window (fixed or variable size)                          │
 * │                                                                         │
 * │  "substring" + "unique/no repeating"                                    │
 * │      → Sliding Window + HashSet                                         │
 * │                                                                         │
 * │  "frequency" / "count occurrences" / "anagram" / "group by"             │
 * │      → HashMap frequency counting                                       │
 * │                                                                         │
 * │  "find complement" / "two sum" / "pair exists"                          │
 * │      → HashMap complement lookup                                        │
 * │                                                                         │
 * │  "matching brackets" / "valid nesting" / "undo"                         │
 * │      → Stack                                                            │
 * │                                                                         │
 * │  "k-th largest/smallest" / "top k" / "stream"                           │
 * │      → Heap (PriorityQueue)                                             │
 * │                                                                         │
 * │  "minimum/maximum" + "subarray/subsequence" + "optimal"                 │
 * │      → Dynamic Programming                                              │
 * │                                                                         │
 * │  "all combinations" / "all permutations" / "all subsets"                │
 * │      → Backtracking                                                     │
 * │                                                                         │
 * │  "shortest path" / "level by level" / "minimum steps"                   │
 * │      → BFS (Queue)                                                      │
 * │                                                                         │
 * │  "connected components" / "island" / "path exists"                      │
 * │      → DFS (Recursion or Stack)                                         │
 * │                                                                         │
 * │  "sorted" + "O(log n)" / "search" + "rotated"                          │
 * │      → Binary Search                                                    │
 * │                                                                         │
 * │  "linked list" + "cycle" / "middle" / "intersection"                    │
 * │      → Fast & Slow Pointers                                             │
 * │                                                                         │
 * │  "prefix/autocomplete" / "word search" / "dictionary"                   │
 * │      → Trie (Prefix Tree)                                               │
 * │                                                                         │
 * │  "intervals" / "overlapping" / "merge" / "schedule"                     │
 * │      → Sort by start + Heap or Sweep Line                               │
 * │                                                                         │
 * │  "dependency order" / "prerequisites" / "build order"                   │
 * │      → Topological Sort (BFS with indegree)                             │
 * │                                                                         │
 * │  "cache" / "recent" / "evict oldest"                                    │
 * │      → HashMap + Doubly Linked List (LRU)                               │
 * │                                                                         │
 * │  "maximum in window" / "next greater element"                           │
 * │      → Monotonic Deque/Stack                                            │
 * │                                                                         │
 * │  "product except self" / "running sum" / "range query"                  │
 * │      → Prefix/Suffix arrays                                             │
 * │                                                                         │
 * └─────────────────────────────────────────────────────────────────────────┘
 *
 * ┌─────────────────────────────────────────────────────────────────────────┐
 * │                    HOW TO APPROACH A NEW PROBLEM                         │
 * ├─────────────────────────────────────────────────────────────────────────┤
 * │                                                                         │
 * │  1. READ the problem → identify INPUT type (array, string, tree, graph) │
 * │  2. SPOT trigger words (see above)                                      │
 * │  3. ASK: What are the constraints? (size, sorted?, duplicates?)         │
 * │  4. MATCH to a pattern                                                  │
 * │  5. RECALL the template for that pattern                                │
 * │  6. ADAPT the template to the specific problem                          │
 * │  7. VERIFY with the example, then analyze time/space                    │
 * │                                                                         │
 * └─────────────────────────────────────────────────────────────────────────┘
 *
 * ┌─────────────────────────────────────────────────────────────────────────┐
 * │                    ALGORITHMS IN THIS FILE (BY PATTERN)                  │
 * ├─────────────────────────────────────────────────────────────────────────┤
 * │                                                                         │
 * │  TWO POINTERS:                                                          │
 * │    - Three Sum, Two Sum II, Sorted Squares, Container With Most Water   │
 * │    - Remove Duplicates, Reverse String, Trapping Rain Water             │
 * │                                                                         │
 * │  SLIDING WINDOW:                                                        │
 * │    - Max Sum Subarray (fixed), Min Size Subarray (variable)             │
 * │    - Longest Substring Without Repeating, Sliding Window Maximum        │
 * │                                                                         │
 * │  HASH MAP:                                                              │
 * │    - Two Sum, Sum of Unique, Majority Element, Group Anagrams           │
 * │    - Character Frequency, Valid Anagram                                 │
 * │                                                                         │
 * │  STACK:                                                                 │
 * │    - Valid Parentheses, Min Stack                                        │
 * │                                                                         │
 * │  HEAP / PRIORITY QUEUE:                                                 │
 * │    - Top K Frequent Elements, Meeting Rooms II                          │
 * │                                                                         │
 * │  LINKED LIST:                                                           │
 * │    - Cycle Detection, Middle Node, Reverse, Merge Two/K Lists           │
 * │                                                                         │
 * │  BINARY SEARCH:                                                         │
 * │    - Classic Binary Search                                              │
 * │                                                                         │
 * │  TREES:                                                                 │
 * │    - LCA, Level Order, Serialize/Deserialize                            │
 * │                                                                         │
 * │  GRAPH:                                                                 │
 * │    - BFS, DFS, Number of Islands                                        │
 * │                                                                         │
 * │  DYNAMIC PROGRAMMING:                                                   │
 * │    - Fibonacci, Climbing Stairs, Coin Change, Max Subarray (Kadane)     │
 * │    - LCS, Longest Palindromic Substring                                 │
 * │                                                                         │
 * │  BACKTRACKING:                                                          │
 * │    - Subsets, Permutations, Word Search                                 │
 * │                                                                         │
 * │  TRIE:                                                                  │
 * │    - Word Dictionary (Add and Search Words)                             │
 * │                                                                         │
 * │  INTERVALS:                                                             │
 * │    - Meeting Rooms II (Min Heap + Sweep Line)                           │
 * │                                                                         │
 * │  DESIGN:                                                                │
 * │    - LRU Cache, Min Stack, Word Dictionary                              │
 * │                                                                         │
 * │  DIVIDE AND CONQUER:                                                    │
 * │    - Merge Sort, Merge K Sorted Lists                                   │
 * │                                                                         │
 * │  PREFIX/SUFFIX:                                                         │
 * │    - Product of Array Except Self, Rotate Array                         │
 * │                                                                         │
 * └─────────────────────────────────────────────────────────────────────────┘
 */
public class Main {

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Three Sum (3Sum)
     * PATTERN: Two Pointers + Sorting
     * LEETCODE: #15 - 3Sum
     * DIFFICULTY: Medium
     * TAGS: Array, Two Pointers, Sorting
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * Given an integer array nums, return all the triplets
     * [nums[i], nums[j], nums[k]] such that i != j, i != k, and j != k,
     * and nums[i] + nums[j] + nums[k] == 0.
     * Notice that the solution set must not contain duplicate triplets.
     *
     * HOW TO RECOGNIZE THIS PATTERN:
     * - "Find triplets/pairs that sum to X" → sort + two pointers
     * - "No duplicate results" → skip duplicates after sorting
     * - Reduces O(n^3) brute force to O(n^2)
     *
     * STEPS TO REMEMBER:
     * 1. Sort the array
     * 2. Fix one element (loop i from 0 to n-2)
     * 3. Use two pointers (left=i+1, right=end) to find pairs
     * 4. If sum == 0: record, skip duplicates on both sides
     * 5. If sum < 0: move left right (need bigger)
     * 6. If sum > 0: move right left (need smaller)
     * 7. Skip duplicate values of i (if arr[i] == arr[i-1])
     *
     * WHY IT WORKS:
     * Sorting enables directional movement. Fixing one element reduces
     * 3Sum to 2Sum. Skipping duplicates ensures unique triplets.
     *
     * INTERVIEW TIP:
     * Mention the sort first. Explain why you skip duplicates.
     * Edge case: array length < 3 → return empty.
     *
     * EXAMPLE:
     * Input: [-1, 0, 1, 2, -1, -4]
     * Sorted: [-4, -1, -1, 0, 1, 2]
     * i=0 (-4): left=-1, right=2 → sum=-3 < 0, move left...
     * i=1 (-1): left=-1, right=2 → sum=0 ✓ → [-1,-1,2]
     *           left=0, right=1 → sum=0 ✓ → [-1,0,1]
     * Output: [[-1,-1,2], [-1,0,1]]
     *
     * TIME COMPLEXITY: O(n^2) — sort is O(n log n), nested loop is O(n^2)
     * SPACE COMPLEXITY: O(k) where k = number of triplets found
     */
    public static List<List<Integer>> threeSum(int[] arr) {
        List<List<Integer>> result = new ArrayList<>();

        Arrays.sort(arr); // Step 1: Sort the array

        for (int i = 0; i < arr.length - 2; i++) {

            if (i > 0 && arr[i] == arr[i - 1]) continue;

            int left = i + 1;
            int right = arr.length - 1;

            while (left < right) {

                int sum = arr[i] + arr[left] + arr[right];

                if (sum == 0) {
                    result.add(Arrays.asList(arr[i], arr[left], arr[right]));

                    while (left < right && arr[left] == arr[left + 1]) {
                        left = left + 1;
                    }
                    while (left < right && arr[right] == arr[right - 1]) {
                        right = right - 1;
                    }

                    left = left + 1;
                    right = right - 1;

                } else if (sum < 0) {
                    left = left + 1;
                } else {
                    right = right - 1;
                }
            }
        }

        return result;
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Factorial with Memoization
     * PATTERN: Top-Down Dynamic Programming (Memoization)
     * TAGS: Recursion, Memoization, Math
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * Given a non-negative integer n, compute n! (n factorial).
     * Use memoization to cache previously computed results so that
     * repeated calls with the same input return in O(1).
     *
     * IDEA:
     * Break into subproblems and cache results.
     *
     * WHY IT WORKS:
     * Avoids repeated recursive calls.
     *
     * EXAMPLE:
     * Input: 5
     * Output: 120
     *
     * TIME COMPLEXITY: O(n)
     * SPACE COMPLEXITY: O(n)
     */
    public static long factorial(int number, Map<Integer, Long> memo) {
        if (number <= 1) return 1;

        if (memo.containsKey(number)) return memo.get(number);

        long result = number * factorial(number - 1, memo);
        memo.put(number, result);

        return result;
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Fibonacci with Memoization
     * PATTERN: Top-Down Dynamic Programming (Memoization)
     * LEETCODE: #509 - Fibonacci Number
     * DIFFICULTY: Easy
     * TAGS: Recursion, Memoization, Dynamic Programming
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * The Fibonacci numbers form a sequence such that each number is the
     * sum of the two preceding ones, starting from 0 and 1.
     * Given n, calculate F(n).
     * F(0) = 0, F(1) = 1, F(n) = F(n-1) + F(n-2) for n > 1.
     *
     * IDEA:
     * Store previous results to avoid recomputation.
     *
     * WHY IT WORKS:
     * Eliminates exponential recursion.
     *
     * EXAMPLE:
     * Input: 6
     * Output: 8
     *
     * TIME COMPLEXITY: O(n)
     * SPACE COMPLEXITY: O(n)
     */
    public static int fibonacci(int num, Map<Integer, Integer> memo) {
        if (num <= 1) return num;

        if (memo.containsKey(num)) return memo.get(num);

        int result = fibonacci(num - 1, memo) + fibonacci(num - 2, memo);
        memo.put(num, result);

        return result;
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Sum of Unique Elements
     * PATTERN: Hash Map Frequency Counting
     * LEETCODE: #1748 - Sum of Unique Elements
     * DIFFICULTY: Easy
     * TAGS: Array, Hash Table, Counting
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * You are given an integer array nums. The unique elements of an array
     * are the elements that appear exactly once in the array.
     * Return the sum of all the unique elements of nums.
     *
     * IDEA:
     * Count occurrences and sum elements appearing once.
     *
     * WHY IT WORKS:
     * HashMap gives O(1) frequency lookup.
     *
     * EXAMPLE:
     * Input: [1,2,2,3]
     * Output: 4
     *
     * TIME COMPLEXITY: O(n)
     * SPACE COMPLEXITY: O(n)
     */
    public static int sumOfUniqueElements(int[] arr) {

        Map<Integer, Integer> map = new HashMap<>();
        int sum = 0;

        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        for (int key : map.keySet()) {
            if (map.get(key) == 1) {
                sum = sum + key;
            }
        }

        return sum;
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Remove Duplicate Characters
     * PATTERN: Sorting + Two Pointers (In-Place Deduplication)
     * TAGS: String, Sorting, Two Pointers
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * Given a string, return an array of its unique characters in sorted
     * order. Remove all duplicate characters so each character appears
     * only once.
     *
     * IDEA:
     * Sort string so duplicates are adjacent, then filter.
     *
     * WHY IT WORKS:
     * Sorting groups duplicates together.
     *
     * EXAMPLE:
     * Input: "banana"
     * Output: ['a','b','n']
     *
     * TIME COMPLEXITY: O(n log n)
     * SPACE COMPLEXITY: O(n)
     */
    public static char[] removeDuplicateCharacters(String str) {

        if (str.isEmpty()) return new char[]{};

        char[] arr = str.toCharArray();
        Arrays.sort(arr);

        int j = 1;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] != arr[i - 1]) {
                arr[j] = arr[i];
                j = j + 1;
            }
        }

        return Arrays.copyOf(arr, j);
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Majority Element (Hash Map approach)
     * PATTERN: Hash Map Frequency Counting
     * LEETCODE: #169 - Majority Element
     * DIFFICULTY: Easy
     * TAGS: Array, Hash Table, Counting
     * NOTE: Optimal approach is Boyer-Moore Voting Algorithm (O(1) space)
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * Given an array nums of size n, return the majority element.
     * The majority element is the element that appears more than ⌊n / 2⌋
     * times. You may assume that the majority element always exists in
     * the array.
     *
     * IDEA:
     * Count frequency of each element.
     *
     * WHY IT WORKS:
     * Majority element appears more than n/2 times.
     *
     * EXAMPLE:
     * Input: [2,2,1,2]
     * Output: 2
     *
     * TIME COMPLEXITY: O(n)
     * SPACE COMPLEXITY: O(n)
     */
    public static int getMajorityElement(int[] arr) {

        Map<Integer, Integer> map = new HashMap<>();
        int majority = 0;

        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        for (int key : map.keySet()) {
            if (map.get(key) > arr.length / 2) {
                majority = key;
            }
        }

        return majority;
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Remove Duplicates from Sorted Array
     * PATTERN: Two Pointers (Slow/Fast In-Place)
     * LEETCODE: #26 - Remove Duplicates from Sorted Array
     * DIFFICULTY: Easy
     * TAGS: Array, Two Pointers
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * Given an integer array nums sorted in non-decreasing order, remove
     * the duplicates in-place such that each unique element appears only
     * once. The relative order of the elements should be kept the same.
     * Return k after placing the final result in the first k slots of nums.
     *
     * IDEA:
     * Overwrite duplicates using slow pointer.
     *
     * WHY IT WORKS:
     * Sorted array ensures duplicates are adjacent.
     *
     * EXAMPLE:
     * Input: [1,1,2,3,3]
     * Output: [1,2,3]
     *
     * TIME COMPLEXITY: O(n)
     * SPACE COMPLEXITY: O(1)
     */
    public static int[] removeDuplicates(int[] arr) {

        int j = 1;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] != arr[i - 1]) {
                arr[j] = arr[i];
                j = j + 1;
            }
        }

        return Arrays.copyOf(arr, j);
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Valid Anagram
     * PATTERN: Sorting Comparison
     * LEETCODE: #242 - Valid Anagram
     * DIFFICULTY: Easy
     * TAGS: String, Sorting, Hash Table
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * Given two strings s and t, return true if t is an anagram of s,
     * and false otherwise. An anagram is a word formed by rearranging
     * the letters of a different word, using all the original letters
     * exactly once.
     *
     * IDEA:
     * Sort both strings and compare.
     *
     * WHY IT WORKS:
     * Anagrams contain same characters in different order.
     *
     * EXAMPLE:
     * Input: "listen", "silent"
     * Output: true
     *
     * TIME COMPLEXITY: O(n log n)
     * SPACE COMPLEXITY: O(n)
     */
    public static Boolean isAnagram(String str1, String str2) {

        if (str1.length() != str2.length()) return false;

        char[] sortedChars1 = str1.toCharArray();
        char[] sortedChars2 = str2.toCharArray();

        Arrays.sort(sortedChars1);
        Arrays.sort(sortedChars2);

        return Arrays.equals(sortedChars1, sortedChars2);
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Character Frequency Encoding (Run-Length Encoding variant)
     * PATTERN: Hash Map Counting
     * SIMILAR TO: #443 - String Compression (LeetCode)
     * TAGS: String, Hash Table, Counting
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * Given a string, return a new string where each character is followed
     * by its frequency count. For example, "aab" becomes "a2b1".
     * This is similar to run-length encoding used in data compression.
     *
     * IDEA:
     * Count characters and build encoded string.
     *
     * WHY IT WORKS:
     * HashMap efficiently tracks frequency.
     *
     * EXAMPLE:
     * Input: "aab"
     * Output: "a2b1"
     *
     * TIME COMPLEXITY: O(n)
     * SPACE COMPLEXITY: O(k) where k = unique characters
     */
    public static String getCharacterOccurrence(String str) {

        Map<Character, Integer> map = new HashMap<>();
        StringBuilder sb = new StringBuilder();

        for (char c : str.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        for (char c : map.keySet()) {
            sb.append(c).append(map.get(c));
        }

        return sb.toString();
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Merge Two Sorted Lists
     * PATTERN: Two Pointers Merge
     * LEETCODE: #21 - Merge Two Sorted Lists
     * DIFFICULTY: Easy
     * TAGS: Linked List, Two Pointers, Merge
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * You are given the heads of two sorted linked lists list1 and list2.
     * Merge the two lists into one sorted list. The list should be made
     * by splicing together the nodes of the first two lists.
     * Return the head of the merged linked list.
     *
     * IDEA:
     * Compare elements and merge in order.
     *
     * WHY IT WORKS:
     * Both lists are already sorted.
     *
     * EXAMPLE:
     * Input: [1,3], [2,4]
     * Output: [1,2,3,4]
     *
     * TIME COMPLEXITY: O(n + m)
     * SPACE COMPLEXITY: O(n + m)
     */
    public static List<Integer> mergeSortedLists(List<Integer> l1, List<Integer> l2) {

        List<Integer> result = new ArrayList<>();

        int i = 0;
        int j = 0;

        while (i < l1.size() && j < l2.size()) {
            if (l1.get(i) <= l2.get(j)) {
                result.add(l1.get(i));
                i = i + 1;
            } else {
                result.add(l2.get(j));
                j = j + 1;
            }
        }

        while (i < l1.size()) {
            result.add(l1.get(i));
            i = i + 1;
        }

        while (j < l2.size()) {
            result.add(l2.get(j));
            j = j + 1;
        }

        return result;
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Two Sum II (Sorted Array - Two Pointers)
     * PATTERN: Two Pointers (Left/Right Converging)
     * LEETCODE: #167 - Two Sum II - Input Array Is Sorted
     * DIFFICULTY: Medium
     * TAGS: Array, Two Pointers, Binary Search
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * Given a 1-indexed array of integers numbers that is already sorted
     * in non-decreasing order, find two numbers such that they add up to
     * a specific target number. Return the indices of the two numbers.
     * You may not use the same element twice.
     *
     * IDEA:
     * Use left and right pointers to find target sum.
     *
     * WHY IT WORKS:
     * Sorting enables directional movement.
     *
     * EXAMPLE:
     * Input: [1,2,3,4], target=5
     * Output: [0,3]
     *
     * TIME COMPLEXITY: O(n)
     * SPACE COMPLEXITY: O(1)
     */
    public static int[] twoSum(int[] arr, int target) {

        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            int sum = arr[left] + arr[right];

            if (sum == target) return new int[]{left, right};
            if (sum < target) {
                left = left + 1;
            } else {
                right = right - 1;
            }
        }

        return new int[]{};
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Two Sum (Hash Map approach)
     * PATTERN: Hash Map Complement Lookup
     * LEETCODE: #1 - Two Sum
     * DIFFICULTY: Easy
     * TAGS: Array, Hash Table
     * NOTE: This is THE classic interview question. Amazon, Google, Meta
     *       all ask this. Works on unsorted arrays unlike the two-pointer
     *       version above.
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * Given an array of integers nums and an integer target, return
     * indices of the two numbers such that they add up to target.
     * You may assume that each input would have exactly one solution,
     * and you may not use the same element twice.
     *
     * HOW TO RECOGNIZE THIS PATTERN:
     * - "find two elements that sum to target" + unsorted array → HashMap
     * - "return indices" (not values) → need to store index in map
     * - Can't sort (would lose original indices) → HashMap is the way
     *
     * STEPS TO REMEMBER:
     * 1. Create HashMap<value, index>
     * 2. For each element: compute complement = target - current
     * 3. If complement exists in map → return [map.get(complement), i]
     * 4. Otherwise, store current value and index in map
     * 5. Return empty if no solution (shouldn't happen per constraints)
     *
     * WHY IT WORKS:
     * For each number, we check if its "partner" (target - num) was
     * already seen. HashMap gives O(1) lookup. Single pass suffices
     * because when we reach the second number of the pair, the first
     * is already in the map.
     *
     * INTERVIEW TIP:
     * Start by mentioning brute force O(n^2), then optimize to O(n)
     * with HashMap. Clarify: "Can I use the same element twice?" (No)
     * "Are there duplicates?" "Is there always exactly one solution?"
     *
     * EXAMPLE:
     * Input: [2,7,11,15], target=9
     * i=0: complement=9-2=7, map={} → not found, store {2:0}
     * i=1: complement=9-7=2, map={2:0} → found! return [0,1]
     * Output: [0,1]
     *
     * TIME COMPLEXITY: O(n) — single pass
     * SPACE COMPLEXITY: O(n) — HashMap stores up to n elements
     */
    public static int[] twoSum1(int[] arr, int target) {

        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            int complement = target - arr[i];

            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }

            map.put(arr[i], i);
        }

        return new int[]{};
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Squares of a Sorted Array
     * PATTERN: Two Pointers (Left/Right Converging)
     * LEETCODE: #977 - Squares of a Sorted Array
     * DIFFICULTY: Easy
     * TAGS: Array, Two Pointers, Sorting
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * Given an integer array nums sorted in non-decreasing order, return
     * an array of the squares of each number sorted in non-decreasing
     * order. The array may contain negative numbers.
     *
     * IDEA:
     * Compare absolute values from both ends.
     *
     * WHY IT WORKS:
     * Negative values may become large after squaring.
     *
     * EXAMPLE:
     * Input: [-4,-1,0,3,10]
     * Output: [0,1,9,16,100]
     *
     * TIME COMPLEXITY: O(n)
     * SPACE COMPLEXITY: O(n)
     */
    public static int[] sortedSquares(int[] arr) {

        int left = 0;
        int right = arr.length - 1;
        int[] result = new int[arr.length];
        int index = arr.length - 1;

        while (left <= right) {
            if (Math.abs(arr[left]) > Math.abs(arr[right])) {
                result[index] = arr[left] * arr[left];
                index = index - 1;
                left = left + 1;
            } else {
                result[index] = arr[right] * arr[right];
                index = index - 1;
                right = right - 1;
            }
        }

        return result;
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Merge Sorted Arrays
     * PATTERN: Two Pointers Merge (Merge Sort building block)
     * LEETCODE: #88 - Merge Sorted Array
     * DIFFICULTY: Easy
     * TAGS: Array, Two Pointers, Sorting
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * You are given two integer arrays nums1 and nums2, sorted in
     * non-decreasing order. Merge nums1 and nums2 into a single array
     * sorted in non-decreasing order.
     *
     * IDEA:
     * Compare both arrays and merge in sorted order.
     *
     * WHY IT WORKS:
     * Inputs are already sorted.
     *
     * EXAMPLE:
     * Input: [1,3], [2,4]
     * Output: [1,2,3,4]
     *
     * TIME COMPLEXITY: O(n + m)
     * SPACE COMPLEXITY: O(n + m)
     */
    public static int[] mergeSortedArrays(int[] firstArray, int[] secondArray) {

        int[] merged = new int[firstArray.length + secondArray.length];

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < firstArray.length && j < secondArray.length) {
            if (firstArray[i] <= secondArray[j]) {
                merged[k] = firstArray[i];
                k = k + 1;
                i = i + 1;
            } else {
                merged[k] = secondArray[j];
                k = k + 1;
                j = j + 1;
            }
        }

        while (i < firstArray.length) {
            merged[k] = firstArray[i];
            k = k + 1;
            i = i + 1;
        }

        while (j < secondArray.length) {
            merged[k] = secondArray[j];
            k = k + 1;
            j = j + 1;
        }

        return merged;
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Longest Substring Without Repeating Characters
     * PATTERN: Sliding Window (Variable Size) + Hash Set
     * LEETCODE: #3 - Longest Substring Without Repeating Characters
     * DIFFICULTY: Medium
     * TAGS: String, Sliding Window, Hash Table
     * NOTE: Very frequently asked at Amazon, Google, Meta, Microsoft.
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * Given a string s, find the length of the longest substring without
     * repeating characters. A substring is a contiguous non-empty
     * sequence of characters within a string.
     *
     * HOW TO RECOGNIZE THIS PATTERN:
     * - "longest/shortest substring" → sliding window
     * - "without repeating" → HashSet to track what's in window
     * - "contiguous" → confirms sliding window (not subsequence)
     *
     * STEPS TO REMEMBER:
     * 1. Initialize: left=0, right=0, HashSet, maxLength=0
     * 2. If char at right NOT in set → add it, update max, move right
     * 3. If char at right IS in set → remove char at left, move left
     * 4. Repeat until right reaches end
     * 5. Return max
     *
     * WHY IT WORKS:
     * The window always contains unique characters. When a duplicate
     * is found, we shrink from the left until the duplicate is removed.
     * This guarantees we check every valid substring.
     *
     * INTERVIEW TIP:
     * Explain the "expand right, shrink left" pattern clearly.
     * Alternative: use HashMap<Character, Index> to jump left pointer
     * directly to the position after the duplicate (slightly faster).
     *
     * EXAMPLE:
     * Input: "abcabcbb"
     * Window: [a]→[ab]→[abc](max=3)→remove a→[bca]→remove b→[cab]...
     * Output: 3 (The answer is "abc")
     *
     * TIME COMPLEXITY: O(n) — each char is added/removed at most once
     * SPACE COMPLEXITY: O(k) where k = charset size (at most 26 or 128)
     */
    public static int lengthOfLongestSubstring(String str) {

        Set<Character> set = new HashSet<>();

        int left = 0;
        int right = 0;
        int max = 0;

        while (right < str.length()) {

            if (!set.contains(str.charAt(right))) {
                set.add(str.charAt(right));
                max = Math.max(max, set.size());
                right = right + 1;
            } else {
                set.remove(str.charAt(left));
                left = left + 1;
            }
        }

        return max;
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Reverse String
     * PATTERN: Two Pointers (Left/Right Swap)
     * LEETCODE: #344 - Reverse String
     * DIFFICULTY: Easy
     * TAGS: String, Two Pointers
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * Write a function that reverses a string. The input string is given
     * as an array of characters s. You must do this by modifying the
     * input array in-place with O(1) extra memory.
     *
     * IDEA:
     * Swap characters from both ends.
     *
     * WHY IT WORKS:
     * In-place reversal using two pointers.
     *
     * EXAMPLE:
     * Input: "hello"
     * Output: "olleh"
     *
     * TIME COMPLEXITY: O(n)
     * SPACE COMPLEXITY: O(n)
     */
    public static String reverseString(String str) {

        char[] arr = str.toCharArray();

        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left = left + 1;
            right = right - 1;
        }

        return new String(arr);
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Maximum Sum Subarray of Size K
     * PATTERN: Fixed-Size Sliding Window
     * TAGS: Array, Sliding Window
     * NOTE: Classic sliding window intro problem. Foundation for harder
     *       window problems.
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * Given an array of integers and a number k, find the maximum sum
     * of a subarray of size k. A subarray is a contiguous part of an
     * array.
     *
     * IDEA:
     * Maintain sum of window and slide efficiently.
     *
     * WHY IT WORKS:
     * Avoids recomputation for each subarray.
     *
     * EXAMPLE:
     * Input: [2,1,5,1,3,2], windowSize=3
     * Output: 9
     *
     * TIME COMPLEXITY: O(n)
     * SPACE COMPLEXITY: O(1)
     */
    public static int maxSumSubarray(int[] arr, int windowSize) {

        int windowSum = 0;
        int maxSum = 0;

        for (int i = 0; i < windowSize; i++) {
            windowSum = windowSum + arr[i];
        }

        maxSum = windowSum;

        for (int i = windowSize; i < arr.length; i++) {
            windowSum = windowSum + arr[i] - arr[i - windowSize];
            maxSum = Math.max(maxSum, windowSum);
        }

        return maxSum;
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Minimum Size Subarray Sum
     * PATTERN: Sliding Window (Variable Size)
     * LEETCODE: #209 - Minimum Size Subarray Sum
     * DIFFICULTY: Medium
     * TAGS: Array, Sliding Window, Binary Search, Prefix Sum
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * Given an array of positive integers nums and a positive integer
     * target, return the minimal length of a subarray whose sum is
     * greater than or equal to target. If there is no such subarray,
     * return 0 instead.
     *
     * IDEA:
     * Expand and shrink window to find minimum valid length.
     *
     * WHY IT WORKS:
     * Maintains running sum efficiently.
     *
     * EXAMPLE:
     * Input: target=7, arr=[2,3,1,2,4,3]
     * Output: 2 (subarray [4,3])
     *
     * TIME COMPLEXITY: O(n)
     * SPACE COMPLEXITY: O(1)
     */
    public static int minSubArrayLen(int target, int[] arr) {

        int left = 0;
        int sum = 0;
        int minLen = Integer.MAX_VALUE;

        for (int right = 0; right < arr.length; right++) {
            sum = sum + arr[right];

            while (sum >= target) {
                minLen = Math.min(minLen, right - left + 1);
                sum = sum - arr[left];
                left = left + 1;
            }
        }

        return minLen == Integer.MAX_VALUE ? 0 : minLen;
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Valid Parentheses
     * PATTERN: Stack (Bracket Matching)
     * LEETCODE: #20 - Valid Parentheses
     * DIFFICULTY: Easy
     * TAGS: String, Stack
     * NOTE: Classic stack problem. Asked at Amazon, Google, Bloomberg.
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * Given a string s containing just the characters '(', ')', '{', '}',
     * '[' and ']', determine if the input string is valid.
     * An input string is valid if:
     * 1. Open brackets must be closed by the same type of brackets.
     * 2. Open brackets must be closed in the correct order.
     * 3. Every close bracket has a corresponding open bracket of the same type.
     *
     * HOW TO RECOGNIZE THIS PATTERN:
     * - "matching pairs" / "valid nesting" / "balanced" → Stack
     * - LIFO nature: most recent opening must close first
     * - Any problem where you need to "undo" or "match" in reverse order
     *
     * STEPS TO REMEMBER:
     * 1. Create empty Stack
     * 2. For each character:
     *    - If opening bracket → push to stack
     *    - If closing bracket → check stack is not empty, pop and verify match
     * 3. At end: stack must be empty (all brackets matched)
     *
     * WHY IT WORKS:
     * Stack preserves correct nesting order (LIFO). The most recently
     * opened bracket must be the first to close. If at any point the
     * top of stack doesn't match the closing bracket, it's invalid.
     *
     * INTERVIEW TIP:
     * Edge cases: empty string (valid), single bracket (invalid),
     * only closing brackets (invalid — stack empty when trying to pop).
     * Mention you could use a HashMap for bracket pairs to make it cleaner.
     *
     * EXAMPLE:
     * Input: "([{}])"
     * Stack: [(] → [([)] → [([ {] → pop { matches } → pop [ matches ] → pop ( matches )
     * Stack empty → true
     *
     * TIME COMPLEXITY: O(n) — single pass through string
     * SPACE COMPLEXITY: O(n) — stack holds at most n/2 opening brackets
     */
    public static boolean isValidParentheses(String str) {

        Stack<Character> stack = new Stack<>();

        for (char c : str.toCharArray()) {

            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            } else {

                if (stack.isEmpty()) return false;

                char top = stack.pop();

                if ((c == ')' && top != '(') ||
                        (c == '}' && top != '{') ||
                        (c == ']' && top != '[')) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Min Stack
     * PATTERN: Stack Design (Auxiliary Stack)
     * LEETCODE: #155 - Min Stack
     * DIFFICULTY: Medium
     * TAGS: Stack, Design
     * NOTE: Asked at Amazon, Bloomberg, Microsoft. Key insight is
     *       maintaining a parallel stack that tracks minimums.
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * Design a stack that supports push, pop, top, and retrieving the
     * minimum element in constant time.
     * - push(val): pushes the element val onto the stack.
     * - pop(): removes the element on the top of the stack.
     * - top(): gets the top element of the stack.
     * - getMin(): retrieves the minimum element in the stack.
     * You must implement a solution with O(1) time complexity for each function.
     *
     * IDEA:
     * Maintain normal stack and min stack in parallel.
     *
     * WHY IT WORKS:
     * Min stack tracks smallest value at each state.
     *
     * EXAMPLE:
     * Input: push(3), push(1), push(2)
     * Output: getMin() -> 1
     *
     * TIME COMPLEXITY: O(1) per operation
     * SPACE COMPLEXITY: O(n)
     */
    class MinStack {

        Stack<Integer> stack = new Stack<>();
        Stack<Integer> minStack = new Stack<>();

        public void push(int val) {
            stack.push(val);

            if (minStack.isEmpty() || val <= minStack.peek()) {
                minStack.push(val);
            }
        }

        public void pop() {
            int val = stack.pop();

            if (val == minStack.peek()) {
                minStack.pop();
            }
        }

        public int top() {
            return stack.peek();
        }

        public int getMin() {
            return minStack.peek();
        }
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: LRU Cache (Least Recently Used)
     * PATTERN: Hash Map + Doubly Linked List
     * LEETCODE: #146 - LRU Cache
     * DIFFICULTY: Medium
     * TAGS: Hash Table, Linked List, Design, Doubly-Linked List
     * NOTE: Very frequently asked at Amazon, Meta, Microsoft, Google.
     *       One of the most important design problems.
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * Design a data structure that follows the constraints of a Least
     * Recently Used (LRU) cache.
     * Implement the LRUCache class:
     * - LRUCache(int capacity): Initialize the cache with positive size capacity.
     * - int get(int key): Return the value of the key if it exists, otherwise -1.
     * - void put(int key, int value): Update the value of the key if it exists.
     *   Otherwise, add the key-value pair to the cache. If the number of keys
     *   exceeds the capacity, evict the least recently used key.
     * The functions get and put must each run in O(1) average time complexity.
     *
     * HOW TO RECOGNIZE THIS PATTERN:
     * - "cache" + "evict least recently used" → LRU
     * - "O(1) get and put" → need HashMap + something for ordering
     * - "track recency" → Doubly Linked List (O(1) remove + insert)
     * - Any problem needing both fast lookup AND ordering
     *
     * STEPS TO REMEMBER:
     * 1. HashMap<key, Node> for O(1) lookup
     * 2. Doubly Linked List for O(1) recency tracking
     *    - Head = most recently used
     *    - Tail = least recently used
     * 3. GET: if key exists → move node to head, return value
     * 4. PUT: if key exists → update value, move to head
     *         if new key → create node, add to head, put in map
     *         if over capacity → remove tail node, remove from map
     * 5. Helper methods: remove(node), addToHead(node)
     *
     * WHY IT WORKS:
     * HashMap provides O(1) access to any node by key. Doubly linked list
     * allows O(1) removal (we have prev/next pointers) and O(1) insertion
     * at head. Together they give O(1) for all operations.
     *
     * INTERVIEW TIP:
     * Draw the data structure! Show dummy head/tail nodes (simplifies
     * edge cases). Explain why singly-linked list won't work (can't
     * remove in O(1) without prev pointer). Mention Java's LinkedHashMap
     * as a built-in alternative, but implement from scratch.
     *
     * EXAMPLE:
     * capacity=2
     * put(1,1): cache={1:1}, list=[1]
     * put(2,2): cache={1:1, 2:2}, list=[2,1]
     * get(1):   move 1 to head, list=[1,2], return 1
     * put(3,3): over capacity! evict tail (2), list=[3,1], cache={1:1, 3:3}
     * get(2):   not found → return -1
     *
     * TIME COMPLEXITY: O(1) per get and put operation
     * SPACE COMPLEXITY: O(capacity)
     */
    class LRUCache {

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

        private int capacity;
        private Map<Integer, Node> map;
        private Node head;
        private Node tail;

        public LRUCache(int capacity) {
            this.capacity = capacity;
            this.map = new HashMap<>();
            this.head = new Node(0, 0);
            this.tail = new Node(0, 0);
            head.next = tail;
            tail.prev = head;
        }

        public int get(int key) {
            if (!map.containsKey(key)) {
                return -1;
            }

            Node node = map.get(key);
            remove(node);
            addToHead(node);

            return node.value;
        }

        public void put(int key, int value) {
            if (map.containsKey(key)) {
                Node node = map.get(key);
                node.value = value;
                remove(node);
                addToHead(node);
            } else {
                if (map.size() == capacity) {
                    Node lru = tail.prev;
                    remove(lru);
                    map.remove(lru.key);
                }

                Node newNode = new Node(key, value);
                map.put(key, newNode);
                addToHead(newNode);
            }
        }

        private void remove(Node node) {
            node.prev.next = node.next;
            node.next.prev = node.prev;
        }

        private void addToHead(Node node) {
            node.next = head.next;
            node.prev = head;
            head.next.prev = node;
            head.next = node;
        }
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Linked List Cycle Detection (Floyd's Cycle Detection)
     * PATTERN: Fast & Slow Pointers (Tortoise and Hare)
     * LEETCODE: #141 - Linked List Cycle
     * DIFFICULTY: Easy
     * TAGS: Linked List, Two Pointers, Hash Table
     * NOTE: Floyd's algorithm is a fundamental technique. Also used in
     *       finding duplicate numbers (LeetCode #287).
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * Given head, the head of a linked list, determine if the linked
     * list has a cycle in it. There is a cycle if some node in the list
     * can be reached again by continuously following the next pointer.
     * Return true if there is a cycle, otherwise return false.
     *
     * IDEA:
     * Use slow and fast pointers.
     *
     * WHY IT WORKS:
     * Fast pointer eventually meets slow if cycle exists.
     *
     * EXAMPLE:
     * Input: 1 -> 2 -> 3 -> 2 (cycle)
     * Output: true
     *
     * TIME COMPLEXITY: O(n)
     * SPACE COMPLEXITY: O(1)
     */
    public static boolean hasCycle(ListNode head) {

        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {

            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) return true;
        }

        return false;
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Middle of the Linked List
     * PATTERN: Fast & Slow Pointers
     * LEETCODE: #876 - Middle of the Linked List
     * DIFFICULTY: Easy
     * TAGS: Linked List, Two Pointers
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * Given the head of a singly linked list, return the middle node
     * of the linked list. If there are two middle nodes, return the
     * second middle node.
     *
     * IDEA:
     * Slow moves 1 step, fast moves 2 steps.
     *
     * WHY IT WORKS:
     * Fast reaches end when slow is at middle.
     *
     * EXAMPLE:
     * Input: 1->2->3->4->5
     * Output: 3
     *
     * TIME COMPLEXITY: O(n)
     * SPACE COMPLEXITY: O(1)
     */
    public static ListNode middleNode(ListNode head) {

        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Reverse Linked List
     * PATTERN: Iterative Pointer Reversal
     * LEETCODE: #206 - Reverse Linked List
     * DIFFICULTY: Easy
     * TAGS: Linked List, Recursion
     * NOTE: Fundamental linked list operation. Building block for many
     *       harder problems (Reverse Nodes in k-Group, Palindrome LL).
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * Given the head of a singly linked list, reverse the list, and
     * return the reversed list.
     *
     * IDEA:
     * Use three pointers (prev, current, next) to reverse links iteratively.
     *
     * WHY IT WORKS:
     * Each node's next pointer is redirected to the previous node,
     * effectively reversing the direction of the entire list.
     *
     * EXAMPLE:
     * Input: 1->2->3->4->5
     * Output: 5->4->3->2->1
     *
     * TIME COMPLEXITY: O(n)
     * SPACE COMPLEXITY: O(1)
     */
    public static ListNode reverseLinkedList(ListNode head) {

        ListNode prev = null;
        ListNode current = head;

        while (current != null) {
            ListNode next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }

        return prev;
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Binary Search
     * PATTERN: Divide and Conquer (Iterative Binary Search)
     * LEETCODE: #704 - Binary Search
     * DIFFICULTY: Easy
     * TAGS: Array, Binary Search
     * NOTE: Foundation for all binary search variants (search rotated
     *       array, find first/last position, search in 2D matrix).
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * Given an array of integers nums which is sorted in ascending order,
     * and an integer target, write a function to search target in nums.
     * If target exists, then return its index. Otherwise, return -1.
     * You must write an algorithm with O(log n) runtime complexity.
     *
     * IDEA:
     * Repeatedly split array in half.
     *
     * WHY IT WORKS:
     * Sorted array eliminates half search space each step.
     *
     * EXAMPLE:
     * Input: [1,2,3,4,5], target=3
     * Output: 2
     *
     * TIME COMPLEXITY: O(log n)
     * SPACE COMPLEXITY: O(1)
     */
    public static int binarySearch(int[] arr, int target) {

        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (arr[mid] == target) return mid;

            if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Lowest Common Ancestor of a Binary Tree (LCA)
     * PATTERN: Recursive Tree Traversal (DFS)
     * LEETCODE: #236 - Lowest Common Ancestor of a Binary Tree
     * DIFFICULTY: Medium
     * TAGS: Tree, DFS, Binary Tree
     * NOTE: Asked at Amazon, Meta, Microsoft. Key tree recursion pattern.
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * Given a binary tree, find the lowest common ancestor (LCA) of two
     * given nodes in the tree. The LCA is defined as the lowest node in
     * the tree that has both p and q as descendants (where we allow a
     * node to be a descendant of itself).
     *
     * IDEA:
     * Recursively search left and right subtrees.
     *
     * WHY IT WORKS:
     * First node where paths diverge is LCA.
     *
     * EXAMPLE:
     * Input: tree, target1=5, target2=1
     * Output: LCA node
     *
     * TIME COMPLEXITY: O(n)
     * SPACE COMPLEXITY: O(h) where h = height of tree
     */
    public static TreeNode lca(TreeNode root, TreeNode target1, TreeNode target2) {

        if (root == null || root == target1 || root == target2) return root;

        TreeNode left = lca(root.left, target1, target2);
        TreeNode right = lca(root.right, target1, target2);

        if (left != null && right != null) return root;

        return left != null ? left : right;
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Breadth-First Search (BFS)
     * PATTERN: Graph BFS (Level-Order Traversal)
     * TAGS: Graph, BFS, Queue
     * NOTE: Foundation for shortest path in unweighted graphs, level-order
     *       tree traversal, and many grid problems.
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * Given a graph represented as an adjacency list and a starting node,
     * traverse all reachable nodes in breadth-first order (visiting all
     * neighbors at the current depth before moving to nodes at the next
     * depth level).
     *
     * IDEA:
     * Use queue for level-order traversal.
     *
     * WHY IT WORKS:
     * FIFO queue ensures correct BFS order.
     *
     * EXAMPLE:
     * Input: graph + start node
     * Output: traversal order
     *
     * TIME COMPLEXITY: O(V + E)
     * SPACE COMPLEXITY: O(V)
     */
    public static void bfs(Map<Integer, List<Integer>> graph, int start) {

        Queue<Integer> queue = new LinkedList<>();
        Set<Integer> visited = new HashSet<>();

        queue.add(start);
        visited.add(start);

        while (!queue.isEmpty()) {

            int node = queue.poll();
            System.out.println(node);

            for (int neighbor : graph.get(node)) {

                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Depth-First Search (DFS)
     * PATTERN: Graph DFS (Recursive)
     * TAGS: Graph, DFS, Recursion
     * NOTE: Foundation for cycle detection, topological sort, connected
     *       components, and path-finding problems.
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * Given a graph represented as an adjacency list, a starting node,
     * and a visited set, traverse all reachable nodes in depth-first
     * order (exploring as far as possible along each branch before
     * backtracking).
     *
     * IDEA:
     * Recursively visit each unvisited neighbor of the current node.
     *
     * WHY IT WORKS:
     * Recursion naturally explores as deep as possible before backtracking,
     * and the visited set prevents revisiting nodes.
     *
     * EXAMPLE:
     * Input: graph={0:[1,2], 1:[0,3], 2:[0], 3:[1]}, start=0
     * Output: visits 0, 1, 3, 2
     *
     * TIME COMPLEXITY: O(V + E)
     * SPACE COMPLEXITY: O(V)
     */
    public static void dfs(Map<Integer, List<Integer>> graph, int node, Set<Integer> visited) {

        visited.add(node);
        System.out.println(node);

        for (int neighbor : graph.getOrDefault(node, new ArrayList<>())) {

            if (!visited.contains(neighbor)) {
                dfs(graph, neighbor, visited);
            }
        }
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Maximum Subarray (Kadane's Algorithm)
     * PATTERN: Dynamic Programming (Greedy/DP hybrid)
     * LEETCODE: #53 - Maximum Subarray
     * DIFFICULTY: Medium
     * TAGS: Array, Divide and Conquer, Dynamic Programming
     * NOTE: Kadane's Algorithm is the classic name. Asked at Amazon,
     *       Microsoft, Apple, LinkedIn.
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * Given an integer array nums, find the subarray with the largest
     * sum, and return its sum. A subarray is a contiguous non-empty
     * sequence of elements within an array.
     *
     * IDEA:
     * Track the maximum sum ending at each position and update the global maximum.
     *
     * WHY IT WORKS:
     * At each element, the best subarray either extends the previous best or starts fresh.
     *
     * EXAMPLE:
     * Input: [-2,1,-3,4,-1,2,1,-5,4]
     * Output: 6 (subarray [4,-1,2,1])
     *
     * TIME COMPLEXITY: O(n)
     * SPACE COMPLEXITY: O(1)
     */
    public static int maxSubArray(int[] nums) {

        int currentMax = nums[0];
        int globalMax = nums[0];

        for (int i = 1; i < nums.length; i++) {
            if (currentMax + nums[i] > nums[i]) {
                currentMax = currentMax + nums[i];
            } else {
                currentMax = nums[i];
            }

            if (currentMax > globalMax) {
                globalMax = currentMax;
            }
        }

        return globalMax;
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Merge Sort
     * PATTERN: Divide and Conquer
     * LEETCODE: #912 - Sort an Array
     * DIFFICULTY: Medium
     * TAGS: Array, Divide and Conquer, Sorting, Merge Sort
     * NOTE: Stable sort with guaranteed O(n log n). Foundation for
     *       external sorting and merge-based problems.
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * Given an array of integers nums, sort the array in ascending order
     * and return it. You must solve the problem without using any
     * built-in functions in O(n log n) time complexity.
     *
     * IDEA:
     * Recursively split array in half, sort each half, then merge sorted halves.
     *
     * WHY IT WORKS:
     * Dividing reduces problem size logarithmically; merging two sorted arrays is linear.
     *
     * EXAMPLE:
     * Input: [5, 2, 8, 1, 9]
     * Output: [1, 2, 5, 8, 9]
     *
     * TIME COMPLEXITY: O(n log n)
     * SPACE COMPLEXITY: O(n)
     */
    public static int[] mergeSort(int[] arr) {

        if (arr.length <= 1) return arr;

        int mid = arr.length / 2;

        int[] left = Arrays.copyOfRange(arr, 0, mid);
        int[] right = Arrays.copyOfRange(arr, mid, arr.length);

        int[] sortedLeft = mergeSort(left);
        int[] sortedRight = mergeSort(right);

        return merge(sortedLeft, sortedRight);
    }

    /**
     * Helper method to merge two sorted arrays into one sorted array.
     */
    public static int[] merge(int[] left, int[] right) {

        int[] result = new int[left.length + right.length];

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < left.length && j < right.length) {
            if (left[i] <= right[j]) {
                result[k] = left[i];
                k = k + 1;
                i = i + 1;
            } else {
                result[k] = right[j];
                k = k + 1;
                j = j + 1;
            }
        }

        while (i < left.length) {
            result[k] = left[i];
            k = k + 1;
            i = i + 1;
        }

        while (j < right.length) {
            result[k] = right[j];
            k = k + 1;
            j = j + 1;
        }

        return result;
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Top K Frequent Elements
     * PATTERN: Hash Map + Min Heap (Priority Queue)
     * LEETCODE: #347 - Top K Frequent Elements
     * DIFFICULTY: Medium
     * TAGS: Array, Hash Table, Heap (Priority Queue), Sorting, Counting
     * NOTE: Asked at Amazon, Meta, Google. Alternative: Bucket Sort O(n).
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * Given an integer array nums and an integer k, return the k most
     * frequent elements. You may return the answer in any order.
     * It is guaranteed that the answer is unique.
     *
     * IDEA:
     * Count element frequencies with a HashMap, then use a min-heap of size k
     * to efficiently track the k most frequent elements.
     *
     * WHY IT WORKS:
     * The min-heap evicts the least frequent element whenever its size exceeds k,
     * so only the top k frequent elements remain after processing all entries.
     *
     * EXAMPLE:
     * Input: nums = [1,1,1,2,2,3], k = 2
     * Output: [1, 2]
     *
     * TIME COMPLEXITY: O(n log k)
     * SPACE COMPLEXITY: O(n)
     */
    public static int[] topKFrequent(int[] nums, int k) {

        Map<Integer, Integer> frequencyMap = new HashMap<>();

        for (int num : nums) {
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
        }

        PriorityQueue<Map.Entry<Integer, Integer>> minHeap = new PriorityQueue<>(
            (a, b) -> a.getValue() - b.getValue()
        );

        for (Map.Entry<Integer, Integer> entry : frequencyMap.entrySet()) {
            minHeap.offer(entry);

            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }

        int[] result = new int[k];
        int i = 0;

        while (!minHeap.isEmpty()) {
            result[i] = minHeap.poll().getKey();
            i = i + 1;
        }

        return result;
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Container With Most Water
     * PATTERN: Two Pointers (Greedy Converging)
     * LEETCODE: #11 - Container With Most Water
     * DIFFICULTY: Medium
     * TAGS: Array, Two Pointers, Greedy
     * NOTE: Classic two-pointer problem. Asked at Amazon, Goldman Sachs,
     *       Meta, Google.
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * You are given an integer array height of length n. There are n
     * vertical lines drawn such that the two endpoints of the ith line
     * are (i, 0) and (i, height[i]). Find two lines that together with
     * the x-axis form a container, such that the container contains the
     * most water. Return the maximum amount of water a container can store.
     *
     * IDEA:
     * Use two pointers from both ends, move the shorter line inward.
     *
     * WHY IT WORKS:
     * Moving the shorter line inward is the only way to potentially find
     * a larger area, since width decreases and only a taller line can compensate.
     *
     * EXAMPLE:
     * Input: [1,8,6,2,5,4,8,3,7]
     * Output: 49
     *
     * TIME COMPLEXITY: O(n)
     * SPACE COMPLEXITY: O(1)
     */
    public static int maxArea(int[] height) {

        int left = 0;
        int right = height.length - 1;
        int maxWater = 0;

        while (left < right) {

            int width = right - left;
            int currentHeight = Math.min(height[left], height[right]);
            int area = width * currentHeight;

            maxWater = Math.max(maxWater, area);

            if (height[left] < height[right]) {
                left = left + 1;
            } else {
                right = right - 1;
            }
        }

        return maxWater;
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Number of Islands
     * PATTERN: DFS Grid Traversal (Flood Fill / Island Sinking)
     * LEETCODE: #200 - Number of Islands
     * DIFFICULTY: Medium
     * TAGS: Array, DFS, BFS, Union Find, Matrix
     * NOTE: Very frequently asked at Amazon, Meta, Google, Microsoft.
     *       Foundation for all grid DFS/BFS problems.
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * Given an m x n 2D binary grid which represents a map of '1's (land)
     * and '0's (water), return the number of islands. An island is
     * surrounded by water and is formed by connecting adjacent lands
     * horizontally or vertically. You may assume all four edges of the
     * grid are surrounded by water.
     *
     * HOW TO RECOGNIZE THIS PATTERN:
     * - "grid" + "connected components" / "count groups" → DFS/BFS on grid
     * - "adjacent horizontally or vertically" → 4-directional traversal
     * - "island" / "region" / "area" → flood fill / sinking pattern
     * - Similar problems: Max Area of Island, Surrounded Regions, Pacific Atlantic
     *
     * STEPS TO REMEMBER:
     * 1. Loop through every cell in the grid
     * 2. When you find a '1' (unvisited land):
     *    a. Increment island count
     *    b. DFS/BFS to mark ALL connected '1's as '0' (sink the island)
     * 3. DFS helper: check bounds, check if '0', mark as '0', recurse 4 directions
     * 4. Return count
     *
     * WHY IT WORKS:
     * By "sinking" (marking as '0') all cells of an island when we first
     * discover it, we ensure each island is counted exactly once. DFS
     * explores all connected land cells from any starting point.
     *
     * INTERVIEW TIP:
     * Mention BFS alternative (use queue instead of recursion — avoids
     * stack overflow on large grids). Discuss Union-Find as O(1) space
     * alternative. Ask: "Can I modify the input grid?" If not, use a
     * visited[][] boolean array instead.
     *
     * EXAMPLE:
     * Grid:  1 1 0 0 0       After DFS from (0,0):  0 0 0 0 0
     *         1 1 0 0 0       island 1 sunk           0 0 0 0 0
     *         0 0 1 0 0                               0 0 1 0 0
     *         0 0 0 1 1                               0 0 0 1 1
     * Continue scanning → find '1' at (2,2) → island 2
     * Continue scanning → find '1' at (3,3) → island 3
     * Output: 3
     *
     * TIME COMPLEXITY: O(m * n) — visit each cell at most once
     * SPACE COMPLEXITY: O(m * n) worst case recursion stack (all land)
     */
    public static int numIslands(char[][] grid) {

        if (grid == null || grid.length == 0) return 0;

        int count = 0;

        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[0].length; col++) {
                if (grid[row][col] == '1') {
                    count = count + 1;
                    dfsIsland(grid, row, col);
                }
            }
        }

        return count;
    }

    /**
     * Helper method to sink all connected land cells starting from (row, col).
     */
    public static void dfsIsland(char[][] grid, int row, int col) {

        if (row < 0 || row >= grid.length || col < 0 || col >= grid[0].length) return;

        if (grid[row][col] == '0') return;

        grid[row][col] = '0';

        dfsIsland(grid, row - 1, col);
        dfsIsland(grid, row + 1, col);
        dfsIsland(grid, row, col - 1);
        dfsIsland(grid, row, col + 1);
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Coin Change
     * PATTERN: Bottom-Up Dynamic Programming (Unbounded Knapsack variant)
     * LEETCODE: #322 - Coin Change
     * DIFFICULTY: Medium
     * TAGS: Array, Dynamic Programming, BFS
     * NOTE: Classic DP problem. Asked at Amazon, Google, Apple, Microsoft.
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * You are given an integer array coins representing coins of different
     * denominations and an integer amount representing a total amount of
     * money. Return the fewest number of coins that you need to make up
     * that amount. If that amount of money cannot be made up by any
     * combination of the coins, return -1. You may assume that you have
     * an infinite number of each kind of coin.
     *
     * HOW TO RECOGNIZE THIS PATTERN:
     * - "minimum number of X to reach target" → DP
     * - "unlimited supply" / "can reuse" → Unbounded Knapsack
     * - "fewest coins" → bottom-up DP where dp[i] = min coins for amount i
     * - Similar: Word Break, Perfect Squares, Minimum Cost Climbing Stairs
     *
     * STEPS TO REMEMBER:
     * 1. Create dp[] array of size amount+1, fill with amount+1 (impossible)
     * 2. dp[0] = 0 (base case: 0 coins needed for amount 0)
     * 3. For each amount i from 1 to target:
     *    For each coin:
     *      If coin <= i AND dp[i - coin] + 1 < dp[i]:
     *        dp[i] = dp[i - coin] + 1
     * 4. If dp[amount] > amount → return -1 (impossible)
     *    Otherwise return dp[amount]
     *
     * WHY IT WORKS:
     * For each amount i, we try every coin denomination. If we use that coin,
     * we need 1 + the minimum coins for (i - coin). By building from 0 upward,
     * all subproblems are solved before they're needed.
     *
     * INTERVIEW TIP:
     * Explain the recurrence: dp[i] = min(dp[i - coin] + 1) for all valid coins.
     * Mention greedy DOESN'T work (e.g., coins=[1,3,4], amount=6: greedy gives
     * 4+1+1=3 coins, optimal is 3+3=2 coins). That's why DP is needed.
     *
     * EXAMPLE:
     * coins = [1, 5, 10], amount = 12
     * dp[0]=0, dp[1]=1, dp[2]=2, ..., dp[5]=1, ..., dp[10]=1, dp[11]=2, dp[12]=3
     * dp[12]: try coin 10 → dp[2]+1=3, try coin 5 → dp[7]+1=4, try coin 1 → dp[11]+1=3
     * Output: 3 (10 + 1 + 1)
     *
     * TIME COMPLEXITY: O(amount * n) where n = number of coin types
     * SPACE COMPLEXITY: O(amount)
     */
    public static int coinChange(int[] coins, int amount) {

        int[] dp = new int[amount + 1];

        Arrays.fill(dp, amount + 1);
        dp[0] = 0;

        for (int i = 1; i <= amount; i++) {
            for (int coin : coins) {
                if (coin <= i) {
                    if (dp[i - coin] + 1 < dp[i]) {
                        dp[i] = dp[i - coin] + 1;
                    }
                }
            }
        }

        if (dp[amount] > amount) {
            return -1;
        }

        return dp[amount];
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Climbing Stairs (Fibonacci DP)
     * PATTERN: Bottom-Up Dynamic Programming
     * LEETCODE: #70 - Climbing Stairs
     * DIFFICULTY: Easy
     * TAGS: Math, Dynamic Programming, Memoization
     * NOTE: Classic intro DP problem. Same recurrence as Fibonacci.
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * You are climbing a staircase. It takes n steps to reach the top.
     * Each time you can either climb 1 or 2 steps. In how many distinct
     * ways can you climb to the top?
     *
     * IDEA:
     * Use bottom-up DP to count the number of distinct ways to reach step n,
     * where each step you can climb 1 or 2 stairs.
     *
     * WHY IT WORKS:
     * The number of ways to reach step i equals the sum of ways to reach step i-1
     * and step i-2, since you can arrive from either. This is the Fibonacci recurrence.
     *
     * EXAMPLE:
     * Input: n = 5
     * Output: 8
     *
     * TIME COMPLEXITY: O(n)
     * SPACE COMPLEXITY: O(1)
     */
    public static int climbStairs(int n) {

        if (n <= 2) return n;

        int prev2 = 1;
        int prev1 = 2;

        for (int i = 3; i <= n; i++) {
            int current = prev1 + prev2;
            prev2 = prev1;
            prev1 = current;
        }

        return prev1;
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Product of Array Except Self
     * PATTERN: Prefix/Suffix Products (Left-Right Pass)
     * LEETCODE: #238 - Product of Array Except Self
     * DIFFICULTY: Medium
     * TAGS: Array, Prefix Sum
     * NOTE: Asked at Amazon, Meta, Apple. Must solve without division.
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * Given an integer array nums, return an array answer such that
     * answer[i] is equal to the product of all the elements of nums
     * except nums[i]. The product of any prefix or suffix of nums is
     * guaranteed to fit in a 32-bit integer. You must write an algorithm
     * that runs in O(n) time and without using the division operation.
     *
     * IDEA:
     * Build left products and right products in two passes, then multiply them.
     *
     * WHY IT WORKS:
     * The product of all elements except index i equals the product of all elements
     * to the left of i multiplied by the product of all elements to the right of i.
     *
     * EXAMPLE:
     * Input: [1, 2, 3, 4]
     * Output: [24, 12, 8, 6]
     *
     * TIME COMPLEXITY: O(n)
     * SPACE COMPLEXITY: O(n)
     */
    public static int[] productExceptSelf(int[] nums) {

        int length = nums.length;
        int[] result = new int[length];
        int[] leftProducts = new int[length];
        int[] rightProducts = new int[length];

        leftProducts[0] = 1;

        for (int i = 1; i < length; i++) {
            leftProducts[i] = leftProducts[i - 1] * nums[i - 1];
        }

        rightProducts[length - 1] = 1;

        for (int i = length - 2; i >= 0; i--) {
            rightProducts[i] = rightProducts[i + 1] * nums[i + 1];
        }

        for (int i = 0; i < length; i++) {
            result[i] = leftProducts[i] * rightProducts[i];
        }

        return result;
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Rotate Array
     * PATTERN: Three Reversals (In-Place Rotation)
     * LEETCODE: #189 - Rotate Array
     * DIFFICULTY: Medium
     * TAGS: Array, Math, Two Pointers
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * Given an integer array nums, rotate the array to the right by k
     * steps, where k is non-negative. Do it in-place with O(1) extra
     * space.
     *
     * IDEA:
     * Reverse the entire array, then reverse the first k elements, then reverse the rest.
     *
     * WHY IT WORKS:
     * Three reversals rearrange elements so that the last k elements move to the front,
     * achieving a right rotation without extra space.
     *
     * EXAMPLE:
     * Input: nums = [1,2,3,4,5,6,7], k = 3
     * Output: [5,6,7,1,2,3,4]
     *
     * TIME COMPLEXITY: O(n)
     * SPACE COMPLEXITY: O(1)
     */
    public static void rotateArray(int[] nums, int k) {

        int n = nums.length;
        k = k % n;

        reverseSection(nums, 0, n - 1);
        reverseSection(nums, 0, k - 1);
        reverseSection(nums, k, n - 1);
    }

    /**
     * Helper method to reverse a subarray in-place from start to end (inclusive).
     */
    public static void reverseSection(int[] nums, int start, int end) {

        while (start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start = start + 1;
            end = end - 1;
        }
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Binary Tree Level Order Traversal
     * PATTERN: BFS (Breadth-First Search with Queue)
     * LEETCODE: #102 - Binary Tree Level Order Traversal
     * DIFFICULTY: Medium
     * TAGS: Tree, BFS, Binary Tree
     * NOTE: Foundation for zigzag traversal, right side view, and
     *       average of levels problems.
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * Given the root of a binary tree, return the level order traversal
     * of its nodes' values (i.e., from left to right, level by level).
     *
     * IDEA:
     * Use a queue to process nodes level by level, collecting each level's values into a sublist.
     *
     * WHY IT WORKS:
     * BFS with a queue naturally visits nodes in level order. By tracking the number of nodes
     * at each level (queue size at the start of each iteration), we can group nodes by depth.
     *
     * EXAMPLE:
     * Input: [3,9,20,null,null,15,7]
     * Output: [[3],[9,20],[15,7]]
     *
     * TIME COMPLEXITY: O(n)
     * SPACE COMPLEXITY: O(n)
     */
    public static List<List<Integer>> levelOrder(TreeNode root) {

        List<List<Integer>> result = new ArrayList<>();

        if (root == null) return result;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {

            int levelSize = queue.size();
            List<Integer> currentLevel = new ArrayList<>();

            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();
                currentLevel.add(node.val);

                if (node.left != null) {
                    queue.add(node.left);
                }

                if (node.right != null) {
                    queue.add(node.right);
                }
            }

            result.add(currentLevel);
        }

        return result;
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Group Anagrams
     * PATTERN: Hash Map with Sorted Key
     * LEETCODE: #49 - Group Anagrams
     * DIFFICULTY: Medium
     * TAGS: Array, Hash Table, String, Sorting
     * NOTE: Asked at Amazon, Meta, Google, Bloomberg.
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * Given an array of strings strs, group the anagrams together. You
     * can return the answer in any order. An anagram is a word formed by
     * rearranging the letters of a different word, using all the original
     * letters exactly once.
     *
     * IDEA:
     * Sort each string to create a canonical key, then group strings with the same key.
     *
     * WHY IT WORKS:
     * Anagrams have identical characters in different orders, so sorting produces the same
     * key for all anagrams. Using a HashMap with sorted keys groups them efficiently.
     *
     * EXAMPLE:
     * Input: ["eat","tea","tan","ate","nat","bat"]
     * Output: [["eat","tea","ate"],["tan","nat"],["bat"]]
     *
     * TIME COMPLEXITY: O(n * k log k) where k = max string length
     * SPACE COMPLEXITY: O(n * k)
     */
    public static List<List<String>> groupAnagrams(String[] strs) {

        Map<String, List<String>> anagramMap = new HashMap<>();

        for (int i = 0; i < strs.length; i++) {
            char[] chars = strs[i].toCharArray();
            Arrays.sort(chars);
            String sortedKey = new String(chars);

            if (!anagramMap.containsKey(sortedKey)) {
                anagramMap.put(sortedKey, new ArrayList<>());
            }

            anagramMap.get(sortedKey).add(strs[i]);
        }

        return new ArrayList<>(anagramMap.values());
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Word Search
     * PATTERN: Backtracking (DFS on Grid)
     * LEETCODE: #79 - Word Search
     * DIFFICULTY: Medium
     * TAGS: Array, Backtracking, Matrix
     * NOTE: Asked at Amazon, Meta, Microsoft. Classic backtracking problem.
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * Given an m x n grid of characters board and a string word, return
     * true if word exists in the grid. The word can be constructed from
     * letters of sequentially adjacent cells, where adjacent cells are
     * horizontally or vertically neighboring. The same letter cell may
     * not be used more than once.
     *
     * IDEA:
     * Try each cell as a starting point and recursively explore adjacent cells to match the word.
     *
     * WHY IT WORKS:
     * Backtracking explores all possible paths while marking cells as visited to prevent reuse,
     * and unmarks them when backtracking to allow other paths to use those cells.
     *
     * EXAMPLE:
     * Input: board = [["A","B","C","E"],["S","F","C","S"],["A","D","E","E"]], word = "ABCCED"
     * Output: true
     *
     * TIME COMPLEXITY: O(m * n * 4^L) where L = word length
     * SPACE COMPLEXITY: O(L) recursion stack
     */
    public static boolean wordSearch(char[][] board, String word) {

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (searchWord(board, word, i, j, 0)) {
                    return true;
                }
            }
        }

        return false;
    }

    /**
     * Helper method to recursively search for the word starting from cell (i, j) at character index.
     */
    public static boolean searchWord(char[][] board, String word, int i, int j, int index) {

        if (index == word.length()) return true;

        if (i < 0 || i >= board.length || j < 0 || j >= board[0].length) return false;

        if (board[i][j] != word.charAt(index)) return false;

        char temp = board[i][j];
        board[i][j] = '#';

        boolean found = searchWord(board, word, i - 1, j, index + 1)
            || searchWord(board, word, i + 1, j, index + 1)
            || searchWord(board, word, i, j - 1, index + 1)
            || searchWord(board, word, i, j + 1, index + 1);

        board[i][j] = temp;

        return found;
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Trapping Rain Water
     * PATTERN: Two Pointers (Left/Right with Max Tracking)
     * LEETCODE: #42 - Trapping Rain Water
     * DIFFICULTY: Hard
     * TAGS: Array, Two Pointers, Dynamic Programming, Stack
     * NOTE: Classic hard problem. Asked at Amazon, Google, Goldman Sachs,
     *       Meta. One of the most popular interview questions.
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * Given n non-negative integers representing an elevation map where
     * the width of each bar is 1, compute how much water it can trap
     * after raining.
     *
     * IDEA:
     * Use two pointers converging inward while tracking the maximum height
     * seen from the left and right. Water trapped at each position depends
     * on the minimum of leftMax and rightMax minus the current height.
     *
     * WHY IT WORKS:
     * At any position, water is bounded by the shorter of the two tallest
     * walls on either side. By always advancing the pointer on the shorter
     * side, we guarantee that the water calculation for that side is correct
     * because the other side has an equal or taller wall.
     *
     * EXAMPLE:
     * Input: [0,1,0,2,1,0,1,3,2,1,2,1]
     * Output: 6
     *
     * TIME COMPLEXITY: O(n)
     * SPACE COMPLEXITY: O(1)
     */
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

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Merge K Sorted Lists
     * PATTERN: Divide and Conquer (Pairwise Merge)
     * LEETCODE: #23 - Merge k Sorted Lists
     * DIFFICULTY: Hard
     * TAGS: Linked List, Divide and Conquer, Heap, Merge Sort
     * NOTE: Asked at Amazon, Meta, Google, Microsoft. Can also be solved
     *       with a min-heap/priority queue approach.
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * You are given an array of k linked-lists lists, each linked-list
     * is sorted in ascending order. Merge all the linked-lists into one
     * sorted linked-list and return it.
     *
     * IDEA:
     * Repeatedly merge pairs of lists in-place, doubling the interval each round,
     * until only one merged list remains at index 0.
     *
     * WHY IT WORKS:
     * Each round halves the number of lists by merging adjacent pairs. After
     * log(k) rounds every list has been folded into lists[0]. The mergeTwoLists
     * helper preserves sorted order, so the final result is fully sorted.
     *
     * EXAMPLE:
     * Input: [[1,4,5],[1,3,4],[2,6]]
     * Output: [1,1,2,3,4,4,5,6]
     *
     * TIME COMPLEXITY: O(N log k) where N is total number of nodes, k is number of lists
     * SPACE COMPLEXITY: O(1) extra (nodes are re-linked in place)
     */
    public static ListNode mergeKLists(ListNode[] lists) {

        if (lists == null || lists.length == 0) {
            return null;
        }

        int interval = 1;

        while (interval < lists.length) {
            for (int i = 0; i + interval < lists.length; i = i + interval * 2) {
                lists[i] = mergeTwoLists(lists[i], lists[i + interval]);
            }
            interval = interval * 2;
        }

        return lists[0];
    }

    /**
     * Helper method to merge two sorted linked lists into one sorted linked list.
     */
    private static ListNode mergeTwoLists(ListNode l1, ListNode l2) {

        ListNode dummy = new ListNode(0);
        ListNode current = dummy;

        while (l1 != null && l2 != null) {
            if (l1.val <= l2.val) {
                current.next = l1;
                l1 = l1.next;
            } else {
                current.next = l2;
                l2 = l2.next;
            }
            current = current.next;
        }

        if (l1 != null) {
            current.next = l1;
        } else {
            current.next = l2;
        }

        return dummy.next;
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Longest Palindromic Substring (Expand Around Center)
     * PATTERN: Expand Around Center
     * LEETCODE: #5 - Longest Palindromic Substring
     * DIFFICULTY: Medium
     * TAGS: String, Dynamic Programming, Two Pointers
     * NOTE: Asked at Amazon, Microsoft, Meta. Alternative: Manacher's
     *       Algorithm for O(n) solution.
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * Given a string s, return the longest palindromic substring in s.
     * A palindrome reads the same forward and backward.
     *
     * IDEA:
     * For each index in the string, treat it as the center of a potential
     * palindrome and expand outward while characters on both sides match.
     * Check both odd-length (single center) and even-length (two-character center)
     * palindromes at every position.
     *
     * WHY IT WORKS:
     * Every palindrome has a center (one character for odd length, two for even).
     * By expanding from every possible center, we examine all palindromic substrings.
     * Tracking the longest found guarantees the optimal answer.
     *
     * EXAMPLE:
     * Input: "babad"
     * Output: "bab" (or "aba")
     *
     * TIME COMPLEXITY: O(n^2)
     * SPACE COMPLEXITY: O(1)
     */
    public static String longestPalindrome(String s) {

        if (s == null || s.isEmpty()) return "";

        int start = 0;
        int end = 0;

        for (int i = 0; i < s.length(); i++) {
            int len1 = expandAroundCenter(s, i, i);
            int len2 = expandAroundCenter(s, i, i + 1);
            int len = Math.max(len1, len2);

            if (len > end - start + 1) {
                start = i - (len - 1) / 2;
                end = i + len / 2;
            }
        }

        return s.substring(start, end + 1);
    }

    /**
     * Helper method to expand around a center and return the length of the palindrome.
     */
    private static int expandAroundCenter(String s, int left, int right) {

        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left = left - 1;
            right = right + 1;
        }

        return right - left - 1;
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Subsets (Power Set)
     * PATTERN: Backtracking (Subset Generation)
     * LEETCODE: #78 - Subsets
     * DIFFICULTY: Medium
     * TAGS: Array, Backtracking, Bit Manipulation
     * NOTE: Classic backtracking template. Foundation for Subsets II,
     *       Combination Sum, and other subset/combination problems.
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * Given an integer array nums of unique elements, return all possible
     * subsets (the power set). The solution set must not contain duplicate
     * subsets. Return the solution in any order.
     *
     * IDEA:
     * Use backtracking to build subsets incrementally. At each position,
     * choose to include the current element or skip it, then recurse on
     * the remaining elements starting from the next index.
     *
     * WHY IT WORKS:
     * By iterating from a start index forward, each element is either included
     * or excluded exactly once per branch, generating all 2^n possible subsets
     * without duplicates. The start index prevents revisiting earlier elements.
     *
     * EXAMPLE:
     * Input: [1, 2, 3]
     * Output: [[], [1], [1,2], [1,2,3], [1,3], [2], [2,3], [3]]
     *
     * TIME COMPLEXITY: O(n * 2^n)
     * SPACE COMPLEXITY: O(n * 2^n)
     */
    public static List<List<Integer>> subsets(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();

        if (nums == null) return result;

        backtrackSubsets(result, new ArrayList<>(), nums, 0);

        return result;
    }

    /**
     * Helper method to build subsets using backtracking.
     */
    private static void backtrackSubsets(List<List<Integer>> result, List<Integer> current, int[] nums, int start) {

        result.add(new ArrayList<>(current));

        for (int i = start; i < nums.length; i++) {
            current.add(nums[i]);
            backtrackSubsets(result, current, nums, i + 1);
            current.remove(current.size() - 1);
        }
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Permutations
     * PATTERN: Backtracking (Permutation Generation)
     * LEETCODE: #46 - Permutations
     * DIFFICULTY: Medium
     * TAGS: Array, Backtracking
     * NOTE: Classic backtracking template. Foundation for Permutations II,
     *       N-Queens, and other exhaustive search problems.
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * Given an array nums of distinct integers, return all the possible
     * permutations. You can return the answer in any order.
     *
     * IDEA:
     * Build each permutation one element at a time. At each position, try every
     * element that has not been used yet, recurse to fill the next position, then
     * undo the choice (backtrack) to explore other possibilities.
     *
     * WHY IT WORKS:
     * The boolean[] used array ensures each element appears exactly once per
     * permutation. Backtracking systematically explores all n! orderings by
     * trying every unused element at every unfilled position.
     *
     * EXAMPLE:
     * Input: [1, 2, 3]
     * Output: [[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]
     *
     * TIME COMPLEXITY: O(n * n!)
     * SPACE COMPLEXITY: O(n * n!)
     */
    public static List<List<Integer>> permute(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();

        if (nums == null) return result;

        backtrackPermute(result, new ArrayList<>(), nums, new boolean[nums.length]);

        return result;
    }

    /**
     * Helper method to build permutations via backtracking.
     */
    private static void backtrackPermute(List<List<Integer>> result, List<Integer> current, int[] nums, boolean[] used) {

        if (current.size() == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            if (used[i]) continue;

            current.add(nums[i]);
            used[i] = true;

            backtrackPermute(result, current, nums, used);

            current.remove(current.size() - 1);
            used[i] = false;
        }
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Longest Common Subsequence (LCS)
     * PATTERN: 2D Dynamic Programming (Bottom-Up)
     * LEETCODE: #1143 - Longest Common Subsequence
     * DIFFICULTY: Medium
     * TAGS: String, Dynamic Programming
     * NOTE: Classic DP problem. Foundation for diff algorithms, DNA
     *       sequence alignment, and edit distance problems.
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * Given two strings text1 and text2, return the length of their
     * longest common subsequence. A subsequence is a sequence that can
     * be derived from another sequence by deleting some or no elements
     * without changing the order of the remaining elements. If there is
     * no common subsequence, return 0.
     *
     * IDEA:
     * Build a 2D table where dp[i][j] represents the length of the longest
     * common subsequence of text1[0..i-1] and text2[0..j-1]. Fill the table
     * bottom-up by comparing characters.
     *
     * WHY IT WORKS:
     * If characters match, the LCS extends by one from the diagonal cell.
     * If they don't match, the LCS is the better of skipping a character
     * from either string. The table captures all subproblem solutions,
     * guaranteeing an optimal answer at dp[m][n].
     *
     * EXAMPLE:
     * Input: text1 = "abcde", text2 = "ace"
     * Output: 3 (LCS is "ace")
     *
     * TIME COMPLEXITY: O(m * n)
     * SPACE COMPLEXITY: O(m * n)
     */
    public static int longestCommonSubsequence(String text1, String text2) {

        if (text1 == null || text2 == null || text1.isEmpty() || text2.isEmpty()) {
            return 0;
        }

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

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Sliding Window Maximum (Monotonic Deque)
     * PATTERN: Monotonic Deque (Decreasing)
     * LEETCODE: #239 - Sliding Window Maximum
     * DIFFICULTY: Hard
     * TAGS: Array, Queue, Sliding Window, Heap, Monotonic Queue
     * NOTE: Asked at Amazon, Google, Meta. Key data structure: monotonic
     *       deque. Also useful for "next greater element" variants.
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * You are given an array of integers nums, there is a sliding window
     * of size k which is moving from the very left of the array to the
     * very right. You can only see the k numbers in the window. Each time
     * the sliding window moves right by one position. Return the max
     * sliding window (the maximum value in each window position).
     *
     * IDEA:
     * Maintain a deque of indices whose corresponding values are in decreasing order.
     * The front of the deque always holds the index of the maximum for the current window.
     * As the window slides, remove indices that fall outside the window from the front,
     * and remove indices of smaller elements from the back before adding the new index.
     *
     * WHY IT WORKS:
     * Elements smaller than the current element can never be the maximum for any future
     * window that includes the current element, so they are safely discarded. The deque
     * front is always the maximum because we maintain decreasing order.
     *
     * EXAMPLE:
     * Input: nums = [1,3,-1,-3,5,3,6,7], k = 3
     * Output: [3,3,5,5,6,7]
     *
     * TIME COMPLEXITY: O(n)
     * SPACE COMPLEXITY: O(k)
     */
    public static int[] maxSlidingWindow(int[] nums, int k) {

        if (nums == null || nums.length == 0) {
            return new int[]{};
        }

        int n = nums.length;
        int[] result = new int[n - k + 1];
        Deque<Integer> deque = new ArrayDeque<>();
        int resultIndex = 0;

        for (int i = 0; i < n; i++) {

            // Remove indices that are outside the current window
            while (!deque.isEmpty() && deque.peekFirst() < i - k + 1) {
                deque.pollFirst();
            }

            // Remove indices of elements smaller than the current element
            while (!deque.isEmpty() && nums[deque.peekLast()] < nums[i]) {
                deque.pollLast();
            }

            deque.offerLast(i);

            // Once we have processed at least k elements, record the window maximum
            if (i >= k - 1) {
                result[resultIndex] = nums[deque.peekFirst()];
                resultIndex = resultIndex + 1;
            }
        }

        return result;
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Serialize Binary Tree
     * PATTERN: Preorder DFS Serialization
     * LEETCODE: #297 - Serialize and Deserialize Binary Tree
     * DIFFICULTY: Hard
     * TAGS: Tree, DFS, BFS, String, Binary Tree, Design
     * NOTE: Asked at Amazon, Meta, Google, Microsoft. Tests tree
     *       traversal understanding and string manipulation.
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * Design an algorithm to serialize a binary tree into a string and
     * deserialize that string back into the original tree structure.
     * Serialization is the process of converting a data structure into a
     * sequence of bits so that it can be stored or transmitted.
     *
     * IDEA:
     * Use preorder traversal to visit each node, recording its value or "null"
     * for absent children, separated by commas.
     *
     * WHY IT WORKS:
     * Preorder traversal with explicit null markers uniquely encodes the tree
     * structure. Each node's position is unambiguous because nulls mark where
     * subtrees end, allowing exact reconstruction.
     *
     * EXAMPLE:
     * Input:     1
     *           / \
     *          2   3
     *             / \
     *            4   5
     * Output: "1,2,null,null,3,4,null,null,5,null,null"
     *
     * TIME COMPLEXITY: O(n)
     * SPACE COMPLEXITY: O(n)
     */
    public static String serialize(TreeNode root) {

        StringBuilder sb = new StringBuilder();
        serializeHelper(root, sb);

        return sb.toString();
    }

    private static void serializeHelper(TreeNode node, StringBuilder sb) {

        if (node == null) {
            if (sb.length() > 0) {
                sb.append(",");
            }
            sb.append("null");
            return;
        }

        if (sb.length() > 0) {
            sb.append(",");
        }
        sb.append(node.val);

        serializeHelper(node.left, sb);
        serializeHelper(node.right, sb);
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Deserialize Binary Tree
     * PATTERN: Preorder DFS Reconstruction (Queue-based)
     * LEETCODE: #297 - Serialize and Deserialize Binary Tree (Part 2)
     * DIFFICULTY: Hard
     * TAGS: Tree, DFS, String, Binary Tree, Design
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * Given a serialized string representation of a binary tree (produced
     * by the serialize method above), reconstruct and return the original
     * binary tree.
     *
     * IDEA:
     * Split the serialized string by commas into a queue, then reconstruct
     * the tree by consuming tokens in preorder sequence.
     *
     * WHY IT WORKS:
     * The queue preserves the exact preorder visitation order. Each recursive
     * call consumes one token: if it is "null", a null child is returned;
     * otherwise a new node is created and its left and right subtrees are
     * built recursively from subsequent tokens.
     *
     * EXAMPLE:
     * Input: "1,2,null,null,3,4,null,null,5,null,null"
     * Output:    1
     *           / \
     *          2   3
     *             / \
     *            4   5
     *
     * TIME COMPLEXITY: O(n)
     * SPACE COMPLEXITY: O(n)
     */
    public static TreeNode deserialize(String data) {

        Queue<String> queue = new LinkedList<>(Arrays.asList(data.split(",")));

        return deserializeHelper(queue);
    }

    private static TreeNode deserializeHelper(Queue<String> queue) {

        String val = queue.poll();

        if (val == null || val.equals("null")) {
            return null;
        }

        TreeNode node = new TreeNode(Integer.parseInt(val));
        node.left = deserializeHelper(queue);
        node.right = deserializeHelper(queue);

        return node;
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Design Add and Search Words Data Structure (Trie + DFS)
     * PATTERN: Trie (Prefix Tree) + Backtracking
     * LEETCODE: #211 - Design Add and Search Words Data Structure
     * DIFFICULTY: Medium
     * TAGS: String, Trie, DFS, Design, Backtracking
     * NOTE: Asked at Amazon, Meta, Google. Autocomplete and search
     *       suggestions are core Amazon features. Also study #208
     *       (Implement Trie) as a prerequisite.
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * Design a data structure that supports adding new words and finding
     * if a string matches any previously added string. The search word
     * can contain dots '.' where each dot can match any letter.
     * - void addWord(word): Adds word to the data structure.
     * - boolean search(word): Returns true if any added word matches.
     *   A '.' means it can match any single character.
     *
     * HOW TO RECOGNIZE THIS PATTERN:
     * - "prefix search" / "autocomplete" / "dictionary" → Trie
     * - "wildcard matching" + "character by character" → Trie + DFS
     * - "add words and search" → Trie design problem
     * - Similar: Implement Trie (#208), Word Search II (#212), Replace Words
     *
     * STEPS TO REMEMBER:
     * 1. TrieNode: children[26] array + isEndOfWord boolean
     * 2. addWord: traverse/create nodes for each char, mark end
     * 3. search: for each char:
     *    - If letter → follow that child (return false if null)
     *    - If '.' → try ALL 26 children recursively (backtracking)
     * 4. At end of word: check isEndOfWord flag
     *
     * WHY IT WORKS:
     * The Trie stores words character by character in a tree structure.
     * Each path from root to an end-of-word node represents a stored word.
     * For wildcards, DFS explores all possible branches at that level,
     * guaranteeing we find a match if one exists.
     *
     * INTERVIEW TIP:
     * Draw the Trie! Show how "bad", "dad", "mad" share the "ad" suffix.
     * Explain space tradeoff: Trie uses more memory than HashSet but
     * enables prefix queries and wildcard matching. Mention that for
     * pure exact-match, HashSet is simpler. Trie shines for prefix/wildcard.
     *
     * EXAMPLE:
     * Trie after adding "bad", "dad", "mad":
     *        root
     *       / | \
     *      b  d  m
     *      |  |  |
     *      a  a  a
     *      |  |  |
     *      d* d* d*    (* = isEndOfWord)
     *
     * search(".ad"): try b→a→d✓, found! return true
     * search("b.."): b→try all→a found→try all→d found, isEnd=true ✓
     *
     * TIME COMPLEXITY:
     *   addWord: O(L) where L = word length
     *   search: O(L) for exact match, O(26^L) worst case with all dots
     * SPACE COMPLEXITY: O(N * L) where N = number of words
     */
    static class TrieNode {
        TrieNode[] children;
        boolean isEndOfWord;

        TrieNode() {
            children = new TrieNode[26];
            isEndOfWord = false;
        }
    }

    static class WordDictionary {

        private TrieNode root;

        public WordDictionary() {
            root = new TrieNode();
        }

        public void addWord(String word) {
            TrieNode current = root;

            for (int i = 0; i < word.length(); i++) {
                int index = word.charAt(i) - 'a';

                if (current.children[index] == null) {
                    current.children[index] = new TrieNode();
                }

                current = current.children[index];
            }

            current.isEndOfWord = true;
        }

        public boolean search(String word) {
            return searchHelper(word, 0, root);
        }

        private boolean searchHelper(String word, int position, TrieNode node) {

            if (node == null) return false;

            if (position == word.length()) return node.isEndOfWord;

            char c = word.charAt(position);

            if (c == '.') {
                // Wildcard: try all 26 possible children
                for (int i = 0; i < 26; i++) {
                    if (searchHelper(word, position + 1, node.children[i])) {
                        return true;
                    }
                }
                return false;
            } else {
                // Exact character: follow the specific child
                int index = c - 'a';
                return searchHelper(word, position + 1, node.children[index]);
            }
        }
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Meeting Rooms II (Minimum Number of Conference Rooms)
     * PATTERN: Sorting + Min Heap (Greedy Interval Scheduling)
     * LEETCODE: #253 - Meeting Rooms II
     * DIFFICULTY: Medium
     * TAGS: Array, Sorting, Heap (Priority Queue), Greedy, Intervals
     * NOTE: Very frequently asked at Amazon, Google, Meta, Bloomberg.
     *       Core to scheduling/resource allocation problems. Amazon's
     *       logistics and warehouse scheduling directly maps to this.
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * Given an array of meeting time intervals where intervals[i] =
     * [start_i, end_i], return the minimum number of conference rooms
     * required to hold all meetings.
     *
     * HOW TO RECOGNIZE THIS PATTERN:
     * - "intervals" + "minimum resources" / "how many rooms" → Interval scheduling
     * - "overlapping" + "concurrent" → need to find max overlap
     * - "schedule" / "allocate" / "assign" → sort + heap or sweep line
     * - Similar: Merge Intervals, Insert Interval, Employee Free Time,
     *   Car Pooling, Minimum Platforms (trains)
     *
     * STEPS TO REMEMBER (Min Heap approach):
     * 1. Sort intervals by START time
     * 2. Create min-heap (stores END times of active meetings)
     * 3. Add first meeting's end time to heap
     * 4. For each remaining meeting:
     *    - If start >= heap.peek() → room freed up, poll from heap
     *    - Always offer current end time to heap
     * 5. Return heap.size() = number of rooms needed
     *
     * WHY IT WORKS:
     * The min-heap always gives us the room that frees up earliest. If
     * the next meeting can't fit into the earliest-freeing room, it
     * can't fit into any room, so a new room is needed. The heap size
     * at any point equals the number of concurrent meetings.
     *
     * INTERVIEW TIP:
     * Clarify: "Can a meeting end and another start at the same time?"
     * (Usually yes — use >= not >). Mention both approaches (heap vs
     * sweep line). Heap is more intuitive; sweep line generalizes better.
     * Amazon loves this because it maps to warehouse/delivery scheduling.
     *
     * EXAMPLE:
     * Input: [[0,30],[5,10],[15,20]]
     * Sort by start: [[0,30],[5,10],[15,20]]
     * heap=[30] → meeting [5,10]: 5 < 30, can't reuse → heap=[10,30]
     *           → meeting [15,20]: 15 >= 10, reuse! poll 10 → heap=[20,30]
     * heap.size() = 2
     * Output: 2
     *
     * TIME COMPLEXITY: O(n log n) — sorting + heap operations
     * SPACE COMPLEXITY: O(n) — heap can hold all meetings
     */
    public static int minMeetingRooms(int[][] intervals) {

        if (intervals == null || intervals.length == 0) return 0;

        // Sort by start time
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);

        // Min-heap tracks end times of meetings currently using rooms
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        // First meeting always needs a room
        minHeap.offer(intervals[0][1]);

        for (int i = 1; i < intervals.length; i++) {

            // If current meeting starts after the earliest ending meeting,
            // reuse that room
            if (intervals[i][0] >= minHeap.peek()) {
                minHeap.poll();
            }

            // Add current meeting's end time (either reusing a room or new room)
            minHeap.offer(intervals[i][1]);
        }

        // Heap size = number of rooms needed
        return minHeap.size();
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Meeting Rooms II (Sweep Line / Chronological Ordering)
     * PATTERN: Sweep Line (Event-Based)
     * LEETCODE: #253 - Meeting Rooms II (Alternative Solution)
     * DIFFICULTY: Medium
     * TAGS: Array, Sorting, Sweep Line, Intervals
     * NOTE: Alternative approach. Useful when you need to understand
     *       the sweep line pattern for more complex interval problems.
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * Same as above — find minimum conference rooms needed.
     *
     * IDEA:
     * Separate all start times and end times into two arrays. Sort both.
     * Walk through events chronologically: each start means +1 room,
     * each end means -1 room. Track the maximum concurrent rooms.
     *
     * WHY IT WORKS:
     * By processing events in time order, we simulate the timeline.
     * When a meeting starts before any ends, we need an additional room.
     * The peak concurrent count is the answer.
     *
     * EXAMPLE:
     * Input: [[0,30],[5,10],[15,20]]
     * Starts: [0, 5, 15], Ends: [10, 20, 30]
     * At time 0: 1 room, at time 5: 2 rooms, at time 10: 1 room...
     * Output: 2
     *
     * TIME COMPLEXITY: O(n log n)
     * SPACE COMPLEXITY: O(n)
     */
    public static int minMeetingRoomsSweepLine(int[][] intervals) {

        if (intervals == null || intervals.length == 0) return 0;

        int n = intervals.length;
        int[] starts = new int[n];
        int[] ends = new int[n];

        for (int i = 0; i < n; i++) {
            starts[i] = intervals[i][0];
            ends[i] = intervals[i][1];
        }

        Arrays.sort(starts);
        Arrays.sort(ends);

        int rooms = 0;
        int maxRooms = 0;
        int startPointer = 0;
        int endPointer = 0;

        while (startPointer < n) {
            if (starts[startPointer] < ends[endPointer]) {
                rooms = rooms + 1;
                startPointer = startPointer + 1;
            } else {
                rooms = rooms - 1;
                endPointer = endPointer + 1;
            }

            maxRooms = Math.max(maxRooms, rooms);
        }

        return maxRooms;
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Search in Rotated Sorted Array
     * PATTERN: Modified Binary Search
     * LEETCODE: #33 - Search in Rotated Sorted Array
     * DIFFICULTY: Medium
     * TAGS: Array, Binary Search
     * NOTE: Asked at Amazon, Meta, Google, Microsoft. Tests whether you
     *       truly understand binary search or just memorized the template.
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * There is an integer array nums sorted in ascending order (with
     * distinct values). Prior to being passed to your function, nums is
     * possibly rotated at an unknown pivot index k. For example,
     * [0,1,2,4,5,6,7] might become [4,5,6,7,0,1,2].
     * Given the array nums after the possible rotation and an integer
     * target, return the index of target if it is in nums, or -1.
     * You must write an algorithm with O(log n) runtime complexity.
     *
     * HOW TO RECOGNIZE THIS PATTERN:
     * - "sorted" + "rotated" → modified binary search
     * - "O(log n)" requirement → must be binary search variant
     * - Key insight: at least ONE half is always sorted after rotation
     * - Similar: Find Minimum in Rotated Sorted Array (#153), Search in
     *   Rotated Sorted Array II (#81, with duplicates)
     *
     * STEPS TO REMEMBER:
     * 1. Standard binary search setup: left=0, right=n-1
     * 2. Find mid. Check if mid == target → return mid
     * 3. Determine WHICH HALF IS SORTED:
     *    - If arr[left] <= arr[mid] → LEFT half is sorted
     *      - If target is in [left, mid) → search left (right = mid-1)
     *      - Else → search right (left = mid+1)
     *    - Else → RIGHT half is sorted
     *      - If target is in (mid, right] → search right (left = mid+1)
     *      - Else → search left (right = mid-1)
     * 4. Return -1 if not found
     *
     * WHY IT WORKS:
     * In a rotated sorted array, when you pick any mid point, one of the
     * two halves MUST be properly sorted (the rotation break can only be
     * in one half). We identify the sorted half, check if target falls
     * within its range, and eliminate the other half. This maintains
     * O(log n) by halving the search space each iteration.
     *
     * INTERVIEW TIP:
     * Draw the array as two ascending segments. Explain: "I first figure
     * out which half is sorted, then check if target is in that sorted
     * range." Edge case: array not rotated at all (still works). Clarify:
     * "Are there duplicates?" (If yes, worst case becomes O(n) — #81).
     *
     * EXAMPLE:
     * Input: [4,5,6,7,0,1,2], target=0
     * left=0, right=6, mid=3 → arr[3]=7, not target
     * arr[0]=4 <= arr[3]=7 → left half [4,5,6,7] is sorted
     * Is 0 in [4,7]? No → search right: left=4
     * left=4, right=6, mid=5 → arr[5]=1, not target
     * arr[4]=0 <= arr[5]=1 → left half [0,1] is sorted
     * Is 0 in [0,1]? Yes → search left: right=4
     * left=4, right=4, mid=4 → arr[4]=0 == target ✓
     * Output: 4
     *
     * TIME COMPLEXITY: O(log n)
     * SPACE COMPLEXITY: O(1)
     */
    public static int searchRotated(int[] nums, int target) {

        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (nums[mid] == target) return mid;

            // Determine which half is sorted
            if (nums[left] <= nums[mid]) {
                // Left half is sorted
                if (target >= nums[left] && target < nums[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } else {
                // Right half is sorted
                if (target > nums[mid] && target <= nums[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }

        return -1;
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Minimum Window Substring
     * PATTERN: Sliding Window (Variable Size) + HashMap Frequency
     * LEETCODE: #76 - Minimum Window Substring
     * DIFFICULTY: Hard
     * TAGS: String, Hash Table, Sliding Window
     * NOTE: Asked at Amazon, Meta, Google, Airbnb. The hardest and most
     *       complete sliding window problem. If you can solve this, you
     *       can solve ANY sliding window problem.
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * Given two strings s and t of lengths m and n respectively, return
     * the minimum window substring of s such that every character in t
     * (including duplicates) is included in the window. If there is no
     * such substring, return the empty string "".
     *
     * HOW TO RECOGNIZE THIS PATTERN:
     * - "minimum/shortest substring" + "contains all characters" → Sliding Window
     * - "including duplicates" → need frequency counting (HashMap)
     * - Variable-size window: expand to satisfy, shrink to minimize
     * - Similar: Longest Substring Without Repeating (#3), Substring with
     *   Concatenation of All Words (#30), Permutation in String (#567)
     *
     * STEPS TO REMEMBER:
     * 1. Build frequency map of target string t (what we need)
     * 2. Use two pointers (left, right) and a "formed" counter
     * 3. EXPAND right: add char to window map
     *    - If window frequency matches target frequency for that char → formed++
     * 4. While window is VALID (formed == required unique chars):
     *    - Update minimum window if current is smaller
     *    - SHRINK left: remove char from window map
     *      - If frequency drops below target → formed--
     *    - Move left forward
     * 5. Return the minimum window found (or "" if none)
     *
     * WHY IT WORKS:
     * We expand right to find a valid window (contains all chars of t).
     * Once valid, we shrink from left to find the minimum valid window.
     * The "formed" counter tracks how many unique characters have met
     * their required frequency, avoiding re-scanning the entire map.
     *
     * INTERVIEW TIP:
     * This is the hardest sliding window problem — if you nail this,
     * mention it shows mastery of the pattern. Key insight: use TWO maps
     * (target freq + window freq) and a "formed" counter for O(1) validity
     * check. Don't re-check all frequencies each iteration.
     * Edge cases: t longer than s → return "". t has duplicates.
     *
     * EXAMPLE:
     * Input: s = "ADOBECODEBANC", t = "ABC"
     * Target map: {A:1, B:1, C:1}, required = 3 unique chars
     *
     * Expand right until valid:
     * "ADOBEC" → has A,B,C → formed=3, valid! window="ADOBEC" (len=6)
     * Shrink left: remove A → formed=2, invalid. Record min="ADOBEC"
     *
     * Continue expanding... eventually find "BANC" (len=4) → new minimum!
     * Output: "BANC"
     *
     * TIME COMPLEXITY: O(m + n) — each char in s visited at most twice
     * SPACE COMPLEXITY: O(m + n) — two frequency maps
     */
    public static String minWindow(String s, String t) {

        if (s == null || t == null || s.length() < t.length()) return "";

        // Frequency map for target string
        Map<Character, Integer> targetMap = new HashMap<>();
        for (char c : t.toCharArray()) {
            targetMap.put(c, targetMap.getOrDefault(c, 0) + 1);
        }

        // Number of unique characters in t that need to be in the window
        int required = targetMap.size();

        // Window frequency map
        Map<Character, Integer> windowMap = new HashMap<>();

        int left = 0;
        int formed = 0; // How many unique chars in window meet target frequency

        // Track the minimum window: [length, left_index, right_index]
        int minLen = Integer.MAX_VALUE;
        int minLeft = 0;
        int minRight = 0;

        for (int right = 0; right < s.length(); right++) {

            // Expand: add right character to window
            char rightChar = s.charAt(right);
            windowMap.put(rightChar, windowMap.getOrDefault(rightChar, 0) + 1);

            // Check if this character's frequency matches target
            if (targetMap.containsKey(rightChar) &&
                windowMap.get(rightChar).intValue() == targetMap.get(rightChar).intValue()) {
                formed = formed + 1;
            }

            // Shrink: try to minimize the window while it's still valid
            while (formed == required) {

                // Update minimum window
                int windowSize = right - left + 1;
                if (windowSize < minLen) {
                    minLen = windowSize;
                    minLeft = left;
                    minRight = right;
                }

                // Remove left character from window
                char leftChar = s.charAt(left);
                windowMap.put(leftChar, windowMap.get(leftChar) - 1);

                if (targetMap.containsKey(leftChar) &&
                    windowMap.get(leftChar).intValue() < targetMap.get(leftChar).intValue()) {
                    formed = formed - 1;
                }

                left = left + 1;
            }
        }

        if (minLen == Integer.MAX_VALUE) return "";

        return s.substring(minLeft, minRight + 1);
    }

    /**
     * ═══════════════════════════════════════════════════════════════════
     * ALGORITHM: Kth Largest Element in an Array
     * PATTERN: Quickselect (Partition-based Selection)
     * LEETCODE: #215 - Kth Largest Element in an Array
     * DIFFICULTY: Medium
     * TAGS: Array, Divide and Conquer, Sorting, Heap, Quickselect
     * NOTE: Asked at Amazon, Meta, Google, Microsoft. Tests understanding
     *       of partitioning and average-case analysis. Also solvable with
     *       a min-heap of size k for O(n log k).
     * ═══════════════════════════════════════════════════════════════════
     *
     * PROBLEM STATEMENT:
     * Given an integer array nums and an integer k, return the kth
     * largest element in the array. Note that it is the kth largest
     * element in the sorted order, not the kth distinct element.
     * Can you solve it without sorting?
     *
     * HOW TO RECOGNIZE THIS PATTERN:
     * - "kth largest/smallest" → Quickselect or Heap
     * - "without full sorting" → partial sort / selection algorithm
     * - If k is small relative to n → min-heap of size k is O(n log k)
     * - If you need average O(n) → Quickselect
     * - Similar: Top K Frequent (#347), K Closest Points (#973),
     *   Find Median from Data Stream (#295)
     *
     * STEPS TO REMEMBER (Quickselect):
     * 1. Convert "kth largest" to index: targetIndex = n - k
     *    (kth largest = (n-k)th smallest in 0-indexed sorted array)
     * 2. Partition around a pivot (like quicksort):
     *    - Elements < pivot go left
     *    - Elements >= pivot go right
     *    - Pivot lands in its final sorted position
     * 3. If pivot position == targetIndex → found it!
     *    If pivot position < targetIndex → search right half
     *    If pivot position > targetIndex → search left half
     * 4. Repeat until found
     *
     * STEPS TO REMEMBER (Min-Heap approach — simpler to code):
     * 1. Create min-heap of size k
     * 2. For each element: add to heap
     *    - If heap size > k → poll (removes smallest)
     * 3. Heap top = kth largest
     *
     * WHY IT WORKS (Quickselect):
     * Partitioning places the pivot in its correct sorted position.
     * We only recurse into the half containing our target index,
     * giving O(n) average time (vs O(n log n) for full sort).
     *
     * WHY IT WORKS (Min-Heap):
     * A min-heap of size k always contains the k largest elements seen
     * so far. The smallest of those k elements (heap top) is the kth largest.
     *
     * INTERVIEW TIP:
     * Mention BOTH approaches. Quickselect is O(n) average but O(n^2) worst.
     * Heap is O(n log k) guaranteed. For interviews, heap is safer to code
     * correctly. Discuss: "If k is much smaller than n, heap is better.
     * If k ≈ n/2, Quickselect is better." Randomizing pivot avoids worst case.
     *
     * EXAMPLE (Quickselect):
     * Input: [3,2,1,5,6,4], k=2 → find 2nd largest → targetIndex = 6-2 = 4
     * Partition around pivot 4: [3,2,1] [4] [5,6] → pivot at index 3
     * 3 < 4 → search right half [5,6]
     * Partition around 5: [5] [6] → pivot at index 4
     * 4 == targetIndex ✓ → answer is 5
     * Output: 5
     *
     * EXAMPLE (Min-Heap):
     * Input: [3,2,1,5,6,4], k=2
     * Process: heap=[3]→[2,3]→[2,3] add 1, poll 1→[3,5]→[5,6]→[5,6] add 4, poll 4
     * Final heap top = 5
     * Output: 5
     *
     * TIME COMPLEXITY:
     *   Quickselect: O(n) average, O(n^2) worst case
     *   Min-Heap: O(n log k)
     * SPACE COMPLEXITY:
     *   Quickselect: O(1) in-place
     *   Min-Heap: O(k)
     */
    public static int findKthLargest(int[] nums, int k) {

        // Using Quickselect approach
        int targetIndex = nums.length - k;

        return quickSelect(nums, 0, nums.length - 1, targetIndex);
    }

    private static int quickSelect(int[] nums, int left, int right, int targetIndex) {

        if (left == right) return nums[left];

        // Choose pivot (using rightmost element)
        int pivotIndex = partition(nums, left, right);

        if (pivotIndex == targetIndex) {
            return nums[pivotIndex];
        } else if (pivotIndex < targetIndex) {
            return quickSelect(nums, pivotIndex + 1, right, targetIndex);
        } else {
            return quickSelect(nums, left, pivotIndex - 1, targetIndex);
        }
    }

    private static int partition(int[] nums, int left, int right) {

        int pivot = nums[right];
        int storeIndex = left;

        for (int i = left; i < right; i++) {
            if (nums[i] < pivot) {
                // Swap nums[i] and nums[storeIndex]
                int temp = nums[i];
                nums[i] = nums[storeIndex];
                nums[storeIndex] = temp;
                storeIndex = storeIndex + 1;
            }
        }

        // Place pivot in its final position
        int temp = nums[right];
        nums[right] = nums[storeIndex];
        nums[storeIndex] = temp;

        return storeIndex;
    }

    /**
     * Alternative: Kth Largest using Min-Heap (simpler, guaranteed O(n log k))
     */
    public static int findKthLargestHeap(int[] nums, int k) {

        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int num : nums) {
            minHeap.offer(num);

            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }

        return minHeap.peek();
    }

    public static void main(String[] args) {

        /*
         * =========================================
         * THREE SUM
         * =========================================
         */
        int[] threeSumArr = {-1, 0, 1, 2, -1, -4};
        System.out.println("THREE SUM:");
        System.out.println(threeSum(threeSumArr));
        System.out.println();


        /*
         * =========================================
         * FACTORIAL
         * =========================================
         */
        System.out.println("FACTORIAL:");
        System.out.println(factorial(5, new HashMap<>()));
        System.out.println();


        /*
         * =========================================
         * FIBONACCI
         * =========================================
         */
        System.out.println("FIBONACCI:");
        System.out.println(fibonacci(6, new HashMap<>()));
        System.out.println();


        /*
         * =========================================
         * SUM OF UNIQUE ELEMENTS
         * =========================================
         */
        int[] uniqueArr = {1, 2, 2, 3, 4, 4};

        System.out.println("SUM OF UNIQUE ELEMENTS:");
        System.out.println(sumOfUniqueElements(uniqueArr));
        System.out.println();


        /*
         * =========================================
         * REMOVE DUPLICATE CHARACTERS
         * =========================================
         */
        System.out.println("REMOVE DUPLICATE CHARACTERS:");
        System.out.println(Arrays.toString(removeDuplicateCharacters("banana")));
        System.out.println();


        /*
         * =========================================
         * MAJORITY ELEMENT
         * =========================================
         */
        int[] majorityArr = {2, 2, 1, 2, 3, 2, 2};

        System.out.println("MAJORITY ELEMENT:");
        System.out.println(getMajorityElement(majorityArr));
        System.out.println();


        /*
         * =========================================
         * REMOVE DUPLICATES FROM SORTED ARRAY
         * =========================================
         */
        int[] duplicateArr = {1, 1, 2, 2, 3, 4, 4};

        System.out.println("REMOVE DUPLICATES:");
        System.out.println(Arrays.toString(removeDuplicates(duplicateArr)));
        System.out.println();


        /*
         * =========================================
         * VALID ANAGRAM
         * =========================================
         */
        System.out.println("VALID ANAGRAM:");
        System.out.println(isAnagram("listen", "silent"));
        System.out.println();


        /*
         * =========================================
         * CHARACTER OCCURRENCES
         * =========================================
         */
        System.out.println("CHARACTER OCCURRENCES:");
        System.out.println(getCharacterOccurrence("aabbbc"));
        System.out.println();


        /*
         * =========================================
         * MERGE SORTED LISTS
         * =========================================
         */
        List<Integer> l1 = Arrays.asList(1, 3, 5);
        List<Integer> l2 = Arrays.asList(2, 4, 6);

        System.out.println("MERGE SORTED LISTS:");
        System.out.println(mergeSortedLists(l1, l2));
        System.out.println();


        /*
         * =========================================
         * TWO SUM (TWO POINTERS)
         * =========================================
         */
        int[] twoSumArr = {1, 2, 3, 4, 6};

        System.out.println("TWO SUM (TWO POINTERS):");
        System.out.println(Arrays.toString(twoSum(twoSumArr, 6)));
        System.out.println();


        /*
         * =========================================
         * TWO SUM (HASHMAP)
         * =========================================
         */
        int[] twoSumHashArr = {2, 7, 11, 15};

        System.out.println("TWO SUM (HASHMAP):");
        System.out.println(Arrays.toString(twoSum1(twoSumHashArr, 9)));
        System.out.println();


        /*
         * =========================================
         * SORTED SQUARES
         * =========================================
         */
        int[] squaresArr = {-4, -1, 0, 3, 10};

        System.out.println("SORTED SQUARES:");
        System.out.println(Arrays.toString(sortedSquares(squaresArr)));
        System.out.println();


        /*
         * =========================================
         * MERGE SORTED ARRAYS
         * =========================================
         */
        int[] mergeA = {1, 3, 5};
        int[] mergeB = {2, 4, 6};

        System.out.println("MERGE SORTED ARRAYS:");
        System.out.println(Arrays.toString(mergeSortedArrays(mergeA, mergeB)));
        System.out.println();


        /*
         * =========================================
         * LONGEST SUBSTRING WITHOUT REPEATING CHARACTERS
         * =========================================
         */
        System.out.println("LONGEST SUBSTRING:");
        System.out.println(lengthOfLongestSubstring("abcabcbb"));
        System.out.println();


        /*
         * =========================================
         * REVERSE STRING
         * =========================================
         */
        System.out.println("REVERSE STRING:");
        System.out.println(reverseString("hello"));
        System.out.println();


        /*
         * =========================================
         * MAXIMUM SUM SUBARRAY
         * =========================================
         */
        int[] maxSubArr = {2, 1, 5, 1, 3, 2};

        System.out.println("MAXIMUM SUM SUBARRAY:");
        System.out.println(maxSumSubarray(maxSubArr, 3));
        System.out.println();


        /*
         * =========================================
         * MINIMUM SIZE SUBARRAY SUM
         * =========================================
         */
        int[] minSubArr = {2, 3, 1, 2, 4, 3};

        System.out.println("MINIMUM SIZE SUBARRAY:");
        System.out.println(minSubArrayLen(7, minSubArr));
        System.out.println();


        /*
         * =========================================
         * VALID PARENTHESES
         * =========================================
         */
        System.out.println("VALID PARENTHESES:");
        System.out.println(isValidParentheses("()[]{}"));
        System.out.println();


        /*
         * =========================================
         * MIN STACK
         * =========================================
         */
        Main main = new Main();
        MinStack minStack = main.new MinStack();

        minStack.push(3);
        minStack.push(1);
        minStack.push(2);

        System.out.println("MIN STACK:");
        System.out.println(minStack.getMin());
        System.out.println();


        /*
         * =========================================
         * BINARY SEARCH
         * =========================================
         */
        int[] binaryArr = {1, 2, 3, 4, 5};

        System.out.println("BINARY SEARCH:");
        System.out.println(binarySearch(binaryArr, 4));
        System.out.println();


        /*
         * =========================================
         * REVERSE LINKED LIST
         * =========================================
         */
        ListNode reverseHead = new ListNode(1);
        reverseHead.next = new ListNode(2);
        reverseHead.next.next = new ListNode(3);
        reverseHead.next.next.next = new ListNode(4);
        reverseHead.next.next.next.next = new ListNode(5);

        System.out.println("REVERSE LINKED LIST:");
        ListNode reversed = reverseLinkedList(reverseHead);
        StringBuilder reversedStr = new StringBuilder();
        ListNode current = reversed;
        while (current != null) {
            reversedStr.append(current.val);
            if (current.next != null) {
                reversedStr.append("->");
            }
            current = current.next;
        }
        System.out.println(reversedStr.toString());
        System.out.println();


        /*
         * =========================================
         * DEPTH FIRST SEARCH (DFS)
         * =========================================
         */
        Map<Integer, List<Integer>> dfsGraph = new HashMap<>();
        dfsGraph.put(0, Arrays.asList(1, 2));
        dfsGraph.put(1, Arrays.asList(0, 3));
        dfsGraph.put(2, Arrays.asList(0));
        dfsGraph.put(3, Arrays.asList(1));

        System.out.println("DEPTH FIRST SEARCH (DFS):");
        dfs(dfsGraph, 0, new HashSet<>());
        System.out.println();


        /*
         * =========================================
         * NUMBER OF ISLANDS
         * =========================================
         */
        char[][] islandGrid = {
            {'1', '1', '0', '0', '0'},
            {'1', '1', '0', '0', '0'},
            {'0', '0', '1', '0', '0'},
            {'0', '0', '0', '1', '1'}
        };

        System.out.println("NUMBER OF ISLANDS:");
        System.out.println(numIslands(islandGrid));
        System.out.println();


        /*
         * =========================================
         * MERGE SORT
         * =========================================
         */
        int[] mergeSortArr = {5, 2, 8, 1, 9};

        System.out.println("MERGE SORT:");
        System.out.println(Arrays.toString(mergeSort(mergeSortArr)));
        System.out.println();


        /*
         * =========================================
         * TOP K FREQUENT ELEMENTS
         * =========================================
         */
        int[] topKArr = {1, 1, 1, 2, 2, 3};

        System.out.println("TOP K FREQUENT ELEMENTS:");
        System.out.println(Arrays.toString(topKFrequent(topKArr, 2)));
        System.out.println();


        /*
         * =========================================
         * CONTAINER WITH MOST WATER
         * =========================================
         */
        int[] containerHeights = {1, 8, 6, 2, 5, 4, 8, 3, 7};

        System.out.println("CONTAINER WITH MOST WATER:");
        System.out.println(maxArea(containerHeights));
        System.out.println();


        /*
         * =========================================
         * MAXIMUM SUBARRAY (KADANE'S)
         * =========================================
         */
        int[] maxSubArrayInput = {-2, 1, -3, 4, -1, 2, 1, -5, 4};

        System.out.println("MAXIMUM SUBARRAY (KADANE'S):");
        System.out.println(maxSubArray(maxSubArrayInput));
        System.out.println();


        /*
         * =========================================
         * COIN CHANGE
         * =========================================
         */
        int[] coinChangeCoins = {1, 5, 10};
        int coinChangeAmount = 12;

        System.out.println("COIN CHANGE:");
        System.out.println(coinChange(coinChangeCoins, coinChangeAmount));
        System.out.println();


        /*
         * =========================================
         * CLIMBING STAIRS
         * =========================================
         */
        System.out.println("CLIMBING STAIRS:");
        System.out.println(climbStairs(5));
        System.out.println();


        /*
         * =========================================
         * PRODUCT EXCEPT SELF
         * =========================================
         */
        int[] productArr = {1, 2, 3, 4};

        System.out.println("PRODUCT EXCEPT SELF:");
        System.out.println(Arrays.toString(productExceptSelf(productArr)));
        System.out.println();


        /*
         * =========================================
         * BINARY TREE LEVEL ORDER TRAVERSAL
         * =========================================
         */
        TreeNode levelRoot = new TreeNode(3);
        levelRoot.left = new TreeNode(9);
        levelRoot.right = new TreeNode(20);
        levelRoot.right.left = new TreeNode(15);
        levelRoot.right.right = new TreeNode(7);

        System.out.println("BINARY TREE LEVEL ORDER TRAVERSAL:");
        System.out.println(levelOrder(levelRoot));
        System.out.println();


        /*
         * =========================================
         * GROUP ANAGRAMS
         * =========================================
         */
        String[] anagramStrs = {"eat", "tea", "tan", "ate", "nat", "bat"};

        System.out.println("GROUP ANAGRAMS:");
        System.out.println(groupAnagrams(anagramStrs));
        System.out.println();


        /*
         * =========================================
         * WORD SEARCH
         * =========================================
         */
        char[][] wordBoard = {
            {'A', 'B', 'C', 'E'},
            {'S', 'F', 'C', 'S'},
            {'A', 'D', 'E', 'E'}
        };

        System.out.println("WORD SEARCH:");
        System.out.println(wordSearch(wordBoard, "ABCCED"));
        System.out.println();


        /*
         * =========================================
         * ROTATE ARRAY
         * =========================================
         */
        int[] rotateArr = {1, 2, 3, 4, 5, 6, 7};

        System.out.println("ROTATE ARRAY:");
        rotateArray(rotateArr, 3);
        System.out.println(Arrays.toString(rotateArr));
        System.out.println();


        /*
         * =========================================
         * LRU CACHE
         * =========================================
         */
        Main mainInstance = new Main();
        LRUCache lruCache = mainInstance.new LRUCache(2);
        lruCache.put(1, 1);
        lruCache.put(2, 2);

        System.out.println("LRU CACHE:");
        System.out.println("get(1): " + lruCache.get(1));
        lruCache.put(3, 3);
        System.out.println("get(2) after eviction: " + lruCache.get(2));
        System.out.println("get(3): " + lruCache.get(3));
        System.out.println();


        /*
         * =========================================
         * TRAPPING RAIN WATER
         * =========================================
         */
        int[] trapHeight = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};

        System.out.println("TRAPPING RAIN WATER:");
        System.out.println(trap(trapHeight));
        System.out.println();


        /*
         * =========================================
         * MERGE K SORTED LISTS
         * =========================================
         */
        ListNode list1 = new ListNode(1);
        list1.next = new ListNode(4);
        list1.next.next = new ListNode(5);

        ListNode list2 = new ListNode(1);
        list2.next = new ListNode(3);
        list2.next.next = new ListNode(4);

        ListNode list3 = new ListNode(2);
        list3.next = new ListNode(6);

        ListNode[] kLists = {list1, list2, list3};
        ListNode mergedList = mergeKLists(kLists);

        StringBuilder mergedStr = new StringBuilder();
        ListNode mergedCurrent = mergedList;
        while (mergedCurrent != null) {
            mergedStr.append(mergedCurrent.val);
            if (mergedCurrent.next != null) {
                mergedStr.append("->");
            }
            mergedCurrent = mergedCurrent.next;
        }

        System.out.println("MERGE K SORTED LISTS:");
        System.out.println(mergedStr.toString());
        System.out.println();


        /*
         * =========================================
         * LONGEST PALINDROMIC SUBSTRING
         * =========================================
         */
        System.out.println("LONGEST PALINDROMIC SUBSTRING:");
        System.out.println(longestPalindrome("babad"));
        System.out.println();


        /*
         * =========================================
         * SUBSETS
         * =========================================
         */
        int[] subsetsArr = {1, 2, 3};

        System.out.println("SUBSETS:");
        System.out.println(subsets(subsetsArr));
        System.out.println();


        /*
         * =========================================
         * PERMUTATIONS
         * =========================================
         */
        int[] permuteArr = {1, 2, 3};

        System.out.println("PERMUTATIONS:");
        System.out.println(permute(permuteArr));
        System.out.println();


        /*
         * =========================================
         * LONGEST COMMON SUBSEQUENCE
         * =========================================
         */
        System.out.println("LONGEST COMMON SUBSEQUENCE:");
        System.out.println(longestCommonSubsequence("abcde", "ace"));
        System.out.println();


        /*
         * =========================================
         * SLIDING WINDOW MAXIMUM
         * =========================================
         */
        int[] slidingArr = {1, 3, -1, -3, 5, 3, 6, 7};

        System.out.println("SLIDING WINDOW MAXIMUM:");
        System.out.println(Arrays.toString(maxSlidingWindow(slidingArr, 3)));
        System.out.println();


        /*
         * =========================================
         * SERIALIZE / DESERIALIZE BINARY TREE
         * =========================================
         */
        TreeNode serTree = new TreeNode(1);
        serTree.left = new TreeNode(2);
        serTree.right = new TreeNode(3);
        serTree.right.left = new TreeNode(4);
        serTree.right.right = new TreeNode(5);

        String serialized = serialize(serTree);
        TreeNode deserialized = deserialize(serialized);
        String serializedAgain = serialize(deserialized);

        System.out.println("SERIALIZE / DESERIALIZE BINARY TREE:");
        System.out.println("Serialized:   " + serialized);
        System.out.println("Round-trip:   " + serializedAgain);
        System.out.println("Match: " + serialized.equals(serializedAgain));
        System.out.println();


        /*
         * =========================================
         * WORD DICTIONARY (TRIE + DFS)
         * =========================================
         */
        WordDictionary dict = new WordDictionary();
        dict.addWord("bad");
        dict.addWord("dad");
        dict.addWord("mad");

        System.out.println("WORD DICTIONARY (TRIE):");
        System.out.println("search('pad'): " + dict.search("pad"));
        System.out.println("search('bad'): " + dict.search("bad"));
        System.out.println("search('.ad'): " + dict.search(".ad"));
        System.out.println("search('b..'): " + dict.search("b.."));
        System.out.println();


        /*
         * =========================================
         * MEETING ROOMS II (MIN HEAP)
         * =========================================
         */
        int[][] meetings1 = {{0, 30}, {5, 10}, {15, 20}};
        int[][] meetings2 = {{7, 10}, {2, 4}};

        System.out.println("MEETING ROOMS II (Min Heap):");
        System.out.println("[[0,30],[5,10],[15,20]] -> " + minMeetingRooms(meetings1));
        System.out.println("[[7,10],[2,4]] -> " + minMeetingRooms(meetings2));
        System.out.println();


        /*
         * =========================================
         * MEETING ROOMS II (SWEEP LINE)
         * =========================================
         */
        int[][] meetings3 = {{0, 30}, {5, 10}, {15, 20}};
        int[][] meetings4 = {{7, 10}, {2, 4}};

        System.out.println("MEETING ROOMS II (Sweep Line):");
        System.out.println("[[0,30],[5,10],[15,20]] -> " + minMeetingRoomsSweepLine(meetings3));
        System.out.println("[[7,10],[2,4]] -> " + minMeetingRoomsSweepLine(meetings4));
        System.out.println();


        /*
         * =========================================
         * SEARCH IN ROTATED SORTED ARRAY
         * =========================================
         */
        int[] rotatedArr = {4, 5, 6, 7, 0, 1, 2};

        System.out.println("SEARCH IN ROTATED SORTED ARRAY:");
        System.out.println("[4,5,6,7,0,1,2] target=0 -> index " + searchRotated(rotatedArr, 0));
        System.out.println("[4,5,6,7,0,1,2] target=3 -> index " + searchRotated(rotatedArr, 3));
        System.out.println("[4,5,6,7,0,1,2] target=5 -> index " + searchRotated(rotatedArr, 5));
        System.out.println();


        /*
         * =========================================
         * MINIMUM WINDOW SUBSTRING
         * =========================================
         */
        System.out.println("MINIMUM WINDOW SUBSTRING:");
        System.out.println("s=\"ADOBECODEBANC\", t=\"ABC\" -> \"" + minWindow("ADOBECODEBANC", "ABC") + "\"");
        System.out.println("s=\"a\", t=\"a\" -> \"" + minWindow("a", "a") + "\"");
        System.out.println("s=\"a\", t=\"aa\" -> \"" + minWindow("a", "aa") + "\"");
        System.out.println();


        /*
         * =========================================
         * KTH LARGEST ELEMENT
         * =========================================
         */
        int[] kthArr1 = {3, 2, 1, 5, 6, 4};
        int[] kthArr2 = {3, 2, 1, 5, 6, 4};

        System.out.println("KTH LARGEST ELEMENT:");
        System.out.println("[3,2,1,5,6,4] k=2 (Quickselect) -> " + findKthLargest(kthArr1, 2));
        System.out.println("[3,2,1,5,6,4] k=2 (Min-Heap)    -> " + findKthLargestHeap(kthArr2, 2));
        System.out.println();
    }
}
