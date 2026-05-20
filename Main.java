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
 * MAIN CLASS CONTAINING ALL DSA PATTERNS
 *
 * Purpose:
 * - Practice common interview algorithms
 * - Learn patterns (two pointers, sliding window, hashing, recursion)
 */
public class Main {

    /**
     * PROBLEM:
     * THREE SUM (Find all triplets that sum to zero)
     *
     * IDEA:
     * Sort array, fix one number, then use two pointers.
     *
     * WHY IT WORKS:
     * Sorting enables efficient pair search and duplicate handling.
     *
     * EXAMPLE:
     * Input: [-1, 0, 1, 2, -1, -4]
     * Output: [[-1,-1,2], [-1,0,1]]
     *
     * TIME COMPLEXITY: O(n^2)
     * SPACE COMPLEXITY: O(k)
     */
    public static List<List<Integer>> threeSum(int[] arr) {
        List<List<Integer>> result = new ArrayList<>();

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
     * PROBLEM:
     * FACTORIAL USING MEMOIZATION (Top-down DP factorial)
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
     * PROBLEM:
     * FIBONACCI USING MEMOIZATION (Top-down DP Fibonacci)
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
     * PROBLEM:
     * SUM OF UNIQUE ELEMENTS (HashMap frequency counting)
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
     * PROBLEM:
     * REMOVE DUPLICATE CHARACTERS (Sorting + two pointers)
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
     * PROBLEM:
     * MAJORITY ELEMENT (Frequency counting approach - suboptimal)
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
     * PROBLEM:
     * REMOVE DUPLICATES FROM SORTED ARRAY (Two pointers in-place)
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
     * PROBLEM:
     * VALID ANAGRAM (Sorting comparison)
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
     * PROBLEM:
     * CHARACTER FREQUENCY ENCODING (HashMap counting)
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
     * SPACE COMPLEXITY: O(k)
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
     * PROBLEM:
     * MERGE TWO SORTED LISTS (Two pointers merge)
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
     * PROBLEM:
     * TWO SUM (Two pointers on sorted array)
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
     * PROBLEM:
     * TWO SUM (HashMap approach)
     *
     * IDEA:
     * Store visited elements and check complements.
     *
     * WHY IT WORKS:
     * HashMap allows O(1) lookup.
     *
     * EXAMPLE:
     * Input: [2,7,11,15], target=9
     * Output: [0,1]
     *
     * TIME COMPLEXITY: O(n)
     * SPACE COMPLEXITY: O(n)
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
     * PROBLEM:
     * SORTED SQUARES (Two pointers)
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
     * PROBLEM:
     * MERGE SORTED ARRAYS (Merge step of merge sort)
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
     * PROBLEM:
     * LONGEST SUBSTRING WITHOUT REPEATING CHARACTERS (Sliding Window)
     *
     * IDEA:
     * Expand window and shrink when duplicates appear.
     *
     * WHY IT WORKS:
     * Maintains a valid substring with unique characters.
     *
     * EXAMPLE:
     * Input: "abcabcbb"
     * Output: 3
     *
     * TIME COMPLEXITY: O(n)
     * SPACE COMPLEXITY: O(k)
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
     * PROBLEM:
     * REVERSE STRING (Two pointers swap)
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
     * PROBLEM:
     * MAXIMUM SUM SUBARRAY (Fixed Sliding Window)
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
     * PROBLEM:
     * MINIMUM SIZE SUBARRAY SUM (Sliding Window)
     *
     * IDEA:
     * Expand and shrink window to find minimum valid length.
     *
     * WHY IT WORKS:
     * Maintains running sum efficiently.
     *
     * EXAMPLE:
     * Input: target=7, arr=[2,3,1,2,4,3]
     * Output: 2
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
     * PROBLEM:
     * VALID PARENTHESES (Stack matching)
     *
     * IDEA:
     * Push opening brackets, match closing brackets using stack.
     *
     * WHY IT WORKS:
     * Stack preserves correct nesting order.
     *
     * EXAMPLE:
     * Input: "()[]{}"
     * Output: true
     *
     * TIME COMPLEXITY: O(n)
     * SPACE COMPLEXITY: O(n)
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
     * PROBLEM:
     * MIN STACK (Design stack with O(1) min retrieval)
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
     * PROBLEM:
     * LRU CACHE (Least Recently Used Cache)
     *
     * IDEA:
     * Combine a HashMap for O(1) key lookup with a doubly-linked list for O(1)
     * recency tracking. The head of the list is the most recently used; the tail
     * is the least recently used.
     *
     * WHY IT WORKS:
     * The HashMap provides instant access to any node by key. The doubly-linked list
     * allows O(1) removal and insertion, so moving a node to the head (most recent)
     * or removing the tail (least recent) are both constant-time operations.
     *
     * EXAMPLE:
     * Input: capacity=2, put(1,1), put(2,2), get(1), put(3,3)
     * Output: get(1)->1, get(2)->-1 (evicted), get(3)->3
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
     * PROBLEM:
     * LINKED LIST CYCLE DETECTION (Floyd's Tortoise and Hare)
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
     * PROBLEM:
     * MIDDLE OF LINKED LIST (Two pointers)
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
     * PROBLEM:
     * REVERSE LINKED LIST (Linked List)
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
     * PROBLEM:
     * BINARY SEARCH (Divide and conquer search)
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
     * PROBLEM:
     * LOWEST COMMON ANCESTOR (Binary Tree LCA)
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
     * SPACE COMPLEXITY: O(h)
     */
    public static TreeNode lca(TreeNode root, TreeNode target1, TreeNode target2) {

        if (root == null || root == target1 || root == target2) return root;

        TreeNode left = lca(root.left, target1, target2);
        TreeNode right = lca(root.right, target1, target2);

        if (left != null && right != null) return root;

        return left != null ? left : right;
    }

    /**
     * PROBLEM:
     * BREADTH FIRST SEARCH (Graph traversal)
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
     * PROBLEM:
     * DEPTH FIRST SEARCH (DFS)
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
     * PROBLEM:
     * MAXIMUM SUBARRAY (Dynamic Programming)
     *
     * IDEA:
     * Track the maximum sum ending at each position and update the global maximum.
     *
     * WHY IT WORKS:
     * At each element, the best subarray either extends the previous best or starts fresh.
     *
     * EXAMPLE:
     * Input: [-2,1,-3,4,-1,2,1,-5,4]
     * Output: 6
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
     * PROBLEM:
     * MERGE SORT (Divide and Conquer)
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
     * PROBLEM:
     * TOP K FREQUENT ELEMENTS (Hashing)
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
     * PROBLEM:
     * CONTAINER WITH MOST WATER (Two Pointers)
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
     * PROBLEM:
     * NUMBER OF ISLANDS (DFS)
     *
     * IDEA:
     * Iterate through the grid; when a '1' is found, increment count and sink the entire island using DFS.
     *
     * WHY IT WORKS:
     * DFS marks all connected land cells as visited ('0'), so each island is counted exactly once.
     *
     * EXAMPLE:
     * Input: [["1","1","0","0","0"],["1","1","0","0","0"],["0","0","1","0","0"],["0","0","0","1","1"]]
     * Output: 3
     *
     * TIME COMPLEXITY: O(m * n)
     * SPACE COMPLEXITY: O(m * n)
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
     * PROBLEM:
     * COIN CHANGE (Dynamic Programming)
     *
     * IDEA:
     * Build up minimum coins needed for each amount from 0 to target using bottom-up DP.
     *
     * WHY IT WORKS:
     * For each amount, the optimal solution uses one coin plus the optimal solution
     * for the remaining amount. By solving smaller subproblems first, we guarantee
     * each dp[i] holds the true minimum.
     *
     * EXAMPLE:
     * Input: coins = [1, 5, 10], amount = 12
     * Output: 3
     *
     * TIME COMPLEXITY: O(amount * n)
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
     * PROBLEM:
     * CLIMBING STAIRS (Dynamic Programming)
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
     * PROBLEM:
     * PRODUCT EXCEPT SELF (Two Pointers)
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
     * PROBLEM:
     * ROTATE ARRAY (Two Pointers)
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
     * PROBLEM:
     * BINARY TREE LEVEL ORDER TRAVERSAL (BFS)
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
     * PROBLEM:
     * GROUP ANAGRAMS (Hashing)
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
     * TIME COMPLEXITY: O(n * k log k)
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
     * PROBLEM:
     * WORD SEARCH (Backtracking)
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
     * TIME COMPLEXITY: O(m * n * 4^L)
     * SPACE COMPLEXITY: O(L)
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
     * PROBLEM:
     * TRAPPING RAIN WATER (Two Pointers)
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
     * PROBLEM:
     * MERGE K SORTED LISTS (Divide and Conquer)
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
     * PROBLEM:
     * LONGEST PALINDROMIC SUBSTRING (Expand Around Center)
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
     * Output: "bab"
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
     * PROBLEM:
     * SUBSETS (Power Set Generation using Backtracking)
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
     * PROBLEM:
     * PERMUTATIONS (Backtracking)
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
     * PROBLEM:
     * LONGEST COMMON SUBSEQUENCE (Dynamic Programming)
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
     * PROBLEM:
     * SLIDING WINDOW MAXIMUM (Monotonic Deque)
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
     * PROBLEM:
     * SERIALIZE BINARY TREE (Convert tree to string)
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
     * PROBLEM:
     * DESERIALIZE BINARY TREE (Reconstruct tree from string)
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
    }
}
