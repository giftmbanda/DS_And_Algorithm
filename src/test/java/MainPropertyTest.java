import java.util.*;
import java.util.stream.*;

import net.jqwik.api.*;
import net.jqwik.api.constraints.*;

/**
 * Property-based tests for all 14 interview prep algorithms.
 * Uses jqwik with 100 minimum successful runs per property.
 */
public class MainPropertyTest {

    // =========================================================================
    // Property 1: DFS visits all reachable nodes exactly once
    // Validates: Requirements 1.1
    // =========================================================================

    @Property(tries = 100)
    @Tag("interview-prep-algorithms")
    @Tag("Property-1-DFS-visits-all-reachable-nodes-exactly-once")
    void dfsVisitsAllReachableNodesExactlyOnce(@ForAll("connectedGraphs") Map<Integer, List<Integer>> graph) {
        if (graph.isEmpty()) return;

        int startNode = graph.keySet().iterator().next();
        Set<Integer> visited = new HashSet<>();
        Main.dfs(graph, startNode, visited);

        // All nodes in a connected graph should be visited
        Set<Integer> allNodes = graph.keySet();
        for (int node : allNodes) {
            assert visited.contains(node) : "Node " + node + " was not visited";
        }

        // Visited set size should equal number of nodes (each visited exactly once)
        assert visited.size() == allNodes.size() :
            "Visited " + visited.size() + " nodes but graph has " + allNodes.size();
    }

    @Provide
    Arbitrary<Map<Integer, List<Integer>>> connectedGraphs() {
        return Arbitraries.integers().between(2, 10).flatMap(numNodes -> {
            return Arbitraries.randomValue(random -> {
                Map<Integer, List<Integer>> graph = new HashMap<>();
                for (int i = 0; i < numNodes; i++) {
                    graph.put(i, new ArrayList<>());
                }
                // Create a spanning tree to ensure connectivity
                for (int i = 1; i < numNodes; i++) {
                    int parent = random.nextInt(i);
                    graph.get(i).add(parent);
                    graph.get(parent).add(i);
                }
                // Add some random extra edges
                int extraEdges = random.nextInt(numNodes);
                for (int e = 0; e < extraEdges; e++) {
                    int u = random.nextInt(numNodes);
                    int v = random.nextInt(numNodes);
                    if (u != v && !graph.get(u).contains(v)) {
                        graph.get(u).add(v);
                        graph.get(v).add(u);
                    }
                }
                return graph;
            });
        });
    }

    // =========================================================================
    // Property 2: Number of Islands correctness
    // Validates: Requirements 1.2
    // =========================================================================

    @Property(tries = 100)
    @Tag("interview-prep-algorithms")
    @Tag("Property-2-Number-of-Islands-correctness")
    void numIslandsMatchesReferenceBFS(@ForAll("islandGrids") char[][] grid) {
        // Make two copies since numIslands modifies the grid
        char[][] gridForMain = copyGrid(grid);
        char[][] gridForRef = copyGrid(grid);

        int mainResult = Main.numIslands(gridForMain);
        int refResult = countIslandsBFS(gridForRef);

        assert mainResult == refResult :
            "numIslands returned " + mainResult + " but reference BFS returned " + refResult;
    }

    @Provide
    Arbitrary<char[][]> islandGrids() {
        return Arbitraries.integers().between(1, 8).flatMap(rows ->
            Arbitraries.integers().between(1, 8).flatMap(cols ->
                Arbitraries.randomValue(random -> {
                    char[][] grid = new char[rows][cols];
                    for (int i = 0; i < rows; i++) {
                        for (int j = 0; j < cols; j++) {
                            grid[i][j] = random.nextBoolean() ? '1' : '0';
                        }
                    }
                    return grid;
                })
            )
        );
    }

    private char[][] copyGrid(char[][] grid) {
        char[][] copy = new char[grid.length][];
        for (int i = 0; i < grid.length; i++) {
            copy[i] = Arrays.copyOf(grid[i], grid[i].length);
        }
        return copy;
    }

    private int countIslandsBFS(char[][] grid) {
        if (grid == null || grid.length == 0) return 0;
        int count = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == '1') {
                    count++;
                    bfsSink(grid, i, j);
                }
            }
        }
        return count;
    }

    private void bfsSink(char[][] grid, int row, int col) {
        Queue<int[]> queue = new LinkedList<>();
        queue.add(new int[]{row, col});
        grid[row][col] = '0';
        int[][] dirs = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            for (int[] d : dirs) {
                int nr = cell[0] + d[0];
                int nc = cell[1] + d[1];
                if (nr >= 0 && nr < grid.length && nc >= 0 && nc < grid[0].length && grid[nr][nc] == '1') {
                    grid[nr][nc] = '0';
                    queue.add(new int[]{nr, nc});
                }
            }
        }
    }

    // =========================================================================
    // Property 3: Trapping Rain Water Correctness
    // Validates: Requirements 2.1
    // =========================================================================

    @Property(tries = 100)
    @Tag("additional-amazon-algorithms")
    @Tag("Property-3-Trapping-Rain-Water-Correctness")
    void trapMatchesNaiveReference(@ForAll("nonNegativeHeightArrays") int[] height) {
        int mainResult = Main.trap(height);
        int refResult = naiveTrap(height);

        assert mainResult == refResult :
            "trap returned " + mainResult + " but naive reference returned " + refResult +
            " for height=" + Arrays.toString(height);
    }

    @Provide
    Arbitrary<int[]> nonNegativeHeightArrays() {
        return Arbitraries.integers().between(0, 100)
            .array(int[].class).ofMinSize(0).ofMaxSize(100);
    }

    private int naiveTrap(int[] height) {
        if (height == null || height.length < 3) return 0;

        int n = height.length;
        int[] maxLeft = new int[n];
        int[] maxRight = new int[n];

        maxLeft[0] = height[0];
        for (int i = 1; i < n; i++) {
            maxLeft[i] = Math.max(maxLeft[i - 1], height[i]);
        }

        maxRight[n - 1] = height[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            maxRight[i] = Math.max(maxRight[i + 1], height[i]);
        }

        int water = 0;
        for (int i = 0; i < n; i++) {
            water = water + Math.max(0, Math.min(maxLeft[i], maxRight[i]) - height[i]);
        }

        return water;
    }

    // =========================================================================
    // Property 4: Merge K Sorted Lists Correctness
    // Validates: Requirements 3.1, 3.4
    // =========================================================================

    @Property(tries = 100)
    @Tag("additional-amazon-algorithms")
    @Tag("Property-4-Merge-K-Sorted-Lists-Correctness")
    void mergeKSortedListsCorrectness(@ForAll("kSortedListsArrays") ListNode[] lists) {
        // Collect all values from input lists before merging (since merge modifies nodes)
        List<Integer> allInputValues = new ArrayList<>();
        for (ListNode head : lists) {
            ListNode current = head;
            while (current != null) {
                allInputValues.add(current.val);
                current = current.next;
            }
        }
        Collections.sort(allInputValues);

        // Merge the lists
        ListNode merged = Main.mergeKLists(lists);

        // Collect all values from merged result
        List<Integer> mergedValues = new ArrayList<>();
        ListNode current = merged;
        while (current != null) {
            mergedValues.add(current.val);
            current = current.next;
        }

        // Verify result is sorted
        for (int i = 0; i < mergedValues.size() - 1; i++) {
            assert mergedValues.get(i) <= mergedValues.get(i + 1) :
                "Merged list is not sorted at index " + i + ": " +
                mergedValues.get(i) + " > " + mergedValues.get(i + 1);
        }

        // Verify multiset of values equals the union of input multisets
        List<Integer> sortedMergedValues = new ArrayList<>(mergedValues);
        Collections.sort(sortedMergedValues);
        assert allInputValues.equals(sortedMergedValues) :
            "Merged list values " + sortedMergedValues +
            " do not match input values " + allInputValues;
    }

    @Provide
    Arbitrary<ListNode[]> kSortedListsArrays() {
        return Arbitraries.integers().between(1, 10).flatMap(numLists ->
            Arbitraries.randomValue(random -> {
                ListNode[] lists = new ListNode[numLists];
                for (int i = 0; i < numLists; i++) {
                    int length = random.nextInt(21); // 0 to 20
                    if (length == 0) {
                        lists[i] = null;
                    } else {
                        // Generate sorted values between -100 and 100
                        int[] values = new int[length];
                        for (int j = 0; j < length; j++) {
                            values[j] = random.nextInt(201) - 100; // -100 to 100
                        }
                        Arrays.sort(values);

                        // Build linked list from sorted values
                        ListNode head = new ListNode(values[0]);
                        ListNode curr = head;
                        for (int j = 1; j < length; j++) {
                            curr.next = new ListNode(values[j]);
                            curr = curr.next;
                        }
                        lists[i] = head;
                    }
                }
                return lists;
            })
        );
    }

    // =========================================================================
    // Property 3: Maximum Subarray matches brute force
    // Validates: Requirements 1.3
    // =========================================================================

    @Property(tries = 100)
    @Tag("interview-prep-algorithms")
    @Tag("Property-3-Maximum-Subarray-matches-brute-force")
    void maxSubArrayMatchesBruteForce(@ForAll("nonEmptyIntArrays") int[] nums) {
        int kadaneResult = Main.maxSubArray(nums);
        int bruteResult = bruteForceMaxSubArray(nums);

        assert kadaneResult == bruteResult :
            "maxSubArray returned " + kadaneResult + " but brute force returned " + bruteResult;
    }

    @Provide
    Arbitrary<int[]> nonEmptyIntArrays() {
        return Arbitraries.integers().between(-100, 100)
            .array(int[].class).ofMinSize(1).ofMaxSize(50);
    }

    private int bruteForceMaxSubArray(int[] nums) {
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            int sum = 0;
            for (int j = i; j < nums.length; j++) {
                sum = sum + nums[j];
                if (sum > max) {
                    max = sum;
                }
            }
        }
        return max;
    }

    // =========================================================================
    // Property 4: Merge Sort produces a sorted permutation
    // Validates: Requirements 1.4
    // =========================================================================

    @Property(tries = 100)
    @Tag("interview-prep-algorithms")
    @Tag("Property-4-Merge-Sort-produces-a-sorted-permutation")
    void mergeSortProducesSortedPermutation(@ForAll("intArrays") int[] input) {
        int[] sorted = Main.mergeSort(input.clone());

        // Check sorted
        for (int i = 0; i < sorted.length - 1; i++) {
            assert sorted[i] <= sorted[i + 1] :
                "Not sorted at index " + i + ": " + sorted[i] + " > " + sorted[i + 1];
        }

        // Check permutation (same elements, same frequencies)
        int[] inputCopy = input.clone();
        Arrays.sort(inputCopy);
        assert Arrays.equals(inputCopy, sorted) :
            "Result is not a permutation of input";
    }

    @Provide
    Arbitrary<int[]> intArrays() {
        return Arbitraries.integers().between(-1000, 1000)
            .array(int[].class).ofMinSize(0).ofMaxSize(100);
    }

    // =========================================================================
    // Property 5: Product Except Self invariant
    // Validates: Requirements 1.5
    // =========================================================================

    @Property(tries = 100)
    @Tag("interview-prep-algorithms")
    @Tag("Property-5-Product-Except-Self-invariant")
    void productExceptSelfInvariant(@ForAll("smallIntArraysMinTwo") int[] nums) {
        int[] result = Main.productExceptSelf(nums);

        assert result.length == nums.length :
            "Result length " + result.length + " != input length " + nums.length;

        for (int i = 0; i < nums.length; i++) {
            int expectedProduct = 1;
            for (int j = 0; j < nums.length; j++) {
                if (j != i) {
                    expectedProduct = expectedProduct * nums[j];
                }
            }
            assert result[i] == expectedProduct :
                "productExceptSelf[" + i + "] = " + result[i] + " but expected " + expectedProduct;
        }
    }

    @Provide
    Arbitrary<int[]> smallIntArraysMinTwo() {
        return Arbitraries.integers().between(-10, 10)
            .array(int[].class).ofMinSize(2).ofMaxSize(20);
    }

    // =========================================================================
    // Property 6: Reverse Linked List round-trip
    // Validates: Requirements 1.6
    // =========================================================================

    @Property(tries = 100)
    @Tag("interview-prep-algorithms")
    @Tag("Property-6-Reverse-Linked-List-round-trip")
    void reverseLinkedListRoundTrip(@ForAll("intLists") List<Integer> values) {
        ListNode head = buildList(values);
        ListNode reversed = Main.reverseLinkedList(head);
        ListNode doubleReversed = Main.reverseLinkedList(reversed);

        List<Integer> result = listToValues(doubleReversed);
        assert values.equals(result) :
            "Double reverse produced " + result + " but expected " + values;
    }

    @Provide
    Arbitrary<List<Integer>> intLists() {
        return Arbitraries.integers().between(-100, 100)
            .list().ofMinSize(0).ofMaxSize(50);
    }

    private ListNode buildList(List<Integer> values) {
        if (values.isEmpty()) return null;
        ListNode head = new ListNode(values.get(0));
        ListNode current = head;
        for (int i = 1; i < values.size(); i++) {
            current.next = new ListNode(values.get(i));
            current = current.next;
        }
        return head;
    }

    private List<Integer> listToValues(ListNode head) {
        List<Integer> values = new ArrayList<>();
        ListNode current = head;
        while (current != null) {
            values.add(current.val);
            current = current.next;
        }
        return values;
    }

    // =========================================================================
    // Property 7: Level Order Traversal groups nodes by depth
    // Validates: Requirements 1.7
    // =========================================================================

    @Property(tries = 100)
    @Tag("interview-prep-algorithms")
    @Tag("Property-7-Level-Order-Traversal-groups-nodes-by-depth")
    void levelOrderGroupsNodesByDepth(@ForAll("binaryTrees") TreeNode root) {
        List<List<Integer>> result = Main.levelOrder(root);

        // Collect all nodes with their depths using reference DFS
        Map<Integer, List<Integer>> depthMap = new HashMap<>();
        collectByDepth(root, 0, depthMap);

        int totalNodes = depthMap.values().stream().mapToInt(List::size).sum();
        int resultNodes = result.stream().mapToInt(List::size).sum();

        // Every node appears exactly once
        assert totalNodes == resultNodes :
            "Expected " + totalNodes + " nodes but got " + resultNodes;

        // Nodes at depth d appear in the d-th list
        for (int d = 0; d < result.size(); d++) {
            List<Integer> expectedAtDepth = depthMap.getOrDefault(d, new ArrayList<>());
            List<Integer> actualAtDepth = result.get(d);
            // Same elements (order within level matches BFS left-to-right)
            assert expectedAtDepth.size() == actualAtDepth.size() :
                "At depth " + d + ": expected " + expectedAtDepth.size() + " nodes but got " + actualAtDepth.size();
            // Check same multiset of values
            List<Integer> sortedExpected = new ArrayList<>(expectedAtDepth);
            List<Integer> sortedActual = new ArrayList<>(actualAtDepth);
            Collections.sort(sortedExpected);
            Collections.sort(sortedActual);
            assert sortedExpected.equals(sortedActual) :
                "At depth " + d + ": expected values " + sortedExpected + " but got " + sortedActual;
        }
    }

    @Provide
    Arbitrary<TreeNode> binaryTrees() {
        return Arbitraries.integers().between(0, 20).flatMap(size -> {
            if (size == 0) return Arbitraries.just(null);
            return Arbitraries.randomValue(random -> {
                return buildRandomTree(size, random);
            });
        });
    }

    private TreeNode buildRandomTree(int size, Random random) {
        if (size == 0) return null;
        TreeNode root = new TreeNode(random.nextInt(201) - 100);
        // Distribute remaining nodes between left and right
        int leftSize = random.nextInt(size); // 0 to size-1
        int rightSize = size - 1 - leftSize;
        root.left = buildRandomTree(leftSize, random);
        root.right = buildRandomTree(rightSize, random);
        return root;
    }

    private void collectByDepth(TreeNode node, int depth, Map<Integer, List<Integer>> depthMap) {
        if (node == null) return;
        depthMap.computeIfAbsent(depth, k -> new ArrayList<>()).add(node.val);
        collectByDepth(node.left, depth + 1, depthMap);
        collectByDepth(node.right, depth + 1, depthMap);
    }

    // =========================================================================
    // Property 8: Top K Frequent Elements correctness
    // Validates: Requirements 1.8
    // =========================================================================

    @Property(tries = 100)
    @Tag("interview-prep-algorithms")
    @Tag("Property-8-Top-K-Frequent-Elements-correctness")
    void topKFrequentElementsCorrectness(@ForAll("topKInputs") TopKInput input) {
        int[] result = Main.topKFrequent(input.nums, input.k);

        // Build frequency map
        Map<Integer, Integer> freqMap = new HashMap<>();
        for (int num : input.nums) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        Set<Integer> resultSet = new HashSet<>();
        for (int r : result) {
            resultSet.add(r);
        }

        // Result should have exactly k elements
        assert result.length == input.k :
            "Expected " + input.k + " elements but got " + result.length;

        // Every element in result should have freq >= every element not in result
        int minFreqInResult = Integer.MAX_VALUE;
        for (int r : result) {
            int freq = freqMap.getOrDefault(r, 0);
            if (freq < minFreqInResult) {
                minFreqInResult = freq;
            }
        }

        for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
            if (!resultSet.contains(entry.getKey())) {
                assert entry.getValue() <= minFreqInResult :
                    "Element " + entry.getKey() + " with freq " + entry.getValue() +
                    " not in result, but min freq in result is " + minFreqInResult;
            }
        }
    }

    @Provide
    Arbitrary<TopKInput> topKInputs() {
        return Arbitraries.randomValue(random -> {
            int len = 2 + random.nextInt(29); // 2 to 30
            int[] nums = new int[len];
            for (int i = 0; i < len; i++) {
                nums[i] = random.nextInt(20); // values 0-19 to create duplicates
            }
            // Count distinct elements
            Set<Integer> distinct = new HashSet<>();
            for (int n : nums) distinct.add(n);
            int k = 1 + random.nextInt(distinct.size()); // 1 to numDistinct
            return new TopKInput(nums, k);
        });
    }

    static class TopKInput {
        int[] nums;
        int k;
        TopKInput(int[] nums, int k) {
            this.nums = nums;
            this.k = k;
        }
        @Override
        public String toString() {
            return "TopKInput{nums=" + Arrays.toString(nums) + ", k=" + k + "}";
        }
    }

    // =========================================================================
    // Property 9: Group Anagrams correctness
    // Validates: Requirements 1.9
    // =========================================================================

    @Property(tries = 100)
    @Tag("interview-prep-algorithms")
    @Tag("Property-9-Group-Anagrams-correctness")
    void groupAnagramsCorrectness(@ForAll("stringArrays") String[] strs) {
        List<List<String>> groups = Main.groupAnagrams(strs);

        // All strings within same group are anagrams
        for (List<String> group : groups) {
            if (group.size() <= 1) continue;
            String sortedFirst = sortString(group.get(0));
            for (int i = 1; i < group.size(); i++) {
                String sortedCurrent = sortString(group.get(i));
                assert sortedFirst.equals(sortedCurrent) :
                    "'" + group.get(0) + "' and '" + group.get(i) + "' are in same group but not anagrams";
            }
        }

        // No two strings in different groups are anagrams
        for (int i = 0; i < groups.size(); i++) {
            for (int j = i + 1; j < groups.size(); j++) {
                String keyI = sortString(groups.get(i).get(0));
                String keyJ = sortString(groups.get(j).get(0));
                assert !keyI.equals(keyJ) :
                    "Groups " + i + " and " + j + " have anagrams in different groups";
            }
        }

        // All input strings appear in some group
        List<String> allGrouped = groups.stream().flatMap(List::stream).collect(Collectors.toList());
        assert allGrouped.size() == strs.length :
            "Expected " + strs.length + " strings in groups but got " + allGrouped.size();
    }

    @Provide
    Arbitrary<String[]> stringArrays() {
        return Arbitraries.strings().withCharRange('a', 'z').ofMinLength(1).ofMaxLength(5)
            .array(String[].class).ofMinSize(1).ofMaxSize(20);
    }

    private String sortString(String s) {
        char[] chars = s.toCharArray();
        Arrays.sort(chars);
        return new String(chars);
    }

    // =========================================================================
    // Property 10: Coin Change matches reference solution
    // Validates: Requirements 1.10
    // =========================================================================

    @Property(tries = 100)
    @Tag("interview-prep-algorithms")
    @Tag("Property-10-Coin-Change-matches-reference-solution")
    void coinChangeMatchesReference(@ForAll("coinChangeInputs") CoinChangeInput input) {
        int mainResult = Main.coinChange(input.coins, input.amount);
        int refResult = coinChangeRef(input.coins, input.amount, new HashMap<>());

        assert mainResult == refResult :
            "coinChange returned " + mainResult + " but reference returned " + refResult +
            " for coins=" + Arrays.toString(input.coins) + ", amount=" + input.amount;
    }

    @Provide
    Arbitrary<CoinChangeInput> coinChangeInputs() {
        return Arbitraries.randomValue(random -> {
            int numCoins = 1 + random.nextInt(5); // 1 to 5 coins
            int[] coins = new int[numCoins];
            Set<Integer> usedCoins = new HashSet<>();
            for (int i = 0; i < numCoins; i++) {
                int coin;
                do {
                    coin = 1 + random.nextInt(20); // coin values 1-20
                } while (usedCoins.contains(coin));
                usedCoins.add(coin);
                coins[i] = coin;
            }
            int amount = random.nextInt(51); // amount 0-50
            return new CoinChangeInput(coins, amount);
        });
    }

    static class CoinChangeInput {
        int[] coins;
        int amount;
        CoinChangeInput(int[] coins, int amount) {
            this.coins = coins;
            this.amount = amount;
        }
        @Override
        public String toString() {
            return "CoinChangeInput{coins=" + Arrays.toString(coins) + ", amount=" + amount + "}";
        }
    }

    private int coinChangeRef(int[] coins, int amount, Map<Integer, Integer> memo) {
        if (amount == 0) return 0;
        if (amount < 0) return -1;
        if (memo.containsKey(amount)) return memo.get(amount);

        int minCoins = Integer.MAX_VALUE;
        for (int coin : coins) {
            int sub = coinChangeRef(coins, amount - coin, memo);
            if (sub >= 0 && sub < minCoins) {
                minCoins = sub + 1;
            }
        }

        int result = (minCoins == Integer.MAX_VALUE) ? -1 : minCoins;
        memo.put(amount, result);
        return result;
    }

    // =========================================================================
    // Property 11: Climbing Stairs equals Fibonacci
    // Validates: Requirements 1.11
    // =========================================================================

    @Property(tries = 100)
    @Tag("interview-prep-algorithms")
    @Tag("Property-11-Climbing-Stairs-equals-Fibonacci")
    void climbStairsEqualsFibonacci(@ForAll @IntRange(min = 1, max = 30) int n) {
        int climbResult = Main.climbStairs(n);
        int fibResult = fibonacci(n + 1);

        assert climbResult == fibResult :
            "climbStairs(" + n + ") = " + climbResult + " but fib(" + (n + 1) + ") = " + fibResult;
    }

    private int fibonacci(int n) {
        if (n <= 1) return 1;
        if (n == 2) return 1;
        int prev2 = 1;
        int prev1 = 1;
        for (int i = 3; i <= n; i++) {
            int current = prev1 + prev2;
            prev2 = prev1;
            prev1 = current;
        }
        return prev1;
    }

    // =========================================================================
    // Property 12: Container With Most Water matches brute force
    // Validates: Requirements 1.12
    // =========================================================================

    @Property(tries = 100)
    @Tag("interview-prep-algorithms")
    @Tag("Property-12-Container-With-Most-Water-matches-brute-force")
    void maxAreaMatchesBruteForce(@ForAll("heightArrays") int[] height) {
        int mainResult = Main.maxArea(height);
        int bruteResult = bruteForceMaxArea(height);

        assert mainResult == bruteResult :
            "maxArea returned " + mainResult + " but brute force returned " + bruteResult;
    }

    @Provide
    Arbitrary<int[]> heightArrays() {
        return Arbitraries.integers().between(1, 100)
            .array(int[].class).ofMinSize(2).ofMaxSize(30);
    }

    private int bruteForceMaxArea(int[] height) {
        int max = 0;
        for (int i = 0; i < height.length; i++) {
            for (int j = i + 1; j < height.length; j++) {
                int area = (j - i) * Math.min(height[i], height[j]);
                if (area > max) {
                    max = area;
                }
            }
        }
        return max;
    }

    // =========================================================================
    // Property 13: Word Search planted word detection
    // Validates: Requirements 1.13
    // =========================================================================

    @Property(tries = 100)
    @Tag("interview-prep-algorithms")
    @Tag("Property-13-Word-Search-planted-word-detection")
    void wordSearchFindsPlantedWord(@ForAll("plantedWordBoards") PlantedBoard board) {
        boolean result = Main.wordSearch(board.grid, board.word);

        assert result :
            "wordSearch failed to find planted word '" + board.word + "' in grid";
    }

    @Provide
    Arbitrary<PlantedBoard> plantedWordBoards() {
        return Arbitraries.randomValue(random -> {
            int rows = 3 + random.nextInt(5); // 3 to 7
            int cols = 3 + random.nextInt(5); // 3 to 7
            int wordLen = 2 + random.nextInt(Math.min(4, rows * cols - 1)); // 2 to 5

            char[][] grid = new char[rows][cols];
            // Fill with random lowercase letters
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    grid[i][j] = (char) ('A' + random.nextInt(26));
                }
            }

            // Plant a word along a valid path
            StringBuilder word = new StringBuilder();
            boolean[][] used = new boolean[rows][cols];
            int startRow = random.nextInt(rows);
            int startCol = random.nextInt(cols);

            int curRow = startRow;
            int curCol = startCol;
            used[curRow][curCol] = true;
            char firstChar = (char) ('A' + random.nextInt(26));
            grid[curRow][curCol] = firstChar;
            word.append(firstChar);

            int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

            for (int step = 1; step < wordLen; step++) {
                // Find valid neighbors
                List<int[]> validNeighbors = new ArrayList<>();
                for (int[] dir : directions) {
                    int nr = curRow + dir[0];
                    int nc = curCol + dir[1];
                    if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && !used[nr][nc]) {
                        validNeighbors.add(new int[]{nr, nc});
                    }
                }

                if (validNeighbors.isEmpty()) {
                    break; // Can't extend further
                }

                int[] next = validNeighbors.get(random.nextInt(validNeighbors.size()));
                curRow = next[0];
                curCol = next[1];
                used[curRow][curCol] = true;
                char nextChar = (char) ('A' + random.nextInt(26));
                grid[curRow][curCol] = nextChar;
                word.append(nextChar);
            }

            return new PlantedBoard(grid, word.toString());
        });
    }

    static class PlantedBoard {
        char[][] grid;
        String word;
        PlantedBoard(char[][] grid, String word) {
            this.grid = grid;
            this.word = word;
        }
        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("PlantedBoard{word='").append(word).append("', grid=\n");
            for (char[] row : grid) {
                sb.append("  ").append(Arrays.toString(row)).append("\n");
            }
            sb.append("}");
            return sb.toString();
        }
    }

    // =========================================================================
    // Property 15: LRU Cache Get Correctness
    // Validates: Requirements 1.2, 1.3
    // =========================================================================

    @Property(tries = 100)
    @Tag("additional-amazon-algorithms")
    @Tag("Property-15-LRU-Cache-Get-Correctness")
    void lruCacheGetCorrectness(@ForAll("lruCacheOperationSequences") LRUCacheTestInput input) {
        // Create the LRU Cache under test
        Main main = new Main();
        Main.LRUCache cache = main.new LRUCache(input.capacity);

        // Create a reference implementation using LinkedHashMap with removeEldestEntry
        final int cap = input.capacity;
        LinkedHashMap<Integer, Integer> reference = new LinkedHashMap<Integer, Integer>(cap, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<Integer, Integer> eldest) {
                return size() > cap;
            }
        };

        // Replay operations and verify get results
        for (int[] op : input.operations) {
            if (op[0] == 0) {
                // put operation: op[1] = key, op[2] = value
                cache.put(op[1], op[2]);
                reference.put(op[1], op[2]);
            } else {
                // get operation: op[1] = key
                int actual = cache.get(op[1]);
                Integer refValue = reference.get(op[1]);
                int expected = (refValue == null) ? -1 : refValue;

                assert actual == expected :
                    "get(" + op[1] + ") returned " + actual + " but expected " + expected +
                    " (capacity=" + input.capacity + ")";
            }
        }
    }

    @Provide
    Arbitrary<LRUCacheTestInput> lruCacheOperationSequences() {
        return Arbitraries.integers().between(1, 20).flatMap(capacity ->
            Arbitraries.integers().between(5, 50).flatMap(numOps ->
                Arbitraries.randomValue(random -> {
                    int[][] operations = new int[numOps][];
                    for (int i = 0; i < numOps; i++) {
                        int opType = random.nextInt(2); // 0 = put, 1 = get
                        int key = random.nextInt(51); // keys 0-50
                        if (opType == 0) {
                            int value = random.nextInt(1000); // values 0-999
                            operations[i] = new int[]{0, key, value};
                        } else {
                            operations[i] = new int[]{1, key, 0};
                        }
                    }
                    return new LRUCacheTestInput(capacity, operations);
                })
            )
        );
    }

    static class LRUCacheTestInput {
        int capacity;
        int[][] operations;

        LRUCacheTestInput(int capacity, int[][] operations) {
            this.capacity = capacity;
            this.operations = operations;
        }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("LRUCacheTestInput{capacity=").append(capacity).append(", ops=[");
            for (int i = 0; i < Math.min(operations.length, 10); i++) {
                if (i > 0) sb.append(", ");
                if (operations[i][0] == 0) {
                    sb.append("put(").append(operations[i][1]).append(",").append(operations[i][2]).append(")");
                } else {
                    sb.append("get(").append(operations[i][1]).append(")");
                }
            }
            if (operations.length > 10) sb.append(", ...(").append(operations.length - 10).append(" more)");
            sb.append("]}");
            return sb.toString();
        }
    }

    // =========================================================================
    // Property 15: LRU Cache Eviction Policy
    // Validates: Requirements 1.4, 1.5
    // =========================================================================

    @Property(tries = 100)
    @Tag("additional-amazon-algorithms")
    @Tag("Property-2-LRU-Cache-Eviction-Policy")
    void lruCacheEvictionPolicy(@ForAll("evictionOperationSequences") LRUEvictionInput input) {
        // Create the LRU Cache under test
        Main main = new Main();
        Main.LRUCache cache = main.new LRUCache(input.capacity);

        // Create a reference implementation using LinkedHashMap with accessOrder=true
        final int cap = input.capacity;
        LinkedHashMap<Integer, Integer> reference = new LinkedHashMap<Integer, Integer>(cap, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<Integer, Integer> eldest) {
                return size() > cap;
            }
        };

        // Replay operations on both implementations
        for (int[] op : input.operations) {
            if (op[0] == 0) {
                // get operation
                int key = op[1];
                int cacheResult = cache.get(key);
                Integer refResult = reference.get(key);
                int expectedResult = (refResult == null) ? -1 : refResult;

                assert cacheResult == expectedResult :
                    "After get(" + key + "): cache returned " + cacheResult +
                    " but reference returned " + expectedResult;
            } else {
                // put operation
                int key = op[1];
                int value = op[2];
                cache.put(key, value);
                reference.put(key, value);
            }
        }

        // After all operations, verify both have the same keys
        for (int[] op : input.operations) {
            if (op[0] == 1) {
                int key = op[1];
                int cacheResult = cache.get(key);
                Integer refResult = reference.get(key);
                int expectedResult = (refResult == null) ? -1 : refResult;

                assert cacheResult == expectedResult :
                    "Final verification - get(" + key + "): cache returned " + cacheResult +
                    " but reference returned " + expectedResult;
            }
        }
    }

    @Provide
    Arbitrary<LRUEvictionInput> evictionOperationSequences() {
        return Arbitraries.integers().between(1, 10).flatMap(capacity -> {
            // Generate operations that force evictions: use more unique keys than capacity
            int maxKey = capacity + 5; // Ensure more unique keys than capacity to force evictions
            return Arbitraries.randomValue(random -> {
                int numOps = 10 + random.nextInt(41); // 10 to 50 operations
                List<int[]> operations = new ArrayList<>();

                for (int i = 0; i < numOps; i++) {
                    if (random.nextInt(3) == 0 && !operations.isEmpty()) {
                        // 1/3 chance of get operation
                        int key = random.nextInt(maxKey);
                        operations.add(new int[]{0, key, 0}); // op=0 means get
                    } else {
                        // 2/3 chance of put operation
                        int key = random.nextInt(maxKey);
                        int value = random.nextInt(100);
                        operations.add(new int[]{1, key, value}); // op=1 means put
                    }
                }

                return new LRUEvictionInput(capacity, operations.toArray(new int[0][]));
            });
        });
    }

    static class LRUEvictionInput {
        int capacity;
        int[][] operations;
        LRUEvictionInput(int capacity, int[][] operations) {
            this.capacity = capacity;
            this.operations = operations;
        }
        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("LRUEvictionInput{capacity=").append(capacity).append(", ops=[");
            for (int i = 0; i < Math.min(operations.length, 10); i++) {
                if (i > 0) sb.append(", ");
                if (operations[i][0] == 0) {
                    sb.append("get(").append(operations[i][1]).append(")");
                } else {
                    sb.append("put(").append(operations[i][1]).append(",").append(operations[i][2]).append(")");
                }
            }
            if (operations.length > 10) sb.append(", ...(").append(operations.length - 10).append(" more)");
            sb.append("]}");
            return sb.toString();
        }
    }

    // =========================================================================
    // Property 14: Rotate Array round-trip
    // Validates: Requirements 1.14
    // =========================================================================

    @Property(tries = 100)
    @Tag("interview-prep-algorithms")
    @Tag("Property-14-Rotate-Array-round-trip")
    void rotateArrayRoundTrip(@ForAll("rotateInputs") RotateInput input) {
        int[] arr = input.nums.clone();
        int n = arr.length;
        int k = input.k;

        // First rotation by k
        Main.rotateArray(arr, k);
        // Second rotation by (n - k % n)
        int secondRotation = n - (k % n);
        Main.rotateArray(arr, secondRotation);

        assert Arrays.equals(arr, input.nums) :
            "Rotating by " + k + " then by " + secondRotation + " did not produce original. " +
            "Original: " + Arrays.toString(input.nums) + ", Got: " + Arrays.toString(arr);
    }

    @Provide
    Arbitrary<RotateInput> rotateInputs() {
        return Arbitraries.integers().between(1, 50).flatMap(size ->
            Arbitraries.integers().between(0, 100).flatMap(k ->
                Arbitraries.integers().between(-100, 100)
                    .array(int[].class).ofSize(size)
                    .map(nums -> new RotateInput(nums, k))
            )
        );
    }

    static class RotateInput {
        int[] nums;
        int k;
        RotateInput(int[] nums, int k) {
            this.nums = nums;
            this.k = k;
        }
        @Override
        public String toString() {
            return "RotateInput{nums=" + Arrays.toString(nums) + ", k=" + k + "}";
        }
    }

    // =========================================================================
    // Property 5: Longest Palindromic Substring Correctness
    // Validates: Requirements 4.1, 4.4
    // =========================================================================

    @Property(tries = 100)
    @Tag("additional-amazon-algorithms")
    @Tag("Property-5-Longest-Palindromic-Substring-Correctness")
    void longestPalindromicSubstringCorrectness(@ForAll("palindromeStrings") String s) {
        String result = Main.longestPalindrome(s);

        // (1) Result is a substring of the input
        assert s.contains(result) :
            "Result \"" + result + "\" is not a substring of input \"" + s + "\"";

        // (2) Result is a palindrome
        assert isPalindrome(result) :
            "Result \"" + result + "\" is not a palindrome for input \"" + s + "\"";

        // (3) Result has length >= any other palindromic substring (naive O(n³) check)
        int longestPalindromeLength = naiveLongestPalindromeLength(s);
        assert result.length() >= longestPalindromeLength :
            "Result \"" + result + "\" has length " + result.length() +
            " but longest palindromic substring has length " + longestPalindromeLength +
            " for input \"" + s + "\"";
    }

    @Provide
    Arbitrary<String> palindromeStrings() {
        return Arbitraries.strings().withCharRange('a', 'z').ofMinLength(1).ofMaxLength(50);
    }

    private boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left = left + 1;
            right = right - 1;
        }
        return true;
    }

    private int naiveLongestPalindromeLength(String s) {
        int maxLen = 0;
        for (int i = 0; i < s.length(); i++) {
            for (int j = i + 1; j <= s.length(); j++) {
                String sub = s.substring(i, j);
                if (isPalindrome(sub) && sub.length() > maxLen) {
                    maxLen = sub.length();
                }
            }
        }
        return maxLen;
    }

    // =========================================================================
    // Property 7: Permutations Completeness
    // Validates: Requirements 5.2, 5.4
    // =========================================================================

    @Property(tries = 100)
    @Tag("additional-amazon-algorithms")
    @Tag("Property-7-Permutations-Completeness")
    void permutationsCompleteness(@ForAll("distinctIntArraysForPermutations") int[] nums) {
        List<List<Integer>> result = Main.permute(nums);

        int n = nums.length;
        int expectedCount = factorial(n);

        // (1) Verify count equals n!
        assert result.size() == expectedCount :
            "permute returned " + result.size() + " permutations but expected " + expectedCount +
            " (n!=" + expectedCount + ") for input " + Arrays.toString(nums);

        // Build sorted input elements for comparison
        List<Integer> sortedInput = new ArrayList<>();
        for (int num : nums) {
            sortedInput.add(num);
        }
        Collections.sort(sortedInput);

        // (2) Each permutation contains exactly the same elements as the input
        for (int i = 0; i < result.size(); i++) {
            List<Integer> perm = result.get(i);
            assert perm.size() == n :
                "Permutation at index " + i + " has size " + perm.size() + " but expected " + n;

            List<Integer> sortedPerm = new ArrayList<>(perm);
            Collections.sort(sortedPerm);
            assert sortedPerm.equals(sortedInput) :
                "Permutation " + perm + " does not contain the same elements as input " +
                Arrays.toString(nums);
        }

        // (3) No two permutations are identical as sequences
        Set<List<Integer>> uniquePermutations = new HashSet<>(result);
        assert uniquePermutations.size() == result.size() :
            "Found duplicate permutations: " + result.size() + " total but only " +
            uniquePermutations.size() + " unique for input " + Arrays.toString(nums);
    }

    @Provide
    Arbitrary<int[]> distinctIntArraysForPermutations() {
        return Arbitraries.integers().between(0, 6).flatMap(length ->
            Arbitraries.randomValue(random -> {
                // Generate distinct integers in range -50 to 50
                Set<Integer> chosen = new HashSet<>();
                while (chosen.size() < length) {
                    chosen.add(random.nextInt(101) - 50); // -50 to 50
                }
                int[] arr = new int[length];
                int idx = 0;
                for (int val : chosen) {
                    arr[idx] = val;
                    idx = idx + 1;
                }
                return arr;
            })
        );
    }

    private int factorial(int n) {
        int result = 1;
        for (int i = 2; i <= n; i++) {
            result = result * i;
        }
        return result;
    }

    // =========================================================================
    // Property 8: Longest Common Subsequence Correctness
    // Validates: Requirements 6.1
    // =========================================================================

    @Property(tries = 100)
    @Tag("interview-prep-algorithms")
    @Tag("Property-8-Longest-Common-Subsequence-Correctness")
    void longestCommonSubsequenceCorrectness(
            @ForAll("lcsStrings") String text1,
            @ForAll("lcsStrings") String text2) {

        int mainResult = Main.longestCommonSubsequence(text1, text2);
        int refResult = naiveLCS(text1, text2);

        // Verify result matches naive recursive LCS reference
        assert mainResult == refResult :
            "longestCommonSubsequence returned " + mainResult + " but reference returned " + refResult +
            " for text1=\"" + text1 + "\", text2=\"" + text2 + "\"";

        // Verify result is between 0 and min(len1, len2) inclusive
        int minLen = Math.min(text1.length(), text2.length());
        assert mainResult >= 0 :
            "longestCommonSubsequence returned negative value " + mainResult;
        assert mainResult <= minLen :
            "longestCommonSubsequence returned " + mainResult + " which exceeds min(len1, len2) = " + minLen;
    }

    @Provide
    Arbitrary<String> lcsStrings() {
        return Arbitraries.strings().withCharRange('a', 'z').ofMinLength(0).ofMaxLength(20);
    }

    /**
     * Naive recursive LCS with memoization for performance.
     */
    private int naiveLCS(String text1, String text2) {
        if (text1 == null || text2 == null || text1.isEmpty() || text2.isEmpty()) {
            return 0;
        }
        Map<Long, Integer> memo = new HashMap<>();
        return naiveLCSHelper(text1, text2, text1.length(), text2.length(), memo);
    }

    private int naiveLCSHelper(String text1, String text2, int i, int j, Map<Long, Integer> memo) {
        if (i == 0 || j == 0) {
            return 0;
        }

        long key = (long) i * 10000 + j;
        if (memo.containsKey(key)) {
            return memo.get(key);
        }

        int result;
        if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
            result = 1 + naiveLCSHelper(text1, text2, i - 1, j - 1, memo);
        } else {
            result = Math.max(
                naiveLCSHelper(text1, text2, i - 1, j, memo),
                naiveLCSHelper(text1, text2, i, j - 1, memo)
            );
        }

        memo.put(key, result);
        return result;
    }

    // =========================================================================
    // Property 6: Subsets Completeness
    // Validates: Requirements 5.1, 5.3
    // =========================================================================

    @Property(tries = 100)
    @Tag("additional-amazon-algorithms")
    @Tag("Property-6-Subsets-Completeness")
    void subsetsCompleteness(@ForAll("distinctIntArrays") int[] nums) {
        List<List<Integer>> result = Main.subsets(nums);
        int n = nums.length;

        // (1) Verify count equals 2^n
        int expectedCount = 1 << n; // 2^n
        assert result.size() == expectedCount :
            "subsets returned " + result.size() + " subsets but expected " + expectedCount +
            " for input of length " + n;

        // Build a set of input elements for validation
        Set<Integer> inputElements = new HashSet<>();
        for (int num : nums) {
            inputElements.add(num);
        }

        // (2) Each subset contains only elements from the input without duplicates
        for (List<Integer> subset : result) {
            Set<Integer> seen = new HashSet<>();
            for (int elem : subset) {
                assert inputElements.contains(elem) :
                    "Subset " + subset + " contains element " + elem +
                    " which is not in input " + Arrays.toString(nums);
                assert !seen.contains(elem) :
                    "Subset " + subset + " contains duplicate element " + elem;
                seen.add(elem);
            }
        }

        // (3) No two subsets are identical when compared as sets
        Set<Set<Integer>> uniqueSubsets = new HashSet<>();
        for (List<Integer> subset : result) {
            Set<Integer> subsetAsSet = new HashSet<>(subset);
            assert !uniqueSubsets.contains(subsetAsSet) :
                "Duplicate subset found: " + subset + " for input " + Arrays.toString(nums);
            uniqueSubsets.add(subsetAsSet);
        }
    }

    @Provide
    Arbitrary<int[]> distinctIntArrays() {
        return Arbitraries.integers().between(0, 8).flatMap(length -> {
            if (length == 0) {
                return Arbitraries.just(new int[0]);
            }
            return Arbitraries.integers().between(-50, 50)
                .set().ofSize(length)
                .map(set -> set.stream().mapToInt(Integer::intValue).toArray());
        });
    }

    // =========================================================================
    // Property 9: Sliding Window Maximum Correctness
    // Validates: Requirements 7.1, 7.4
    // =========================================================================

    @Property(tries = 100)
    @Tag("additional-amazon-algorithms")
    @Tag("Property-9-Sliding-Window-Maximum-Correctness")
    void slidingWindowMaximumCorrectness(@ForAll("slidingWindowInputs") SlidingWindowInput input) {

        int[] result = Main.maxSlidingWindow(input.nums, input.k);

        int n = input.nums.length;
        int expectedLength = n - input.k + 1;

        // Verify result length is (n - k + 1)
        assert result.length == expectedLength :
            "maxSlidingWindow returned array of length " + result.length +
            " but expected " + expectedLength +
            " for n=" + n + ", k=" + input.k;

        // Verify each element equals the max in its window (naive O(n*k) reference)
        for (int i = 0; i < expectedLength; i++) {
            int windowMax = naiveWindowMax(input.nums, i, input.k);
            assert result[i] == windowMax :
                "maxSlidingWindow[" + i + "] = " + result[i] +
                " but expected window max = " + windowMax +
                " for nums=" + Arrays.toString(input.nums) + ", k=" + input.k;
        }
    }

    @Provide
    Arbitrary<SlidingWindowInput> slidingWindowInputs() {
        return Arbitraries.integers().between(1, 50).flatMap(n ->
            Arbitraries.integers().between(1, n).flatMap(k ->
                Arbitraries.integers().between(-100, 100)
                    .array(int[].class).ofSize(n)
                    .map(nums -> new SlidingWindowInput(nums, k))
            )
        );
    }

    static class SlidingWindowInput {
        int[] nums;
        int k;

        SlidingWindowInput(int[] nums, int k) {
            this.nums = nums;
            this.k = k;
        }

        @Override
        public String toString() {
            return "SlidingWindowInput{nums=" + Arrays.toString(nums) + ", k=" + k + "}";
        }
    }

    /**
     * Naive O(n*k) reference: iterate each window and find the max.
     */
    private int naiveWindowMax(int[] nums, int windowStart, int k) {
        int max = nums[windowStart];
        for (int i = windowStart + 1; i < windowStart + k; i++) {
            if (nums[i] > max) {
                max = nums[i];
            }
        }
        return max;
    }

    // =========================================================================
    // Property 10: Serialize/Deserialize Binary Tree Round Trip
    // Validates: Requirements 8.5
    // =========================================================================

    @Property(tries = 100)
    @Tag("additional-amazon-algorithms")
    @Tag("Property-10-Serialize-Deserialize-Round-Trip")
    void serializeDeserializeRoundTrip(@ForAll("randomBinaryTrees") TreeNode root) {
        String serialized = Main.serialize(root);
        TreeNode deserialized = Main.deserialize(serialized);

        assert treesAreEqual(root, deserialized) :
            "deserialize(serialize(tree)) did not produce a structurally identical tree. " +
            "Serialized form: \"" + serialized + "\"";
    }

    @Provide
    Arbitrary<TreeNode> randomBinaryTrees() {
        return Arbitraries.integers().between(0, 5).flatMap(maxDepth ->
            Arbitraries.randomValue(random -> buildRandomBinaryTree(maxDepth, random))
        );
    }

    private TreeNode buildRandomBinaryTree(int maxDepth, Random random) {
        if (maxDepth == 0) {
            // At depth 0, 50% chance of a leaf node, 50% chance of null
            if (random.nextBoolean()) {
                return new TreeNode(random.nextInt(201) - 100); // -100 to 100
            }
            return null;
        }

        // 20% chance of null at any level to create varied structures
        if (random.nextInt(5) == 0) {
            return null;
        }

        TreeNode node = new TreeNode(random.nextInt(201) - 100); // -100 to 100
        node.left = buildRandomBinaryTree(maxDepth - 1, random);
        node.right = buildRandomBinaryTree(maxDepth - 1, random);
        return node;
    }

    private boolean treesAreEqual(TreeNode t1, TreeNode t2) {
        if (t1 == null && t2 == null) return true;
        if (t1 == null || t2 == null) return false;
        if (t1.val != t2.val) return false;
        return treesAreEqual(t1.left, t2.left) && treesAreEqual(t1.right, t2.right);
    }
}
