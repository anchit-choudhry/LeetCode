package com.acesoft.leetcode;

/*
 * https://leetcode.com/problems/sum-of-integers-with-maximum-digit-range
 *
 * You are given an integer array nums.
 *
 * The digit range of an integer is defined as the difference between its largest digit and smallest
 * digit.
 *
 * For example, the digit range of 5724 is 7 - 2 = 5.
 *
 * Return the sum of all integers in nums whose digit range is equal to the maximum digit range
 * among all integers in the array.
 *
 * Example 1:
 * Input: nums = [5724,111,350]
 * Output: 6074
 * Explanation:
 * i	nums[i]	Largest	Smallest	Digit Range
 * 0	5724	7	2	5
 * 1	111	1	1	0
 * 2	350	5	0	5
 *
 * The maximum digit range is 5. The integers with this digit range are 5724 and 350, so the answer
 * is 5724 + 350 = 6074.
 *
 * Example 2:
 * Input: nums = [90,900]
 * Output: 990
 * Explanation:
 * i	nums[i]	Largest	Smallest	Digit Range
 * 0	90	9	0	9
 * 1	900	9	0	9
 * The maximum digit range is 9. Both integers have this digit range, so the answer is
 * 90 + 900 = 990.
 *
 * Constraints:
 * 1 <= nums.length <= 100
 * 10 <= nums[i] <= 10^5
 */
public final class LeetCode3982 {

  public int maxDigitRange(final int[] nums) {
    int sum = 0;
    int tempNum = 0;
    int rem = 0;
    int max = 0;
    int min = 0;
    int currentMax = -1;
    int newMax = -1;
    for (final int num : nums) {
      tempNum = num;
      max = Integer.MIN_VALUE;
      min = Integer.MAX_VALUE;
      while (tempNum != 0) {
        rem = tempNum % 10;
        tempNum /= 10;
        if (rem < min && min != -1) {
          min = rem;
        }
        if (rem > max) {
          max = rem;
        }
      }
      newMax = max - min;
      if (newMax == currentMax) {
        sum += num;
      } else if (newMax > currentMax) {
        currentMax = newMax;
        sum = num;
      }
    }
    return sum;
  }
}
