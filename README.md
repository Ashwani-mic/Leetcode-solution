# ?? LeetCode & SQL Problem Solving (Java & SQL)

[![LeetCode Stats](https://img.shields.io/badge/Problems%20Solved-250%2B-FFA116?style=flat-square&logo=leetcode&logoColor=white)](https://leetcode.com/)
[![Java](https://img.shields.io/badge/Language-Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white)](https://www.java.com/)
[![SQL](https://img.shields.io/badge/Language-SQL%20(MySQL%2FPostgreSQL)-CC292B?style=flat-square&logo=postgresql&logoColor=white)](https://www.mysql.com/)
[![License: MIT](https://img.shields.io/badge/License-MIT-blue.svg?style=flat-square)](LICENSE)

A curated repository of **250+ LeetCode Data Structures & Algorithms solutions and SQL queries** written primarily in **Java** and **SQL**, created to prepare for Software Development Engineer (SDE) technical interviews.

---

## ?? Summary of Solutions

| Difficulty | Count | Percentage |
|---|---|---|
| ?? **Easy** | 84 | ~53.5% |
| ?? **Medium** | 71 | ~45.2% |
| ?? **Hard** | 2 | ~1.3% |
| **Total Solved** | **250+** | **100%** |

### Language Breakdown
- **Java (111 solutions)**: Core object-oriented implementations focusing on optimal time & space complexity, clean code, and standard library collections (HashMap, PriorityQueue, ArrayList, Deque).
- **SQL (48 solutions)**: Advanced relational queries covering multi-table joins, window functions (DENSE_RANK(), ROW_NUMBER()), grouping & aggregations (GROUP BY, HAVING), subqueries, and CTEs.
- **JavaScript (2 solutions)**: Prototype & functional algorithms.

---

## ?? Key Algorithmic Patterns & Topics Covered

### 1. Data Structures
- **Arrays & Hash Maps**: Frequency counting, two-pass hash maps, prefix sums, cycle detection, in-place rotation (Two Sum, Group Anagrams, Rotate Array).
- **Strings**: Palindrome verification, anagrams, sliding window pattern matchers (Valid Palindrome, Longest Palindromic Subsequence).
- **Linked Lists & Stacks**: Monotonic stacks, parenthesis matching, stack simulations (Validate Stack Sequences, Online Stock Span, Remove Adjacent Duplicates).
- **Trees & Binary Search Trees**: Recursive DFS, BFS level-order traversal, LCA, BST validation & construction (Construct BST from Preorder, Maximum Binary Tree, Two Sum IV).
- **Graphs**: Disjoint Set Union (DSU / Union-Find), Breadth-First Search (BFS), Depth-First Search (DFS) (Number of Provinces, Number of Islands, Keys and Rooms, Find if Path Exists in Graph).

### 2. Algorithmic Techniques
- **Dynamic Programming (1D & 2D)**: Memoization and bottom-up tabulation (House Robber I & II, Coin Change, Unique Paths II, Partition Equal Subset Sum, Longest Common Subsequence).
- **Binary Search**: Classic search, search in rotated sorted arrays, binary search on answer space (Search in Rotated Array, Koko Eating Bananas, Peak Index in Mountain Array).
- **Greedy & Bit Manipulation**: State tracking, bitwise XOR operations (Jump Game I & II, XOR Operation in Array, Minimum Bit Flips).

### 3. Database & SQL Queries
- **Joins & Set Operations**: LEFT JOIN, INNER JOIN, self-joins, cross joins (Combine Two Tables, Replace Employee ID with Unique Identifier).
- **Window Functions & Analytics**: DENSE_RANK(), rolling averages, consecutive occurrences (Department Top Three Salaries, Consecutive Numbers, Last Person to Fit in Bus).
- **Aggregations & Filtering**: CASE WHEN, conditional sums, GROUP BY, HAVING (Immediate Food Delivery, Confirmation Rate, Monthly Transactions).

---

## ?? Repository Structure

Each solution is organized in its own self-contained directory containing the source code and problem description:

`	ext
Leetcode-solution/
+-- 0001-two-sum/
¦   +-- 0001-two-sum.java          # Clean, optimal Java solution
¦   +-- README.md                  # Problem description, constraints & examples
+-- 0185-department-top-three-salaries/
¦   +-- 0185-department-top-three-salaries.sql  # Window function / join query
¦   +-- README.md                  # Schema description & problem statement
+-- 0200-number-of-islands/
¦   +-- 0200-number-of-islands.java # Graph BFS/DFS traversal
¦   +-- README.md
+-- stats.json                     # Automated LeetHub sync metadata & solution stats
+-- README.md                      # Index & summary documentation
`

---

## ?? How to Run Solutions Locally

### Java Solutions
Compile and test any solution with the Java Development Kit (JDK 8+):

`ash
# Navigate to a specific problem directory
cd 0001-two-sum

# Compile the Java file
javac 0001-two-sum.java
`

### SQL Queries
Queries are standard ANSI SQL compatible with PostgreSQL, MySQL 8+, and Oracle. You can run them against any SQL instance or test environment.

---

## ?? Goals & Continuous Learning
- [x] Complete NeetCode 150 core pattern practice
- [x] Master SQL 50 interview questions
- [ ] Practice advanced Hard DP and Graph algorithms (Topological Sort, Dijkstra)
- [ ] Participate regularly in LeetCode Biweekly and Weekly contests

---

## ?? License
This repository is open-source and available under the [MIT License](LICENSE).

<!---LeetCode Topics Start-->
# LeetCode Topics
## Depth-First Search
|  |
| ------- |
| [0094-binary-tree-inorder-traversal](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0094-binary-tree-inorder-traversal) |
| [0098-validate-binary-search-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0098-validate-binary-search-tree) |
| [0100-same-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0100-same-tree) |
| [0101-symmetric-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0101-symmetric-tree) |
| [0104-maximum-depth-of-binary-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0104-maximum-depth-of-binary-tree) |
| [0110-balanced-binary-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0110-balanced-binary-tree) |
| [0112-path-sum](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0112-path-sum) |
| [0207-course-schedule](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0207-course-schedule) |
| [0226-invert-binary-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0226-invert-binary-tree) |
| [0230-kth-smallest-element-in-a-bst](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0230-kth-smallest-element-in-a-bst) |
| [0235-lowest-common-ancestor-of-a-binary-search-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0235-lowest-common-ancestor-of-a-binary-search-tree) |
| [0236-lowest-common-ancestor-of-a-binary-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0236-lowest-common-ancestor-of-a-binary-tree) |
| [0257-binary-tree-paths](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0257-binary-tree-paths) |
| [0530-minimum-absolute-difference-in-bst](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0530-minimum-absolute-difference-in-bst) |
| [0543-diameter-of-binary-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0543-diameter-of-binary-tree) |
| [0547-number-of-provinces](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0547-number-of-provinces) |
| [0743-network-delay-time](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0743-network-delay-time) |
| [0785-is-graph-bipartite](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0785-is-graph-bipartite) |
## Breadth-First Search
|  |
| ------- |
| [0100-same-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0100-same-tree) |
| [0101-symmetric-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0101-symmetric-tree) |
| [0102-binary-tree-level-order-traversal](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0102-binary-tree-level-order-traversal) |
| [0103-binary-tree-zigzag-level-order-traversal](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0103-binary-tree-zigzag-level-order-traversal) |
| [0104-maximum-depth-of-binary-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0104-maximum-depth-of-binary-tree) |
| [0112-path-sum](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0112-path-sum) |
| [0207-course-schedule](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0207-course-schedule) |
| [0226-invert-binary-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0226-invert-binary-tree) |
| [0530-minimum-absolute-difference-in-bst](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0530-minimum-absolute-difference-in-bst) |
| [0547-number-of-provinces](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0547-number-of-provinces) |
| [0743-network-delay-time](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0743-network-delay-time) |
| [0785-is-graph-bipartite](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0785-is-graph-bipartite) |
## Union-Find
|  |
| ------- |
| [0547-number-of-provinces](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0547-number-of-provinces) |
| [0785-is-graph-bipartite](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0785-is-graph-bipartite) |
| [1584-min-cost-to-connect-all-points](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1584-min-cost-to-connect-all-points) |
## Graph Theory
|  |
| ------- |
| [0207-course-schedule](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0207-course-schedule) |
| [0547-number-of-provinces](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0547-number-of-provinces) |
| [0743-network-delay-time](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0743-network-delay-time) |
| [0785-is-graph-bipartite](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0785-is-graph-bipartite) |
| [1584-min-cost-to-connect-all-points](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1584-min-cost-to-connect-all-points) |
## Graph Coloring
|  |
| ------- |
| [0785-is-graph-bipartite](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0785-is-graph-bipartite) |
## Bipartite Graph
|  |
| ------- |
| [0785-is-graph-bipartite](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0785-is-graph-bipartite) |
## Array
|  |
| ------- |
| [0001-two-sum](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0001-two-sum) |
| [0011-container-with-most-water](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0011-container-with-most-water) |
| [0014-longest-common-prefix](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0014-longest-common-prefix) |
| [0015-3sum](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0015-3sum) |
| [0016-3sum-closest](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0016-3sum-closest) |
| [0026-remove-duplicates-from-sorted-array](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0026-remove-duplicates-from-sorted-array) |
| [0042-trapping-rain-water](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0042-trapping-rain-water) |
| [0053-maximum-subarray](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0053-maximum-subarray) |
| [0055-jump-game](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0055-jump-game) |
| [0075-sort-colors](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0075-sort-colors) |
| [0080-remove-duplicates-from-sorted-array-ii](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0080-remove-duplicates-from-sorted-array-ii) |
| [0088-merge-sorted-array](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0088-merge-sorted-array) |
| [0105-construct-binary-tree-from-preorder-and-inorder-traversal](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0105-construct-binary-tree-from-preorder-and-inorder-traversal) |
| [0108-convert-sorted-array-to-binary-search-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0108-convert-sorted-array-to-binary-search-tree) |
| [0121-best-time-to-buy-and-sell-stock](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0121-best-time-to-buy-and-sell-stock) |
| [0136-single-number](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0136-single-number) |
| [0189-rotate-array](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0189-rotate-array) |
| [0204-count-primes](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0204-count-primes) |
| [0209-minimum-size-subarray-sum](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0209-minimum-size-subarray-sum) |
| [0215-kth-largest-element-in-an-array](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0215-kth-largest-element-in-an-array) |
| [0268-missing-number](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0268-missing-number) |
| [0283-move-zeroes](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0283-move-zeroes) |
| [0303-range-sum-query-immutable](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0303-range-sum-query-immutable) |
| [0448-find-all-numbers-disappeared-in-an-array](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0448-find-all-numbers-disappeared-in-an-array) |
| [0485-max-consecutive-ones](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0485-max-consecutive-ones) |
| [0496-next-greater-element-i](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0496-next-greater-element-i) |
| [0503-next-greater-element-ii](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0503-next-greater-element-ii) |
| [0525-contiguous-array](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0525-contiguous-array) |
| [0560-subarray-sum-equals-k](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0560-subarray-sum-equals-k) |
| [0643-maximum-average-subarray-i](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0643-maximum-average-subarray-i) |
| [0904-fruit-into-baskets](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0904-fruit-into-baskets) |
| [0930-binary-subarrays-with-sum](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0930-binary-subarrays-with-sum) |
| [0974-subarray-sums-divisible-by-k](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0974-subarray-sums-divisible-by-k) |
| [1004-max-consecutive-ones-iii](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1004-max-consecutive-ones-iii) |
| [1046-last-stone-weight](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1046-last-stone-weight) |
| [1248-count-number-of-nice-subarrays](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1248-count-number-of-nice-subarrays) |
| [1295-find-numbers-with-even-number-of-digits](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1295-find-numbers-with-even-number-of-digits) |
| [1343-number-of-sub-arrays-of-size-k-and-average-greater-than-or-equal-to-threshold](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1343-number-of-sub-arrays-of-size-k-and-average-greater-than-or-equal-to-threshold) |
| [1584-min-cost-to-connect-all-points](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1584-min-cost-to-connect-all-points) |
| [1962-remove-stones-to-minimize-the-total](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1962-remove-stones-to-minimize-the-total) |
| [1979-find-greatest-common-divisor-of-array](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1979-find-greatest-common-divisor-of-array) |
## Hash Table
|  |
| ------- |
| [0001-two-sum](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0001-two-sum) |
| [0003-longest-substring-without-repeating-characters](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0003-longest-substring-without-repeating-characters) |
| [0012-integer-to-roman](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0012-integer-to-roman) |
| [0013-roman-to-integer](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0013-roman-to-integer) |
| [0105-construct-binary-tree-from-preorder-and-inorder-traversal](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0105-construct-binary-tree-from-preorder-and-inorder-traversal) |
| [0141-linked-list-cycle](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0141-linked-list-cycle) |
| [0142-linked-list-cycle-ii](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0142-linked-list-cycle-ii) |
| [0160-intersection-of-two-linked-lists](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0160-intersection-of-two-linked-lists) |
| [0205-isomorphic-strings](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0205-isomorphic-strings) |
| [0242-valid-anagram](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0242-valid-anagram) |
| [0268-missing-number](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0268-missing-number) |
| [0387-first-unique-character-in-a-string](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0387-first-unique-character-in-a-string) |
| [0424-longest-repeating-character-replacement](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0424-longest-repeating-character-replacement) |
| [0448-find-all-numbers-disappeared-in-an-array](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0448-find-all-numbers-disappeared-in-an-array) |
| [0496-next-greater-element-i](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0496-next-greater-element-i) |
| [0525-contiguous-array](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0525-contiguous-array) |
| [0560-subarray-sum-equals-k](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0560-subarray-sum-equals-k) |
| [0567-permutation-in-string](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0567-permutation-in-string) |
| [0904-fruit-into-baskets](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0904-fruit-into-baskets) |
| [0930-binary-subarrays-with-sum](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0930-binary-subarrays-with-sum) |
| [0974-subarray-sums-divisible-by-k](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0974-subarray-sums-divisible-by-k) |
| [1248-count-number-of-nice-subarrays](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1248-count-number-of-nice-subarrays) |
| [1935-maximum-number-of-words-you-can-type](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1935-maximum-number-of-words-you-can-type) |
## Topological Sort
|  |
| ------- |
| [0207-course-schedule](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0207-course-schedule) |
## Directed Acyclic Graph
|  |
| ------- |
| [0207-course-schedule](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0207-course-schedule) |
## Minimum Spanning Tree
|  |
| ------- |
| [1584-min-cost-to-connect-all-points](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1584-min-cost-to-connect-all-points) |
## Prim's Algorithm
|  |
| ------- |
| [1584-min-cost-to-connect-all-points](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1584-min-cost-to-connect-all-points) |
## Kruskal's Algorithm
|  |
| ------- |
| [1584-min-cost-to-connect-all-points](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1584-min-cost-to-connect-all-points) |
## Borůvka's Algorithm
|  |
| ------- |
| [1584-min-cost-to-connect-all-points](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1584-min-cost-to-connect-all-points) |
## Heap (Priority Queue)
|  |
| ------- |
| [0215-kth-largest-element-in-an-array](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0215-kth-largest-element-in-an-array) |
| [0703-kth-largest-element-in-a-stream](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0703-kth-largest-element-in-a-stream) |
| [0743-network-delay-time](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0743-network-delay-time) |
| [1046-last-stone-weight](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1046-last-stone-weight) |
| [1962-remove-stones-to-minimize-the-total](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1962-remove-stones-to-minimize-the-total) |
## Shortest Path
|  |
| ------- |
| [0743-network-delay-time](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0743-network-delay-time) |
## Dijkstra's Algorithm
|  |
| ------- |
| [0743-network-delay-time](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0743-network-delay-time) |
## Two Pointers
|  |
| ------- |
| [0011-container-with-most-water](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0011-container-with-most-water) |
| [0015-3sum](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0015-3sum) |
| [0016-3sum-closest](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0016-3sum-closest) |
| [0019-remove-nth-node-from-end-of-list](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0019-remove-nth-node-from-end-of-list) |
| [0026-remove-duplicates-from-sorted-array](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0026-remove-duplicates-from-sorted-array) |
| [0028-find-the-index-of-the-first-occurrence-in-a-string](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0028-find-the-index-of-the-first-occurrence-in-a-string) |
| [0042-trapping-rain-water](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0042-trapping-rain-water) |
| [0075-sort-colors](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0075-sort-colors) |
| [0080-remove-duplicates-from-sorted-array-ii](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0080-remove-duplicates-from-sorted-array-ii) |
| [0088-merge-sorted-array](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0088-merge-sorted-array) |
| [0125-valid-palindrome](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0125-valid-palindrome) |
| [0141-linked-list-cycle](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0141-linked-list-cycle) |
| [0142-linked-list-cycle-ii](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0142-linked-list-cycle-ii) |
| [0148-sort-list](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0148-sort-list) |
| [0151-reverse-words-in-a-string](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0151-reverse-words-in-a-string) |
| [0160-intersection-of-two-linked-lists](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0160-intersection-of-two-linked-lists) |
| [0189-rotate-array](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0189-rotate-array) |
| [0234-palindrome-linked-list](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0234-palindrome-linked-list) |
| [0283-move-zeroes](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0283-move-zeroes) |
| [0557-reverse-words-in-a-string-iii](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0557-reverse-words-in-a-string-iii) |
| [0567-permutation-in-string](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0567-permutation-in-string) |
| [0876-middle-of-the-linked-list](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0876-middle-of-the-linked-list) |
| [2095-delete-the-middle-node-of-a-linked-list](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/2095-delete-the-middle-node-of-a-linked-list) |
## Dynamic Programming
|  |
| ------- |
| [0042-trapping-rain-water](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0042-trapping-rain-water) |
| [0053-maximum-subarray](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0053-maximum-subarray) |
| [0055-jump-game](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0055-jump-game) |
| [0121-best-time-to-buy-and-sell-stock](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0121-best-time-to-buy-and-sell-stock) |
| [0509-fibonacci-number](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0509-fibonacci-number) |
## Stack
|  |
| ------- |
| [0020-valid-parentheses](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0020-valid-parentheses) |
| [0042-trapping-rain-water](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0042-trapping-rain-water) |
| [0094-binary-tree-inorder-traversal](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0094-binary-tree-inorder-traversal) |
| [0225-implement-stack-using-queues](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0225-implement-stack-using-queues) |
| [0232-implement-queue-using-stacks](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0232-implement-queue-using-stacks) |
| [0234-palindrome-linked-list](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0234-palindrome-linked-list) |
| [0496-next-greater-element-i](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0496-next-greater-element-i) |
| [0503-next-greater-element-ii](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0503-next-greater-element-ii) |
| [1021-remove-outermost-parentheses](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1021-remove-outermost-parentheses) |
| [1614-maximum-nesting-depth-of-the-parentheses](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1614-maximum-nesting-depth-of-the-parentheses) |
## Monotonic Stack
|  |
| ------- |
| [0042-trapping-rain-water](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0042-trapping-rain-water) |
| [0496-next-greater-element-i](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0496-next-greater-element-i) |
| [0503-next-greater-element-ii](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0503-next-greater-element-ii) |
## Greedy
|  |
| ------- |
| [0011-container-with-most-water](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0011-container-with-most-water) |
| [0055-jump-game](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0055-jump-game) |
| [1903-largest-odd-number-in-string](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1903-largest-odd-number-in-string) |
| [1962-remove-stones-to-minimize-the-total](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1962-remove-stones-to-minimize-the-total) |
## Database
|  |
| ------- |
| [0176-second-highest-salary](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0176-second-highest-salary) |
| [0584-find-customer-referee](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0584-find-customer-referee) |
| [0595-big-countries](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0595-big-countries) |
| [0620-not-boring-movies](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0620-not-boring-movies) |
| [1148-article-views-i](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1148-article-views-i) |
| [1757-recyclable-and-low-fat-products](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1757-recyclable-and-low-fat-products) |
## Linked List
|  |
| ------- |
| [0002-add-two-numbers](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0002-add-two-numbers) |
| [0019-remove-nth-node-from-end-of-list](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0019-remove-nth-node-from-end-of-list) |
| [0141-linked-list-cycle](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0141-linked-list-cycle) |
| [0142-linked-list-cycle-ii](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0142-linked-list-cycle-ii) |
| [0148-sort-list](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0148-sort-list) |
| [0160-intersection-of-two-linked-lists](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0160-intersection-of-two-linked-lists) |
| [0206-reverse-linked-list](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0206-reverse-linked-list) |
| [0234-palindrome-linked-list](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0234-palindrome-linked-list) |
| [0237-delete-node-in-a-linked-list](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0237-delete-node-in-a-linked-list) |
| [0328-odd-even-linked-list](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0328-odd-even-linked-list) |
| [0876-middle-of-the-linked-list](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0876-middle-of-the-linked-list) |
| [1290-convert-binary-number-in-a-linked-list-to-integer](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1290-convert-binary-number-in-a-linked-list-to-integer) |
| [2095-delete-the-middle-node-of-a-linked-list](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/2095-delete-the-middle-node-of-a-linked-list) |
## Recursion
|  |
| ------- |
| [0002-add-two-numbers](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0002-add-two-numbers) |
| [0206-reverse-linked-list](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0206-reverse-linked-list) |
| [0231-power-of-two](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0231-power-of-two) |
| [0234-palindrome-linked-list](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0234-palindrome-linked-list) |
| [0509-fibonacci-number](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0509-fibonacci-number) |
## Floyd's Cycle Finding Algorithm
|  |
| ------- |
| [0141-linked-list-cycle](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0141-linked-list-cycle) |
| [0142-linked-list-cycle-ii](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0142-linked-list-cycle-ii) |
## Divide and Conquer
|  |
| ------- |
| [0053-maximum-subarray](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0053-maximum-subarray) |
| [0105-construct-binary-tree-from-preorder-and-inorder-traversal](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0105-construct-binary-tree-from-preorder-and-inorder-traversal) |
| [0108-convert-sorted-array-to-binary-search-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0108-convert-sorted-array-to-binary-search-tree) |
| [0148-sort-list](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0148-sort-list) |
| [0215-kth-largest-element-in-an-array](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0215-kth-largest-element-in-an-array) |
## Sorting
|  |
| ------- |
| [0015-3sum](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0015-3sum) |
| [0016-3sum-closest](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0016-3sum-closest) |
| [0075-sort-colors](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0075-sort-colors) |
| [0088-merge-sorted-array](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0088-merge-sorted-array) |
| [0148-sort-list](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0148-sort-list) |
| [0215-kth-largest-element-in-an-array](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0215-kth-largest-element-in-an-array) |
| [0242-valid-anagram](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0242-valid-anagram) |
| [0268-missing-number](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0268-missing-number) |
## Merge Sort
|  |
| ------- |
| [0148-sort-list](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0148-sort-list) |
## Math
|  |
| ------- |
| [0002-add-two-numbers](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0002-add-two-numbers) |
| [0007-reverse-integer](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0007-reverse-integer) |
| [0009-palindrome-number](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0009-palindrome-number) |
| [0012-integer-to-roman](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0012-integer-to-roman) |
| [0013-roman-to-integer](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0013-roman-to-integer) |
| [0189-rotate-array](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0189-rotate-array) |
| [0204-count-primes](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0204-count-primes) |
| [0231-power-of-two](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0231-power-of-two) |
| [0258-add-digits](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0258-add-digits) |
| [0268-missing-number](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0268-missing-number) |
| [0509-fibonacci-number](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0509-fibonacci-number) |
| [1071-greatest-common-divisor-of-strings](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1071-greatest-common-divisor-of-strings) |
| [1248-count-number-of-nice-subarrays](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1248-count-number-of-nice-subarrays) |
| [1290-convert-binary-number-in-a-linked-list-to-integer](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1290-convert-binary-number-in-a-linked-list-to-integer) |
| [1295-find-numbers-with-even-number-of-digits](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1295-find-numbers-with-even-number-of-digits) |
| [1903-largest-odd-number-in-string](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1903-largest-odd-number-in-string) |
| [1979-find-greatest-common-divisor-of-array](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1979-find-greatest-common-divisor-of-array) |
## String
|  |
| ------- |
| [0003-longest-substring-without-repeating-characters](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0003-longest-substring-without-repeating-characters) |
| [0012-integer-to-roman](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0012-integer-to-roman) |
| [0013-roman-to-integer](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0013-roman-to-integer) |
| [0014-longest-common-prefix](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0014-longest-common-prefix) |
| [0020-valid-parentheses](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0020-valid-parentheses) |
| [0028-find-the-index-of-the-first-occurrence-in-a-string](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0028-find-the-index-of-the-first-occurrence-in-a-string) |
| [0125-valid-palindrome](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0125-valid-palindrome) |
| [0151-reverse-words-in-a-string](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0151-reverse-words-in-a-string) |
| [0205-isomorphic-strings](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0205-isomorphic-strings) |
| [0242-valid-anagram](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0242-valid-anagram) |
| [0257-binary-tree-paths](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0257-binary-tree-paths) |
| [0387-first-unique-character-in-a-string](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0387-first-unique-character-in-a-string) |
| [0424-longest-repeating-character-replacement](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0424-longest-repeating-character-replacement) |
| [0557-reverse-words-in-a-string-iii](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0557-reverse-words-in-a-string-iii) |
| [0567-permutation-in-string](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0567-permutation-in-string) |
| [0657-robot-return-to-origin](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0657-robot-return-to-origin) |
| [0796-rotate-string](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0796-rotate-string) |
| [1021-remove-outermost-parentheses](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1021-remove-outermost-parentheses) |
| [1071-greatest-common-divisor-of-strings](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1071-greatest-common-divisor-of-strings) |
| [1456-maximum-number-of-vowels-in-a-substring-of-given-length](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1456-maximum-number-of-vowels-in-a-substring-of-given-length) |
| [1614-maximum-nesting-depth-of-the-parentheses](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1614-maximum-nesting-depth-of-the-parentheses) |
| [1903-largest-odd-number-in-string](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1903-largest-odd-number-in-string) |
| [1935-maximum-number-of-words-you-can-type](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1935-maximum-number-of-words-you-can-type) |
| [2299-strong-password-checker-ii](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/2299-strong-password-checker-ii) |
## Bracket Sequences
|  |
| ------- |
| [0020-valid-parentheses](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0020-valid-parentheses) |
| [1021-remove-outermost-parentheses](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1021-remove-outermost-parentheses) |
| [1614-maximum-nesting-depth-of-the-parentheses](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1614-maximum-nesting-depth-of-the-parentheses) |
## Trie
|  |
| ------- |
| [0014-longest-common-prefix](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0014-longest-common-prefix) |
## String Matching
|  |
| ------- |
| [0028-find-the-index-of-the-first-occurrence-in-a-string](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0028-find-the-index-of-the-first-occurrence-in-a-string) |
| [0796-rotate-string](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0796-rotate-string) |
## Bit Manipulation
|  |
| ------- |
| [0136-single-number](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0136-single-number) |
| [0231-power-of-two](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0231-power-of-two) |
| [0268-missing-number](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0268-missing-number) |
## Design
|  |
| ------- |
| [0225-implement-stack-using-queues](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0225-implement-stack-using-queues) |
| [0232-implement-queue-using-stacks](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0232-implement-queue-using-stacks) |
| [0303-range-sum-query-immutable](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0303-range-sum-query-immutable) |
| [0703-kth-largest-element-in-a-stream](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0703-kth-largest-element-in-a-stream) |
## Queue
|  |
| ------- |
| [0225-implement-stack-using-queues](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0225-implement-stack-using-queues) |
| [0232-implement-queue-using-stacks](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0232-implement-queue-using-stacks) |
| [0387-first-unique-character-in-a-string](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0387-first-unique-character-in-a-string) |
## Tree
|  |
| ------- |
| [0094-binary-tree-inorder-traversal](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0094-binary-tree-inorder-traversal) |
| [0098-validate-binary-search-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0098-validate-binary-search-tree) |
| [0100-same-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0100-same-tree) |
| [0101-symmetric-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0101-symmetric-tree) |
| [0102-binary-tree-level-order-traversal](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0102-binary-tree-level-order-traversal) |
| [0103-binary-tree-zigzag-level-order-traversal](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0103-binary-tree-zigzag-level-order-traversal) |
| [0104-maximum-depth-of-binary-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0104-maximum-depth-of-binary-tree) |
| [0105-construct-binary-tree-from-preorder-and-inorder-traversal](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0105-construct-binary-tree-from-preorder-and-inorder-traversal) |
| [0108-convert-sorted-array-to-binary-search-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0108-convert-sorted-array-to-binary-search-tree) |
| [0110-balanced-binary-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0110-balanced-binary-tree) |
| [0112-path-sum](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0112-path-sum) |
| [0226-invert-binary-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0226-invert-binary-tree) |
| [0230-kth-smallest-element-in-a-bst](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0230-kth-smallest-element-in-a-bst) |
| [0235-lowest-common-ancestor-of-a-binary-search-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0235-lowest-common-ancestor-of-a-binary-search-tree) |
| [0236-lowest-common-ancestor-of-a-binary-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0236-lowest-common-ancestor-of-a-binary-tree) |
| [0257-binary-tree-paths](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0257-binary-tree-paths) |
| [0450-delete-node-in-a-bst](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0450-delete-node-in-a-bst) |
| [0530-minimum-absolute-difference-in-bst](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0530-minimum-absolute-difference-in-bst) |
| [0543-diameter-of-binary-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0543-diameter-of-binary-tree) |
| [0700-search-in-a-binary-search-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0700-search-in-a-binary-search-tree) |
| [0701-insert-into-a-binary-search-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0701-insert-into-a-binary-search-tree) |
| [0703-kth-largest-element-in-a-stream](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0703-kth-largest-element-in-a-stream) |
## Binary Tree
|  |
| ------- |
| [0094-binary-tree-inorder-traversal](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0094-binary-tree-inorder-traversal) |
| [0098-validate-binary-search-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0098-validate-binary-search-tree) |
| [0100-same-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0100-same-tree) |
| [0101-symmetric-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0101-symmetric-tree) |
| [0102-binary-tree-level-order-traversal](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0102-binary-tree-level-order-traversal) |
| [0103-binary-tree-zigzag-level-order-traversal](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0103-binary-tree-zigzag-level-order-traversal) |
| [0104-maximum-depth-of-binary-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0104-maximum-depth-of-binary-tree) |
| [0105-construct-binary-tree-from-preorder-and-inorder-traversal](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0105-construct-binary-tree-from-preorder-and-inorder-traversal) |
| [0108-convert-sorted-array-to-binary-search-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0108-convert-sorted-array-to-binary-search-tree) |
| [0110-balanced-binary-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0110-balanced-binary-tree) |
| [0112-path-sum](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0112-path-sum) |
| [0226-invert-binary-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0226-invert-binary-tree) |
| [0230-kth-smallest-element-in-a-bst](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0230-kth-smallest-element-in-a-bst) |
| [0235-lowest-common-ancestor-of-a-binary-search-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0235-lowest-common-ancestor-of-a-binary-search-tree) |
| [0236-lowest-common-ancestor-of-a-binary-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0236-lowest-common-ancestor-of-a-binary-tree) |
| [0257-binary-tree-paths](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0257-binary-tree-paths) |
| [0450-delete-node-in-a-bst](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0450-delete-node-in-a-bst) |
| [0530-minimum-absolute-difference-in-bst](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0530-minimum-absolute-difference-in-bst) |
| [0543-diameter-of-binary-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0543-diameter-of-binary-tree) |
| [0700-search-in-a-binary-search-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0700-search-in-a-binary-search-tree) |
| [0701-insert-into-a-binary-search-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0701-insert-into-a-binary-search-tree) |
| [0703-kth-largest-element-in-a-stream](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0703-kth-largest-element-in-a-stream) |
## Binary Search Tree
|  |
| ------- |
| [0098-validate-binary-search-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0098-validate-binary-search-tree) |
| [0108-convert-sorted-array-to-binary-search-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0108-convert-sorted-array-to-binary-search-tree) |
| [0209-minimum-size-subarray-sum](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0209-minimum-size-subarray-sum) |
| [0230-kth-smallest-element-in-a-bst](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0230-kth-smallest-element-in-a-bst) |
| [0235-lowest-common-ancestor-of-a-binary-search-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0235-lowest-common-ancestor-of-a-binary-search-tree) |
| [0268-missing-number](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0268-missing-number) |
| [0450-delete-node-in-a-bst](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0450-delete-node-in-a-bst) |
| [0530-minimum-absolute-difference-in-bst](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0530-minimum-absolute-difference-in-bst) |
| [0700-search-in-a-binary-search-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0700-search-in-a-binary-search-tree) |
| [0701-insert-into-a-binary-search-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0701-insert-into-a-binary-search-tree) |
| [0703-kth-largest-element-in-a-stream](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0703-kth-largest-element-in-a-stream) |
| [1004-max-consecutive-ones-iii](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1004-max-consecutive-ones-iii) |
## Backtracking
|  |
| ------- |
| [0257-binary-tree-paths](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0257-binary-tree-paths) |
## Sliding Window
|  |
| ------- |
| [0003-longest-substring-without-repeating-characters](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0003-longest-substring-without-repeating-characters) |
| [0209-minimum-size-subarray-sum](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0209-minimum-size-subarray-sum) |
| [0424-longest-repeating-character-replacement](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0424-longest-repeating-character-replacement) |
| [0567-permutation-in-string](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0567-permutation-in-string) |
| [0643-maximum-average-subarray-i](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0643-maximum-average-subarray-i) |
| [0904-fruit-into-baskets](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0904-fruit-into-baskets) |
| [0930-binary-subarrays-with-sum](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0930-binary-subarrays-with-sum) |
| [1004-max-consecutive-ones-iii](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1004-max-consecutive-ones-iii) |
| [1248-count-number-of-nice-subarrays](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1248-count-number-of-nice-subarrays) |
| [1343-number-of-sub-arrays-of-size-k-and-average-greater-than-or-equal-to-threshold](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1343-number-of-sub-arrays-of-size-k-and-average-greater-than-or-equal-to-threshold) |
| [1456-maximum-number-of-vowels-in-a-substring-of-given-length](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1456-maximum-number-of-vowels-in-a-substring-of-given-length) |
## Prefix Sum
|  |
| ------- |
| [0209-minimum-size-subarray-sum](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0209-minimum-size-subarray-sum) |
| [0303-range-sum-query-immutable](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0303-range-sum-query-immutable) |
| [0525-contiguous-array](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0525-contiguous-array) |
| [0560-subarray-sum-equals-k](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0560-subarray-sum-equals-k) |
| [0930-binary-subarrays-with-sum](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0930-binary-subarrays-with-sum) |
| [0974-subarray-sums-divisible-by-k](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0974-subarray-sums-divisible-by-k) |
| [1004-max-consecutive-ones-iii](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1004-max-consecutive-ones-iii) |
| [1248-count-number-of-nice-subarrays](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1248-count-number-of-nice-subarrays) |
## Binary Lifting
|  |
| ------- |
| [0235-lowest-common-ancestor-of-a-binary-search-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0235-lowest-common-ancestor-of-a-binary-search-tree) |
| [0236-lowest-common-ancestor-of-a-binary-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0236-lowest-common-ancestor-of-a-binary-tree) |
## Lowest Common Ancestor
|  |
| ------- |
| [0235-lowest-common-ancestor-of-a-binary-search-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0235-lowest-common-ancestor-of-a-binary-search-tree) |
| [0236-lowest-common-ancestor-of-a-binary-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0236-lowest-common-ancestor-of-a-binary-tree) |
## Quickselect
|  |
| ------- |
| [0215-kth-largest-element-in-an-array](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0215-kth-largest-element-in-an-array) |
## Simulation
|  |
| ------- |
| [0258-add-digits](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0258-add-digits) |
| [0657-robot-return-to-origin](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0657-robot-return-to-origin) |
## Data Stream
|  |
| ------- |
| [0703-kth-largest-element-in-a-stream](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0703-kth-largest-element-in-a-stream) |
## Z Algorithm
|  |
| ------- |
| [0028-find-the-index-of-the-first-occurrence-in-a-string](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0028-find-the-index-of-the-first-occurrence-in-a-string) |
## Knuth–Morris–Pratt Algorithm
|  |
| ------- |
| [0028-find-the-index-of-the-first-occurrence-in-a-string](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0028-find-the-index-of-the-first-occurrence-in-a-string) |
## Boyer–Moore String-Search Algorithm
|  |
| ------- |
| [0028-find-the-index-of-the-first-occurrence-in-a-string](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0028-find-the-index-of-the-first-occurrence-in-a-string) |
## Quicksort
|  |
| ------- |
| [0075-sort-colors](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0075-sort-colors) |
## Bubble Sort
|  |
| ------- |
| [0075-sort-colors](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0075-sort-colors) |
## Number Theory
|  |
| ------- |
| [0204-count-primes](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0204-count-primes) |
| [0258-add-digits](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0258-add-digits) |
| [1979-find-greatest-common-divisor-of-array](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1979-find-greatest-common-divisor-of-array) |
## Euclidean Algorithm
|  |
| ------- |
| [1071-greatest-common-divisor-of-strings](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1071-greatest-common-divisor-of-strings) |
| [1979-find-greatest-common-divisor-of-array](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1979-find-greatest-common-divisor-of-array) |
## Greatest Common Divisor
|  |
| ------- |
| [1071-greatest-common-divisor-of-strings](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1071-greatest-common-divisor-of-strings) |
| [1979-find-greatest-common-divisor-of-array](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/1979-find-greatest-common-divisor-of-array) |
## Enumeration
|  |
| ------- |
| [0204-count-primes](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0204-count-primes) |
## Primality Test
|  |
| ------- |
| [0204-count-primes](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0204-count-primes) |
## Sieve Theory
|  |
| ------- |
| [0204-count-primes](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0204-count-primes) |
## Prime Number Sieve
|  |
| ------- |
| [0204-count-primes](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0204-count-primes) |
## Memoization
|  |
| ------- |
| [0509-fibonacci-number](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0509-fibonacci-number) |
## Counting
|  |
| ------- |
| [0387-first-unique-character-in-a-string](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0387-first-unique-character-in-a-string) |
## DP on Trees
|  |
| ------- |
| [0543-diameter-of-binary-tree](https://github.com/Ashwani-mic/Leetcode-solution/tree/master/0543-diameter-of-binary-tree) |
<!---LeetCode Topics End-->