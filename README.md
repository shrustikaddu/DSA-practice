
# 237. Left Rotate Array by K Places

## Problem Statement
Given an array of integers and an integer K, rotate the array to the left by K positions.

## Example

**Input:**
```text
nums = [1, 2, 3, 4, 5]
k = 2
```

**Output:**
```text
[3, 4, 5, 1, 2]
```

## Approach: Reversal Algorithm

1. Reverse the first K elements.
2. Reverse the remaining elements.
3. Reverse the entire array.

## Java Code

```java
class Solution {
    public void rotateArray(int[] nums, int k) {

        int n = nums.length;

        if (n == 0) return;

        k = k % n;

        reverse(nums, 0, k - 1);
        reverse(nums, k, n - 1);
        reverse(nums, 0, n - 1);
    }

    public void reverse(int[] nums, int start, int end) {

        for (int i = start; i < end; i++, end--) {
            int temp = nums[i];
            nums[i] = nums[end];
            nums[end] = temp;
        }
    }
}
```

## Complexity Analysis

- **Time Complexity:** O(n)
- **Space Complexity:** O(1)

## Key Concepts Learned

- Array manipulation
- Reversal Algorithm
- Swapping elements
- Java methods
- Time and Space Complexity

## Conclusion

Solved Left Rotate Array by K Places using the Reversal Algorithm in Java with O(n) time and O(1) extra space.

<!---LeetCode Topics Start-->
# LeetCode Topics
## Array
|  |
| ------- |
| [0001-two-sum](https://github.com/shrustikaddu/DSA-practice/tree/master/0001-two-sum) |
| [0014-longest-common-prefix](https://github.com/shrustikaddu/DSA-practice/tree/master/0014-longest-common-prefix) |
| [0015-3sum](https://github.com/shrustikaddu/DSA-practice/tree/master/0015-3sum) |
| [0026-remove-duplicates-from-sorted-array](https://github.com/shrustikaddu/DSA-practice/tree/master/0026-remove-duplicates-from-sorted-array) |
| [0027-remove-element](https://github.com/shrustikaddu/DSA-practice/tree/master/0027-remove-element) |
| [0033-search-in-rotated-sorted-array](https://github.com/shrustikaddu/DSA-practice/tree/master/0033-search-in-rotated-sorted-array) |
| [0035-search-insert-position](https://github.com/shrustikaddu/DSA-practice/tree/master/0035-search-insert-position) |
| [0066-plus-one](https://github.com/shrustikaddu/DSA-practice/tree/master/0066-plus-one) |
| [0084-largest-rectangle-in-histogram](https://github.com/shrustikaddu/DSA-practice/tree/master/0084-largest-rectangle-in-histogram) |
| [0121-best-time-to-buy-and-sell-stock](https://github.com/shrustikaddu/DSA-practice/tree/master/0121-best-time-to-buy-and-sell-stock) |
| [0136-single-number](https://github.com/shrustikaddu/DSA-practice/tree/master/0136-single-number) |
| [0169-majority-element](https://github.com/shrustikaddu/DSA-practice/tree/master/0169-majority-element) |
| [0217-contains-duplicate](https://github.com/shrustikaddu/DSA-practice/tree/master/0217-contains-duplicate) |
| [0238-product-of-array-except-self](https://github.com/shrustikaddu/DSA-practice/tree/master/0238-product-of-array-except-self) |
| [0268-missing-number](https://github.com/shrustikaddu/DSA-practice/tree/master/0268-missing-number) |
| [0283-move-zeroes](https://github.com/shrustikaddu/DSA-practice/tree/master/0283-move-zeroes) |
| [0349-intersection-of-two-arrays](https://github.com/shrustikaddu/DSA-practice/tree/master/0349-intersection-of-two-arrays) |
| [0485-max-consecutive-ones](https://github.com/shrustikaddu/DSA-practice/tree/master/0485-max-consecutive-ones) |
| [0493-reverse-pairs](https://github.com/shrustikaddu/DSA-practice/tree/master/0493-reverse-pairs) |
| [0496-next-greater-element-i](https://github.com/shrustikaddu/DSA-practice/tree/master/0496-next-greater-element-i) |
| [0503-next-greater-element-ii](https://github.com/shrustikaddu/DSA-practice/tree/master/0503-next-greater-element-ii) |
| [0645-set-mismatch](https://github.com/shrustikaddu/DSA-practice/tree/master/0645-set-mismatch) |
| [1470-shuffle-the-array](https://github.com/shrustikaddu/DSA-practice/tree/master/1470-shuffle-the-array) |
| [1480-running-sum-of-1d-array](https://github.com/shrustikaddu/DSA-practice/tree/master/1480-running-sum-of-1d-array) |
| [1929-concatenation-of-array](https://github.com/shrustikaddu/DSA-practice/tree/master/1929-concatenation-of-array) |
## Hash Table
|  |
| ------- |
| [0001-two-sum](https://github.com/shrustikaddu/DSA-practice/tree/master/0001-two-sum) |
| [0169-majority-element](https://github.com/shrustikaddu/DSA-practice/tree/master/0169-majority-element) |
| [0217-contains-duplicate](https://github.com/shrustikaddu/DSA-practice/tree/master/0217-contains-duplicate) |
| [0242-valid-anagram](https://github.com/shrustikaddu/DSA-practice/tree/master/0242-valid-anagram) |
| [0268-missing-number](https://github.com/shrustikaddu/DSA-practice/tree/master/0268-missing-number) |
| [0349-intersection-of-two-arrays](https://github.com/shrustikaddu/DSA-practice/tree/master/0349-intersection-of-two-arrays) |
| [0496-next-greater-element-i](https://github.com/shrustikaddu/DSA-practice/tree/master/0496-next-greater-element-i) |
| [0645-set-mismatch](https://github.com/shrustikaddu/DSA-practice/tree/master/0645-set-mismatch) |
## Linked List
|  |
| ------- |
| [0002-add-two-numbers](https://github.com/shrustikaddu/DSA-practice/tree/master/0002-add-two-numbers) |
## Math
|  |
| ------- |
| [0002-add-two-numbers](https://github.com/shrustikaddu/DSA-practice/tree/master/0002-add-two-numbers) |
| [0007-reverse-integer](https://github.com/shrustikaddu/DSA-practice/tree/master/0007-reverse-integer) |
| [0009-palindrome-number](https://github.com/shrustikaddu/DSA-practice/tree/master/0009-palindrome-number) |
| [0066-plus-one](https://github.com/shrustikaddu/DSA-practice/tree/master/0066-plus-one) |
| [0268-missing-number](https://github.com/shrustikaddu/DSA-practice/tree/master/0268-missing-number) |
## Recursion
|  |
| ------- |
| [0002-add-two-numbers](https://github.com/shrustikaddu/DSA-practice/tree/master/0002-add-two-numbers) |
## Two Pointers
|  |
| ------- |
| [0005-longest-palindromic-substring](https://github.com/shrustikaddu/DSA-practice/tree/master/0005-longest-palindromic-substring) |
| [0015-3sum](https://github.com/shrustikaddu/DSA-practice/tree/master/0015-3sum) |
| [0026-remove-duplicates-from-sorted-array](https://github.com/shrustikaddu/DSA-practice/tree/master/0026-remove-duplicates-from-sorted-array) |
| [0027-remove-element](https://github.com/shrustikaddu/DSA-practice/tree/master/0027-remove-element) |
| [0125-valid-palindrome](https://github.com/shrustikaddu/DSA-practice/tree/master/0125-valid-palindrome) |
| [0283-move-zeroes](https://github.com/shrustikaddu/DSA-practice/tree/master/0283-move-zeroes) |
| [0349-intersection-of-two-arrays](https://github.com/shrustikaddu/DSA-practice/tree/master/0349-intersection-of-two-arrays) |
## Binary Search
|  |
| ------- |
| [0033-search-in-rotated-sorted-array](https://github.com/shrustikaddu/DSA-practice/tree/master/0033-search-in-rotated-sorted-array) |
| [0035-search-insert-position](https://github.com/shrustikaddu/DSA-practice/tree/master/0035-search-insert-position) |
| [0268-missing-number](https://github.com/shrustikaddu/DSA-practice/tree/master/0268-missing-number) |
| [0349-intersection-of-two-arrays](https://github.com/shrustikaddu/DSA-practice/tree/master/0349-intersection-of-two-arrays) |
| [0493-reverse-pairs](https://github.com/shrustikaddu/DSA-practice/tree/master/0493-reverse-pairs) |
## Sorting
|  |
| ------- |
| [0015-3sum](https://github.com/shrustikaddu/DSA-practice/tree/master/0015-3sum) |
| [0169-majority-element](https://github.com/shrustikaddu/DSA-practice/tree/master/0169-majority-element) |
| [0217-contains-duplicate](https://github.com/shrustikaddu/DSA-practice/tree/master/0217-contains-duplicate) |
| [0242-valid-anagram](https://github.com/shrustikaddu/DSA-practice/tree/master/0242-valid-anagram) |
| [0268-missing-number](https://github.com/shrustikaddu/DSA-practice/tree/master/0268-missing-number) |
| [0349-intersection-of-two-arrays](https://github.com/shrustikaddu/DSA-practice/tree/master/0349-intersection-of-two-arrays) |
| [0645-set-mismatch](https://github.com/shrustikaddu/DSA-practice/tree/master/0645-set-mismatch) |
## String
|  |
| ------- |
| [0005-longest-palindromic-substring](https://github.com/shrustikaddu/DSA-practice/tree/master/0005-longest-palindromic-substring) |
| [0014-longest-common-prefix](https://github.com/shrustikaddu/DSA-practice/tree/master/0014-longest-common-prefix) |
| [0020-valid-parentheses](https://github.com/shrustikaddu/DSA-practice/tree/master/0020-valid-parentheses) |
| [0125-valid-palindrome](https://github.com/shrustikaddu/DSA-practice/tree/master/0125-valid-palindrome) |
| [0242-valid-anagram](https://github.com/shrustikaddu/DSA-practice/tree/master/0242-valid-anagram) |
| [0516-longest-palindromic-subsequence](https://github.com/shrustikaddu/DSA-practice/tree/master/0516-longest-palindromic-subsequence) |
## Trie
|  |
| ------- |
| [0014-longest-common-prefix](https://github.com/shrustikaddu/DSA-practice/tree/master/0014-longest-common-prefix) |
## Divide and Conquer
|  |
| ------- |
| [0169-majority-element](https://github.com/shrustikaddu/DSA-practice/tree/master/0169-majority-element) |
| [0493-reverse-pairs](https://github.com/shrustikaddu/DSA-practice/tree/master/0493-reverse-pairs) |
## Binary Indexed Tree
|  |
| ------- |
| [0493-reverse-pairs](https://github.com/shrustikaddu/DSA-practice/tree/master/0493-reverse-pairs) |
## Segment Tree
|  |
| ------- |
| [0493-reverse-pairs](https://github.com/shrustikaddu/DSA-practice/tree/master/0493-reverse-pairs) |
## Merge Sort
|  |
| ------- |
| [0493-reverse-pairs](https://github.com/shrustikaddu/DSA-practice/tree/master/0493-reverse-pairs) |
## Ordered Set
|  |
| ------- |
| [0493-reverse-pairs](https://github.com/shrustikaddu/DSA-practice/tree/master/0493-reverse-pairs) |
## Treap
|  |
| ------- |
| [0493-reverse-pairs](https://github.com/shrustikaddu/DSA-practice/tree/master/0493-reverse-pairs) |
## Simulation
|  |
| ------- |
| [1929-concatenation-of-array](https://github.com/shrustikaddu/DSA-practice/tree/master/1929-concatenation-of-array) |
## Bit Manipulation
|  |
| ------- |
| [0136-single-number](https://github.com/shrustikaddu/DSA-practice/tree/master/0136-single-number) |
| [0268-missing-number](https://github.com/shrustikaddu/DSA-practice/tree/master/0268-missing-number) |
| [0645-set-mismatch](https://github.com/shrustikaddu/DSA-practice/tree/master/0645-set-mismatch) |
## Counting
|  |
| ------- |
| [0169-majority-element](https://github.com/shrustikaddu/DSA-practice/tree/master/0169-majority-element) |
## Boyer–Moore Majority Vote Algorithm
|  |
| ------- |
| [0169-majority-element](https://github.com/shrustikaddu/DSA-practice/tree/master/0169-majority-element) |
## Dynamic Programming
|  |
| ------- |
| [0005-longest-palindromic-substring](https://github.com/shrustikaddu/DSA-practice/tree/master/0005-longest-palindromic-substring) |
| [0121-best-time-to-buy-and-sell-stock](https://github.com/shrustikaddu/DSA-practice/tree/master/0121-best-time-to-buy-and-sell-stock) |
| [0516-longest-palindromic-subsequence](https://github.com/shrustikaddu/DSA-practice/tree/master/0516-longest-palindromic-subsequence) |
## Prefix Sum
|  |
| ------- |
| [0238-product-of-array-except-self](https://github.com/shrustikaddu/DSA-practice/tree/master/0238-product-of-array-except-self) |
| [1480-running-sum-of-1d-array](https://github.com/shrustikaddu/DSA-practice/tree/master/1480-running-sum-of-1d-array) |
## Stack
|  |
| ------- |
| [0020-valid-parentheses](https://github.com/shrustikaddu/DSA-practice/tree/master/0020-valid-parentheses) |
| [0084-largest-rectangle-in-histogram](https://github.com/shrustikaddu/DSA-practice/tree/master/0084-largest-rectangle-in-histogram) |
| [0496-next-greater-element-i](https://github.com/shrustikaddu/DSA-practice/tree/master/0496-next-greater-element-i) |
| [0503-next-greater-element-ii](https://github.com/shrustikaddu/DSA-practice/tree/master/0503-next-greater-element-ii) |
## Monotonic Stack
|  |
| ------- |
| [0084-largest-rectangle-in-histogram](https://github.com/shrustikaddu/DSA-practice/tree/master/0084-largest-rectangle-in-histogram) |
| [0496-next-greater-element-i](https://github.com/shrustikaddu/DSA-practice/tree/master/0496-next-greater-element-i) |
| [0503-next-greater-element-ii](https://github.com/shrustikaddu/DSA-practice/tree/master/0503-next-greater-element-ii) |
## Manacher
|  |
| ------- |
| [0005-longest-palindromic-substring](https://github.com/shrustikaddu/DSA-practice/tree/master/0005-longest-palindromic-substring) |
## Bracket Sequences
|  |
| ------- |
| [0020-valid-parentheses](https://github.com/shrustikaddu/DSA-practice/tree/master/0020-valid-parentheses) |
## Range Minimum/Maximum Query
|  |
| ------- |
| [0084-largest-rectangle-in-histogram](https://github.com/shrustikaddu/DSA-practice/tree/master/0084-largest-rectangle-in-histogram) |
<!---LeetCode Topics End-->