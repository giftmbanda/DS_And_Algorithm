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
}
