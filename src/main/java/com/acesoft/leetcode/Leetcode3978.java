package com.acesoft.leetcode;

/*
 * https://leetcode.com/problems/unique-middle-element
 *
 * You are given an integer array nums of odd length n.
 *
 * Return true if the middle element of nums appears exactly once in the array. Otherwise return
 * false.
 *
 * Example 1:
 * Input: nums = [1,2,3]
 * Output: true
 * Explanation:
 * The middle element of nums is 2, which appears exactly once.
 * Thus, the answer is true.
 *
 * Example 2:
 * Input: nums = [1,2,2]
 * Output: false
 * Explanation:
 * The middle element of nums is 2, which appears twice.
 * Thus, the answer is false.
 *
 * Constraints:
 * 1 <= n == nums.length <= 100
 * n is odd.
 * 1 <= nums[i] <= 100
 */
public final class Leetcode3978 {

  public boolean isMiddleElementUnique(final int[] nums) {
    if (nums.length == 1) {
      return true;
    }
    final int middleElementNumberIndex = (nums.length - 1) / 2;
    final int middleElementNumber = nums[middleElementNumberIndex];
    int i = 0;
    for (final int num : nums) {
      if (num == middleElementNumber && i != middleElementNumberIndex) {
        return false;
      }
      i++;
    }
    return true;
  }
}
