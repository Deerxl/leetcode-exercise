package org.example.leetcode.classification;

public class BitManipulation {

    public static void main(String[] args) {
        System.out.println(rangeBitwiseAnd(2147483646, 2147483647));
    }

    /**
     * <a href="https://leetcode.com/problems/bitwise-and-of-numbers-range/?envType=study-plan-v2&envId=top-interview-150">201. Bitwise AND of Numbers Range</a>
     * Given two integers left and right that represent the range [left, right], return the bitwise AND of all numbers in this range, inclusive.
     * @param left
     * @param right
     * @return
     */
    public static int rangeBitwiseAnd(int left, int right) {
        int count = 0;
        while (left != right) {
            left >>= 1;
            right >>= 1;
            count++;
        }

        return left << count;
    }

    /**
     * <a href="https://leetcode.com/problems/single-number-ii/?envType=study-plan-v2&envId=top-interview-150">137. Single Number II</a>
     * Given an integer array nums where every element appears three times except for one, which appears exactly once. Find the single element and return it.
     *
     * You must implement a solution with a linear runtime complexity and use only constant extra space.
     * @param nums 1 <= nums.length <= 3 * 104
     * @return
     */
    public static int singleNumber2(int[] nums) {
        int result = 0;
        for (int i = 0; i < 32; i++) {
            int sum = 0;
            for (int num : nums) {
                sum += (num >> i) & 1;
            }
            result |= ((sum % 3) << i);
        }
        return result;
    }

    public static int singleNumber3(int[] nums) {
        int ones = 0, twos = 0;
        for (int num : nums) {
            ones = (ones ^ num) & ~twos;
            twos = (twos ^ num) & ~ones;
        }
        return ones;
    }

    /**
     * <a href="https://leetcode.com/problems/single-number/?envType=study-plan-v2&envId=top-interview-150">136. Single Number</a>
     * Given a non-empty array of integers nums, every element appears twice except for one. Find that single one.
     *
     * You must implement a solution with a linear runtime complexity and use only constant extra space.
     * @param nums 1 <= nums.length <= 3 * 104, Each element in the array appears twice except for one element which appears only once.
     * @return
     */
    public int singleNumber(int[] nums) {
        int result = nums[0];
        for (int i = 1; i < nums.length; i++) {
            result ^= nums[i];
        }

        return result;
    }

    /**
     * <a href="https://leetcode.com/problems/number-of-1-bits/?envType=study-plan-v2&envId=top-interview-150">191. Number of 1 Bits</a>
     * Given a positive integer n, write a function that returns the number of set bits in its binary representation (also known as the Hamming weight).
     * @param n
     * @return
     */
    public int hammingWeight(int n) {
        int result = 0;
        while (n > 0) {
            if ((n & 1) == 1) {
                result++;
            }
            n >>= 1;
        }

        return result;
    }

    /**
     * <a href="https://leetcode.com/problems/reverse-bits/description/?envType=study-plan-v2&envId=top-interview-150">190. Reverse Bits</a>
     * @param n
     * @return
     */
    public static int reverseBits(int n) {
        int result = 0;
        for (int i = 0; i < 32; i++) {
            result <<= 1;
            result |= (n & 1);
            n >>= 1;
        }
        return result;
    }

    /**
     * <a href="https://leetcode.com/problems/add-binary/?envType=study-plan-v2&envId=top-interview-150">67. Add Binary</a>
     * @param a
     * @param b
     * @return
     */
    public String addBinary(String a, String b) {
        int i = a.length() - 1;
        int j = b.length() - 1;
        StringBuffer stringBuffer = new StringBuffer();
        int add = 0;
        while (i >= 0 && j >= 0) {
            int num1 = a.charAt(i) - '0';
            int num2 = b.charAt(j) - '0';
            int sum = num1 + num2 + add;
            stringBuffer.append(sum % 2);
            add = sum / 2;
            i--;
            j--;
        }

        while (i >= 0) {
            int num1 = a.charAt(i) - '0';
            int sum = num1 + add;
            stringBuffer.append(sum % 2);
            add = sum / 2;
            i--;
        }

        while (j >= 0) {
            int num2 = b.charAt(j) - '0';
            int sum = num2 + add;
            stringBuffer.append(sum % 2);
            add = sum / 2;
            j--;
        }

        if (add > 0) {
            stringBuffer.append(1);
        }

        return stringBuffer.reverse().toString();
    }
}
