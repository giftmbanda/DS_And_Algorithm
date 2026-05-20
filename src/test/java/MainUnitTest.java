import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.Tag;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for all 14 new interview prep algorithms.
 * Tests correctness with documented examples, compilation, style compliance,
 * and structural requirements.
 *
 * Validates: Requirements 1.15, 1.16, 1.17, 2.1, 3.1, 3.2, 3.3, 4.1, 4.2, 4.5, 4.6
 */
public class MainUnitTest {

    // =========================================================================
    // SECTION 1: Example-based correctness tests for each new algorithm
    // =========================================================================

    @Test
    @DisplayName("DFS: visits all 4 nodes in graph {0:[1,2], 1:[0,3], 2:[0], 3:[1]}")
    void testDfsVisitsAllNodes() {
        Map<Integer, List<Integer>> graph = new HashMap<>();
        graph.put(0, Arrays.asList(1, 2));
        graph.put(1, Arrays.asList(0, 3));
        graph.put(2, Arrays.asList(0));
        graph.put(3, Arrays.asList(1));

        Set<Integer> visited = new HashSet<>();
        Main.dfs(graph, 0, visited);

        assertEquals(4, visited.size());
        assertTrue(visited.contains(0));
        assertTrue(visited.contains(1));
        assertTrue(visited.contains(2));
        assertTrue(visited.contains(3));
    }

    @Test
    @DisplayName("numIslands: 4x5 grid returns 3")
    void testNumIslands() {
        char[][] grid = {
            {'1', '1', '0', '0', '0'},
            {'1', '1', '0', '0', '0'},
            {'0', '0', '1', '0', '0'},
            {'0', '0', '0', '1', '1'}
        };

        assertEquals(3, Main.numIslands(grid));
    }

    @Test
    @DisplayName("maxSubArray: [-2,1,-3,4,-1,2,1,-5,4] returns 6")
    void testMaxSubArray() {
        int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        assertEquals(6, Main.maxSubArray(nums));
    }

    @Test
    @DisplayName("mergeSort: [5,2,8,1,9] returns [1,2,5,8,9]")
    void testMergeSort() {
        int[] input = {5, 2, 8, 1, 9};
        int[] expected = {1, 2, 5, 8, 9};
        assertArrayEquals(expected, Main.mergeSort(input));
    }

    @Test
    @DisplayName("productExceptSelf: [1,2,3,4] returns [24,12,8,6]")
    void testProductExceptSelf() {
        int[] input = {1, 2, 3, 4};
        int[] expected = {24, 12, 8, 6};
        assertArrayEquals(expected, Main.productExceptSelf(input));
    }

    @Test
    @DisplayName("reverseLinkedList: 1->2->3->4->5 returns 5->4->3->2->1")
    void testReverseLinkedList() {
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);

        ListNode reversed = Main.reverseLinkedList(head);

        assertEquals(5, reversed.val);
        assertEquals(4, reversed.next.val);
        assertEquals(3, reversed.next.next.val);
        assertEquals(2, reversed.next.next.next.val);
        assertEquals(1, reversed.next.next.next.next.val);
        assertNull(reversed.next.next.next.next.next);
    }

    @Test
    @DisplayName("levelOrder: tree [3,9,20,null,null,15,7] returns [[3],[9,20],[15,7]]")
    void testLevelOrder() {
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(9);
        root.right = new TreeNode(20);
        root.right.left = new TreeNode(15);
        root.right.right = new TreeNode(7);

        List<List<Integer>> result = Main.levelOrder(root);

        assertEquals(3, result.size());
        assertEquals(Arrays.asList(3), result.get(0));
        assertEquals(Arrays.asList(9, 20), result.get(1));
        assertEquals(Arrays.asList(15, 7), result.get(2));
    }

    @Test
    @DisplayName("topKFrequent: [1,1,1,2,2,3], k=2 contains 1 and 2")
    void testTopKFrequent() {
        int[] nums = {1, 1, 1, 2, 2, 3};
        int[] result = Main.topKFrequent(nums, 2);

        assertEquals(2, result.length);
        Set<Integer> resultSet = new HashSet<>();
        for (int val : result) {
            resultSet.add(val);
        }
        assertTrue(resultSet.contains(1));
        assertTrue(resultSet.contains(2));
    }

    @Test
    @DisplayName("groupAnagrams: [eat,tea,tan,ate,nat,bat] returns 3 groups")
    void testGroupAnagrams() {
        String[] strs = {"eat", "tea", "tan", "ate", "nat", "bat"};
        List<List<String>> result = Main.groupAnagrams(strs);

        assertEquals(3, result.size());

        // Verify total elements
        int totalElements = 0;
        for (List<String> group : result) {
            totalElements = totalElements + group.size();
        }
        assertEquals(6, totalElements);
    }

    @Test
    @DisplayName("coinChange: coins=[1,5,10], amount=12 returns 3")
    void testCoinChange() {
        int[] coins = {1, 5, 10};
        assertEquals(3, Main.coinChange(coins, 12));
    }

    @Test
    @DisplayName("climbStairs: n=5 returns 8")
    void testClimbStairs() {
        assertEquals(8, Main.climbStairs(5));
    }

    @Test
    @DisplayName("maxArea: [1,8,6,2,5,4,8,3,7] returns 49")
    void testMaxArea() {
        int[] height = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        assertEquals(49, Main.maxArea(height));
    }

    @Test
    @DisplayName("wordSearch: board with 'ABCCED' returns true")
    void testWordSearch() {
        char[][] board = {
            {'A', 'B', 'C', 'E'},
            {'S', 'F', 'C', 'S'},
            {'A', 'D', 'E', 'E'}
        };
        assertTrue(Main.wordSearch(board, "ABCCED"));
    }

    @Test
    @DisplayName("rotateArray: [1,2,3,4,5,6,7], k=3 returns [5,6,7,1,2,3,4]")
    void testRotateArray() {
        int[] nums = {1, 2, 3, 4, 5, 6, 7};
        Main.rotateArray(nums, 3);
        int[] expected = {5, 6, 7, 1, 2, 3, 4};
        assertArrayEquals(expected, nums);
    }

    // =========================================================================
    // SECTION 1b: Longest Palindromic Substring unit tests
    // =========================================================================

    @Test
    @Tag("additional-amazon-algorithms")
    @DisplayName("longestPalindrome: 'babad' returns 'bab'")
    void testLongestPalindromeBabad() {
        assertEquals("bab", Main.longestPalindrome("babad"));
    }

    @Test
    @Tag("additional-amazon-algorithms")
    @DisplayName("longestPalindrome: 'cbbd' returns 'bb' (even-length)")
    void testLongestPalindromeCbbd() {
        assertEquals("bb", Main.longestPalindrome("cbbd"));
    }

    @Test
    @Tag("additional-amazon-algorithms")
    @DisplayName("longestPalindrome: empty string returns ''")
    void testLongestPalindromeEmpty() {
        assertEquals("", Main.longestPalindrome(""));
    }

    @Test
    @Tag("additional-amazon-algorithms")
    @DisplayName("longestPalindrome: null returns ''")
    void testLongestPalindromeNull() {
        assertEquals("", Main.longestPalindrome(null));
    }

    @Test
    @Tag("additional-amazon-algorithms")
    @DisplayName("longestPalindrome: single char 'a' returns 'a'")
    void testLongestPalindromeSingleChar() {
        assertEquals("a", Main.longestPalindrome("a"));
    }

    @Test
    @Tag("additional-amazon-algorithms")
    @DisplayName("longestPalindrome: all same 'aaaa' returns 'aaaa'")
    void testLongestPalindromeAllSame() {
        assertEquals("aaaa", Main.longestPalindrome("aaaa"));
    }

    // =========================================================================
    // SECTION 1c: Subsets unit tests
    // =========================================================================

    @Test
    @Tag("additional-amazon-algorithms")
    @DisplayName("subsets: [1,2,3] returns 8 subsets containing [] and [1,2,3]")
    void testSubsetsThreeElements() {
        List<List<Integer>> result = Main.subsets(new int[]{1, 2, 3});
        assertEquals(8, result.size());
        assertTrue(result.contains(Collections.emptyList()));
        assertTrue(result.contains(Arrays.asList(1, 2, 3)));
    }

    @Test
    @Tag("additional-amazon-algorithms")
    @DisplayName("subsets: [] returns [[]]")
    void testSubsetsEmpty() {
        List<List<Integer>> result = Main.subsets(new int[]{});
        assertEquals(1, result.size());
        assertTrue(result.contains(Collections.emptyList()));
    }

    @Test
    @Tag("additional-amazon-algorithms")
    @DisplayName("subsets: null returns []")
    void testSubsetsNull() {
        List<List<Integer>> result = Main.subsets(null);
        assertTrue(result.isEmpty());
    }

    @Test
    @Tag("additional-amazon-algorithms")
    @DisplayName("subsets: [1] returns [[], [1]]")
    void testSubsetsSingleElement() {
        List<List<Integer>> result = Main.subsets(new int[]{1});
        assertEquals(2, result.size());
        assertTrue(result.contains(Collections.emptyList()));
        assertTrue(result.contains(Arrays.asList(1)));
    }

    // =========================================================================
    // SECTION 1d: Permutations unit tests
    // =========================================================================

    @Test
    @Tag("additional-amazon-algorithms")
    @DisplayName("permute: [1,2,3] returns 6 permutations containing [1,2,3] and [3,2,1]")
    void testPermuteThreeElements() {
        List<List<Integer>> result = Main.permute(new int[]{1, 2, 3});
        assertEquals(6, result.size());
        assertTrue(result.contains(Arrays.asList(1, 2, 3)));
        assertTrue(result.contains(Arrays.asList(3, 2, 1)));
    }

    @Test
    @Tag("additional-amazon-algorithms")
    @DisplayName("permute: [] returns [[]]")
    void testPermuteEmpty() {
        List<List<Integer>> result = Main.permute(new int[]{});
        assertEquals(1, result.size());
        assertTrue(result.contains(Collections.emptyList()));
    }

    @Test
    @Tag("additional-amazon-algorithms")
    @DisplayName("permute: null returns []")
    void testPermuteNull() {
        List<List<Integer>> result = Main.permute(null);
        assertTrue(result.isEmpty());
    }

    @Test
    @Tag("additional-amazon-algorithms")
    @DisplayName("permute: [1] returns [[1]]")
    void testPermuteSingleElement() {
        List<List<Integer>> result = Main.permute(new int[]{1});
        assertEquals(1, result.size());
        assertTrue(result.contains(Arrays.asList(1)));
    }

    // =========================================================================
    // SECTION 2: Compilation test
    // =========================================================================

    @Test
    @DisplayName("Compilation: javac Main.java exits with code 0")
    void testCompilation() throws Exception {
        ProcessBuilder pb = new ProcessBuilder("javac", "Main.java");
        pb.directory(new File(System.getProperty("user.dir")));
        pb.redirectErrorStream(true);
        Process process = pb.start();
        int exitCode = process.waitFor();
        assertEquals(0, exitCode, "javac Main.java should compile without errors");
    }

    // =========================================================================
    // SECTION 3: Style compliance tests
    // =========================================================================

    private String getMainJavaSource() throws IOException {
        Path mainPath = Paths.get(System.getProperty("user.dir"), "Main.java");
        return new String(Files.readAllBytes(mainPath));
    }

    /**
     * Extracts algorithm method bodies from the source (excludes main method,
     * imports, and class declarations).
     */
    private String getAlgorithmMethodBodies() throws IOException {
        String source = getMainJavaSource();

        // Remove the main method body to avoid false positives from demo code
        int mainMethodStart = source.indexOf("public static void main(String[] args)");
        String algorithmSection;
        if (mainMethodStart >= 0) {
            algorithmSection = source.substring(0, mainMethodStart);
        } else {
            algorithmSection = source;
        }

        return algorithmSection;
    }

    @Test
    @DisplayName("Style: no compound assignment operators (+=, -=, *=, /=, %=) in algorithm methods")
    void testNoCompoundAssignmentOperators() throws IOException {
        String algorithmCode = getAlgorithmMethodBodies();

        // Match compound operators but exclude cases inside string literals or comments
        // We check for +=, -=, *=, /=, %= that are not inside strings
        assertFalse(algorithmCode.matches("(?s).*[^+\\-*/%!<>=]\\+=.*"),
            "Found += in algorithm methods");
        assertFalse(algorithmCode.matches("(?s).*[^+\\-*/%!<>=]\\-=.*"),
            "Found -= in algorithm methods");
        assertFalse(algorithmCode.matches("(?s).*[^+\\-*/%!<>=]\\*=.*"),
            "Found *= in algorithm methods");
        assertFalse(algorithmCode.matches("(?s).*[^+\\-*/%!<>=]/=.*"),
            "Found /= in algorithm methods");
        assertFalse(algorithmCode.matches("(?s).*[^+\\-*/%!<>=]%=.*"),
            "Found %= in algorithm methods");
    }

    @Test
    @DisplayName("Style: no increment/decrement operators (++, --) in algorithm methods")
    void testNoIncrementDecrementOperators() throws IOException {
        String algorithmCode = getAlgorithmMethodBodies();

        // Check for ++ and -- patterns (not inside comments or strings)
        Pattern incrementPattern = Pattern.compile("\\+\\+");
        Pattern decrementPattern = Pattern.compile("--");

        // Remove single-line comments and multi-line comments before checking
        String codeWithoutComments = algorithmCode.replaceAll("//.*", "")
            .replaceAll("/\\*[^*]*\\*+(?:[^/*][^*]*\\*+)*/", "");

        assertFalse(incrementPattern.matcher(codeWithoutComments).find(),
            "Found ++ operator in algorithm methods");
        assertFalse(decrementPattern.matcher(codeWithoutComments).find(),
            "Found -- operator in algorithm methods");
    }

    @Test
    @DisplayName("Style: no comma-separated declarations in algorithm methods")
    void testNoCommaSeparatedDeclarations() throws IOException {
        String algorithmCode = getAlgorithmMethodBodies();

        // Remove comments
        String codeWithoutComments = algorithmCode.replaceAll("//.*", "")
            .replaceAll("/\\*[^*]*\\*+(?:[^/*][^*]*\\*+)*/", "");

        // Pattern for comma-separated variable declarations like "int a = 0, b = 0"
        // Matches: type identifier = value, identifier
        Pattern commaDecl = Pattern.compile(
            "\\b(int|long|double|float|char|boolean|String)\\s+\\w+\\s*=\\s*[^,;]+,\\s*\\w+\\s*="
        );

        assertFalse(commaDecl.matcher(codeWithoutComments).find(),
            "Found comma-separated declarations in algorithm methods");
    }

    // =========================================================================
    // SECTION 4: Structural tests
    // =========================================================================

    @Test
    @DisplayName("Structure: all algorithm methods are static")
    void testAllAlgorithmMethodsAreStatic() throws IOException {
        String source = getMainJavaSource();

        // List of all 14 new algorithm method names
        String[] methodNames = {
            "dfs", "numIslands", "maxSubArray", "mergeSort", "productExceptSelf",
            "reverseLinkedList", "levelOrder", "topKFrequent", "groupAnagrams",
            "coinChange", "climbStairs", "maxArea", "wordSearch", "rotateArray"
        };

        for (String methodName : methodNames) {
            // Find the method declaration and verify it contains "static"
            Pattern methodPattern = Pattern.compile(
                "public\\s+static\\s+\\S+.*\\b" + methodName + "\\s*\\("
            );
            assertTrue(methodPattern.matcher(source).find(),
                "Method " + methodName + " should be declared as static");
        }
    }

    @Test
    @DisplayName("Structure: ListNode and TreeNode appear before Main class")
    void testHelperClassesBeforeMainClass() throws IOException {
        String source = getMainJavaSource();

        int listNodePos = source.indexOf("class ListNode");
        int treeNodePos = source.indexOf("class TreeNode");
        int mainClassPos = source.indexOf("public class Main");

        assertTrue(listNodePos >= 0, "ListNode class should exist");
        assertTrue(treeNodePos >= 0, "TreeNode class should exist");
        assertTrue(mainClassPos >= 0, "Main class should exist");
        assertTrue(listNodePos < mainClassPos,
            "ListNode should appear before Main class");
        assertTrue(treeNodePos < mainClassPos,
            "TreeNode should appear before Main class");
    }

    @Test
    @DisplayName("Structure: each method has PROBLEM, IDEA, WHY IT WORKS, EXAMPLE, TIME COMPLEXITY, SPACE COMPLEXITY")
    void testCommentBlockFormat() throws IOException {
        String source = getMainJavaSource();

        // List of all 14 new algorithm method names
        String[] methodNames = {
            "dfs", "numIslands", "maxSubArray", "mergeSort", "productExceptSelf",
            "reverseLinkedList", "levelOrder", "topKFrequent", "groupAnagrams",
            "coinChange", "climbStairs", "maxArea", "wordSearch", "rotateArray"
        };

        String[] requiredFields = {
            "PROBLEM:", "IDEA:", "WHY IT WORKS:", "EXAMPLE:", "TIME COMPLEXITY:", "SPACE COMPLEXITY:"
        };

        for (String methodName : methodNames) {
            // Find the method declaration
            int methodPos = source.indexOf(" " + methodName + "(");
            if (methodPos < 0) {
                methodPos = source.indexOf(" " + methodName + " (");
            }
            assertTrue(methodPos >= 0, "Method " + methodName + " should exist");

            // Look for the Javadoc comment block before the method (within 800 chars before)
            int searchStart = Math.max(0, methodPos - 800);
            String beforeMethod = source.substring(searchStart, methodPos);

            for (String field : requiredFields) {
                assertTrue(beforeMethod.contains(field),
                    "Method " + methodName + " should have " + field + " in its comment block");
            }
        }
    }

    // =========================================================================
    // SECTION 5: LCS, Sliding Window Maximum, Serialize/Deserialize unit tests
    // =========================================================================

    // --- Longest Common Subsequence ---

    @Test
    @Tag("additional-amazon-algorithms")
    @DisplayName("LCS: 'abcde' and 'ace' → 3")
    void testLCSClassicExample() {
        assertEquals(3, Main.longestCommonSubsequence("abcde", "ace"));
    }

    @Test
    @Tag("additional-amazon-algorithms")
    @DisplayName("LCS: empty string and 'abc' → 0")
    void testLCSEmptyString() {
        assertEquals(0, Main.longestCommonSubsequence("", "abc"));
    }

    @Test
    @Tag("additional-amazon-algorithms")
    @DisplayName("LCS: null and 'abc' → 0")
    void testLCSNullInput() {
        assertEquals(0, Main.longestCommonSubsequence(null, "abc"));
    }

    @Test
    @Tag("additional-amazon-algorithms")
    @DisplayName("LCS: 'abc' and 'abc' → 3")
    void testLCSIdenticalStrings() {
        assertEquals(3, Main.longestCommonSubsequence("abc", "abc"));
    }

    @Test
    @Tag("additional-amazon-algorithms")
    @DisplayName("LCS: 'abc' and 'xyz' → 0")
    void testLCSNoCommon() {
        assertEquals(0, Main.longestCommonSubsequence("abc", "xyz"));
    }

    // --- Sliding Window Maximum ---

    @Test
    @Tag("additional-amazon-algorithms")
    @DisplayName("maxSlidingWindow: [1,3,-1,-3,5,3,6,7], k=3 → [3,3,5,5,6,7]")
    void testMaxSlidingWindowClassic() {
        int[] nums = {1, 3, -1, -3, 5, 3, 6, 7};
        int[] expected = {3, 3, 5, 5, 6, 7};
        assertArrayEquals(expected, Main.maxSlidingWindow(nums, 3));
    }

    @Test
    @Tag("additional-amazon-algorithms")
    @DisplayName("maxSlidingWindow: [1,2,3], k=3 → [3]")
    void testMaxSlidingWindowKEqualsN() {
        int[] nums = {1, 2, 3};
        int[] expected = {3};
        assertArrayEquals(expected, Main.maxSlidingWindow(nums, 3));
    }

    @Test
    @Tag("additional-amazon-algorithms")
    @DisplayName("maxSlidingWindow: [1,2,3], k=1 → [1,2,3]")
    void testMaxSlidingWindowKEquals1() {
        int[] nums = {1, 2, 3};
        int[] expected = {1, 2, 3};
        assertArrayEquals(expected, Main.maxSlidingWindow(nums, 1));
    }

    @Test
    @Tag("additional-amazon-algorithms")
    @DisplayName("maxSlidingWindow: null, k=3 → []")
    void testMaxSlidingWindowNull() {
        assertArrayEquals(new int[]{}, Main.maxSlidingWindow(null, 3));
    }

    @Test
    @Tag("additional-amazon-algorithms")
    @DisplayName("maxSlidingWindow: [5,5,5,5], k=2 → [5,5,5]")
    void testMaxSlidingWindowAllSame() {
        int[] nums = {5, 5, 5, 5};
        int[] expected = {5, 5, 5};
        assertArrayEquals(expected, Main.maxSlidingWindow(nums, 2));
    }

    // --- Serialize / Deserialize Binary Tree ---

    @Test
    @Tag("additional-amazon-algorithms")
    @DisplayName("Serialize/Deserialize: null → 'null' → null")
    void testSerializeDeserializeNull() {
        String serialized = Main.serialize(null);
        assertEquals("null", serialized);
        TreeNode deserialized = Main.deserialize(serialized);
        assertNull(deserialized);
    }

    @Test
    @Tag("additional-amazon-algorithms")
    @DisplayName("Serialize/Deserialize: single node round trip")
    void testSerializeDeserializeSingleNode() {
        TreeNode root = new TreeNode(42);
        String serialized = Main.serialize(root);
        TreeNode deserialized = Main.deserialize(serialized);
        assertNotNull(deserialized);
        assertEquals(42, deserialized.val);
        assertNull(deserialized.left);
        assertNull(deserialized.right);
    }

    @Test
    @Tag("additional-amazon-algorithms")
    @DisplayName("Serialize/Deserialize: full tree 1→(2,3→(4,5)) round trip")
    void testSerializeDeserializeFullTree() {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.right.left = new TreeNode(4);
        root.right.right = new TreeNode(5);

        String serialized = Main.serialize(root);
        TreeNode deserialized = Main.deserialize(serialized);

        assertNotNull(deserialized);
        assertEquals(1, deserialized.val);
        assertEquals(2, deserialized.left.val);
        assertNull(deserialized.left.left);
        assertNull(deserialized.left.right);
        assertEquals(3, deserialized.right.val);
        assertEquals(4, deserialized.right.left.val);
        assertEquals(5, deserialized.right.right.val);
    }

    @Test
    @Tag("additional-amazon-algorithms")
    @DisplayName("Serialize/Deserialize: left-skewed tree 1→2→3 round trip")
    void testSerializeDeserializeLeftSkewed() {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.left.left = new TreeNode(3);

        String serialized = Main.serialize(root);
        TreeNode deserialized = Main.deserialize(serialized);

        assertNotNull(deserialized);
        assertEquals(1, deserialized.val);
        assertEquals(2, deserialized.left.val);
        assertEquals(3, deserialized.left.left.val);
        assertNull(deserialized.left.left.left);
        assertNull(deserialized.left.left.right);
        assertNull(deserialized.left.right);
        assertNull(deserialized.right);
    }

    // =========================================================================
    // SECTION 6: Structural tests (continued)
    // =========================================================================

    @Test
    @DisplayName("Structure: each main() test has separator block with 40+ '=' characters")
    void testSeparatorBlocks() throws IOException {
        String source = getMainJavaSource();

        // Find the main method
        int mainMethodStart = source.indexOf("public static void main(String[] args)");
        assertTrue(mainMethodStart >= 0, "main method should exist");

        String mainBody = source.substring(mainMethodStart);

        // Count separator blocks (lines with 40+ '=' characters)
        Pattern separatorPattern = Pattern.compile("={40,}");
        Matcher matcher = separatorPattern.matcher(mainBody);

        int separatorCount = 0;
        while (matcher.find()) {
            separatorCount = separatorCount + 1;
        }

        // Each algorithm demo should have a separator block (at least 2 lines of = per block)
        // We expect at least 14 new algorithms * 2 = 28 separator lines, but there are also
        // existing algorithms. Just verify there are enough separators.
        assertTrue(separatorCount >= 28,
            "Expected at least 28 separator lines (14 new algorithms * 2 lines each), found " + separatorCount);
    }

    // =========================================================================
    // SECTION 5: LRU Cache unit tests
    // Validates: Requirements 1.2, 1.3, 1.4, 1.5
    // =========================================================================

    @Test
    @Tag("additional-amazon-algorithms")
    @DisplayName("LRU Cache: basic get and put with eviction")
    void testLRUCacheBasicGetPut() {
        Main main = new Main();
        Main.LRUCache cache = main.new LRUCache(2);

        cache.put(1, 1);
        cache.put(2, 2);
        assertEquals(1, cache.get(1));   // returns 1, marks key 1 as recently used
        cache.put(3, 3);                 // evicts key 2 (least recently used)
        assertEquals(-1, cache.get(2));  // key 2 was evicted
    }

    @Test
    @Tag("additional-amazon-algorithms")
    @DisplayName("LRU Cache: capacity=1 evicts immediately on second put")
    void testLRUCacheCapacityOne() {
        Main main = new Main();
        Main.LRUCache cache = main.new LRUCache(1);

        cache.put(1, 1);
        cache.put(2, 2);                 // evicts key 1
        assertEquals(-1, cache.get(1));  // key 1 was evicted
        assertEquals(2, cache.get(2));   // key 2 exists
    }

    @Test
    @Tag("additional-amazon-algorithms")
    @DisplayName("LRU Cache: updating existing key overwrites value")
    void testLRUCacheUpdateExisting() {
        Main main = new Main();
        Main.LRUCache cache = main.new LRUCache(2);

        cache.put(1, 1);
        cache.put(1, 2);                 // update value for key 1
        assertEquals(2, cache.get(1));   // returns updated value
    }

    @Test
    @Tag("additional-amazon-algorithms")
    @DisplayName("LRU Cache: get on non-existent key returns -1")
    void testLRUCacheGetNonExistent() {
        Main main = new Main();
        Main.LRUCache cache = main.new LRUCache(2);

        assertEquals(-1, cache.get(99)); // key never inserted
    }

    // =========================================================================
    // SECTION 6: Trapping Rain Water unit tests
    // Validates: Requirements 2.1, 2.2
    // =========================================================================

    @Test
    @Tag("additional-amazon-algorithms")
    @DisplayName("Trap: classic example [0,1,0,2,1,0,1,3,2,1,2,1] returns 6")
    void testTrapClassicExample() {
        int[] height = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        assertEquals(6, Main.trap(height));
    }

    @Test
    @Tag("additional-amazon-algorithms")
    @DisplayName("Trap: null input returns 0")
    void testTrapNullInput() {
        assertEquals(0, Main.trap(null));
    }

    @Test
    @Tag("additional-amazon-algorithms")
    @DisplayName("Trap: empty array returns 0")
    void testTrapEmptyArray() {
        assertEquals(0, Main.trap(new int[]{}));
    }

    @Test
    @Tag("additional-amazon-algorithms")
    @DisplayName("Trap: two elements [1,2] returns 0")
    void testTrapTwoElements() {
        assertEquals(0, Main.trap(new int[]{1, 2}));
    }

    @Test
    @Tag("additional-amazon-algorithms")
    @DisplayName("Trap: flat surface [3,3,3,3] returns 0")
    void testTrapFlat() {
        assertEquals(0, Main.trap(new int[]{3, 3, 3, 3}));
    }

    // =========================================================================
    // SECTION 7: Merge K Sorted Lists unit tests
    // Validates: Requirements 3.1, 3.3, 3.4
    // =========================================================================

    @Test
    @Tag("additional-amazon-algorithms")
    @DisplayName("MergeKLists: [[1,4,5],[1,3,4],[2,6]] returns [1,1,2,3,4,4,5,6]")
    void testMergeKListsClassicExample() {
        ListNode l1 = buildList(new int[]{1, 4, 5});
        ListNode l2 = buildList(new int[]{1, 3, 4});
        ListNode l3 = buildList(new int[]{2, 6});

        ListNode result = Main.mergeKLists(new ListNode[]{l1, l2, l3});

        int[] expected = {1, 1, 2, 3, 4, 4, 5, 6};
        assertListEquals(expected, result);
    }

    @Test
    @Tag("additional-amazon-algorithms")
    @DisplayName("MergeKLists: null input returns null")
    void testMergeKListsNull() {
        assertNull(Main.mergeKLists(null));
    }

    @Test
    @Tag("additional-amazon-algorithms")
    @DisplayName("MergeKLists: empty array returns null")
    void testMergeKListsEmpty() {
        assertNull(Main.mergeKLists(new ListNode[]{}));
    }

    @Test
    @Tag("additional-amazon-algorithms")
    @DisplayName("MergeKLists: single list [[1,2,3]] returns [1,2,3]")
    void testMergeKListsSingleList() {
        ListNode l1 = buildList(new int[]{1, 2, 3});

        ListNode result = Main.mergeKLists(new ListNode[]{l1});

        int[] expected = {1, 2, 3};
        assertListEquals(expected, result);
    }

    @Test
    @Tag("additional-amazon-algorithms")
    @DisplayName("MergeKLists: [null, [1,2], null] returns [1,2]")
    void testMergeKListsWithNullLists() {
        ListNode l2 = buildList(new int[]{1, 2});

        ListNode result = Main.mergeKLists(new ListNode[]{null, l2, null});

        int[] expected = {1, 2};
        assertListEquals(expected, result);
    }

    // =========================================================================
    // Helper methods for Merge K Sorted Lists tests
    // =========================================================================

    private ListNode buildList(int[] values) {
        if (values == null || values.length == 0) return null;
        ListNode head = new ListNode(values[0]);
        ListNode current = head;
        for (int i = 1; i < values.length; i++) {
            current.next = new ListNode(values[i]);
            current = current.next;
        }
        return head;
    }

    private void assertListEquals(int[] expected, ListNode head) {
        ListNode current = head;
        for (int i = 0; i < expected.length; i++) {
            assertNotNull(current, "List ended early at index " + i);
            assertEquals(expected[i], current.val, "Mismatch at index " + i);
            current = current.next;
        }
        assertNull(current, "List has extra elements beyond expected length");
    }
}
