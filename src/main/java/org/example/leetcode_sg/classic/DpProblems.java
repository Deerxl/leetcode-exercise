package org.example.leetcode_sg.classic;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DpProblems {


    /**
     * <a href="https://leetcode.com/problems/longest-increasing-subsequence/?envType=study-plan-v2&envId=top-interview-150">300. Longest Increasing Subsequence</a>
     * Given an integer array nums, return the length of the longest strictly increasing subsequence.
     * @param nums 1 <= nums.length <= 2500
     * -104 <= nums[i] <= 104
     * @return
     */
    public int lengthOfLIS(int[] nums) {
        int[] dp = new int[nums.length];
        Arrays.fill(dp, 1);
        int result = 1;
        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[j] < nums[i] && dp[j] + 1 > dp[i]) {
                    dp[i] = dp[j] + 1;
                }
            }
            result = Math.max(result, dp[i]);
        }
        return result;
    }

    public int lengthOfLISBIT(int[] nums) {
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            if (list.isEmpty() || num > list.get(list.size() - 1)) {
                list.add(num);
            } else {
                int left = 0, right = list.size() - 1;
                while (left <= right) {
                    int mid = left + (right - left) / 2;
                    if (list.get(mid) == num) {
                        break;
                    } else if (list.get(mid) < num) {
                        left = mid + 1;
                    } else {
                        if (mid == left || list.get(mid - 1) < num) {
                            list.set(mid, num);
                        } else {
                            right = mid - 1;
                        }
                    }
                }
            }
        }

        return list.size();
    }

    /**
     * <a href="https://leetcode.com/problems/coin-change/?envType=study-plan-v2&envId=top-interview-150">322. Coin Change</a>
     * You are given an integer array coins representing coins of different denominations and an integer amount representing a total amount of money.
     *
     * Return the fewest number of coins that you need to make up that amount. If that amount of money cannot be made up by any combination of the coins, return -1.
     *
     * You may assume that you have an infinite number of each kind of coin.
     * @param coins 1 <= coins.length <= 12
     * 1 <= coins[i] <= 231 - 1
     * @param amount 0 <= amount <= 104
     * @return
     */
    public int coinChange(int[] coins, int amount) {
        if (amount == 0) {
            return 0;
        }
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1);
        dp[0] = 0;
        for (int i = 1; i <= amount; i++) {
            for (int coin : coins) {
                if (i - coin >= 0 && dp[i - coin] <= amount) {
                    dp[i] = Math.min(dp[i], dp[i - coin] + 1);
                }
            }
        }

        return dp[amount] <= amount ? dp[amount] : -1;
    }



    /**
     * <a href="https://leetcode.com/problems/word-break/?envType=study-plan-v2&envId=top-interview-150">139. Word Break</a>
     * @param s
     *  1 <= s.length <= 300
     * @param wordDict  1 <= wordDict.length <= 1000
     *      * 1 <= wordDict[i].length <= 20
     *      * s and wordDict[i] consist of only lowercase English letters.
     *     All the strings of wordDict are unique.
     * @return
     */
    public boolean wordBreak(String s, List<String> wordDict) {
        boolean[] dp = new boolean[s.length() + 1];
        dp[0] = true;
        for (int i = 0; i < s.length(); i++) {
            if (!dp[i]) {
                continue;
            }
            for (String word : wordDict) {
                if (s.startsWith(word, i)) {
                    dp[i + word.length()] = true;
                }
            }
        }
        return dp[s.length()];
    }

    /**
     * <a href="https://leetcode.com/problems/house-robber/?envType=study-plan-v2&envId=top-interview-150">198. House Robber</a>
     * @param nums 1 <= nums.length <= 100
     * 0 <= nums[i] <= 400
     * @return
     */
    public int rob(int[] nums) {
        int last1 = nums[0];
        int last2 = 0;
        int cur = last1;
        for (int i = 1; i < nums.length; i++) {
            cur = Math.max(last1, last2 + nums[i]);
            last2 = last1;
            last1 = cur;
        }
        return cur;
    }


    /**
     * <a href="https://leetcode.com/problems/climbing-stairs/?envType=study-plan-v2&envId=top-interview-150">70. Climbing Stairs</a>
     * You are climbing a staircase. It takes n steps to reach the top.
     *
     * Each time you can either climb 1 or 2 steps. In how many distinct ways can you climb to the top?
     * @param n
     * @return
     */
    public int climbStairs(int n) {
        int last2 = 1;
        int last1 = 1;
        int cur = last1;
        for (int i = 2; i <= n; i++) {
            cur = last1 + last2;
            last2 = last1;
            last1 = cur;
        }
        return cur;
    }
}
