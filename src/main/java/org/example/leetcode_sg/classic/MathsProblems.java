package org.example.leetcode_sg.classic;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class MathsProblems {

    public static void main(String[] args) {
        System.out.println(mySqrt(8));
    }

    /**
     * <a href="https://leetcode.com/problems/max-points-on-a-line/?envType=study-plan-v2&envId=top-interview-150">149. Max Points on a Line</a>
     * Given an array of points where points[i] = [xi, yi] represents a point on the X-Y plane, return the maximum number of points that lie on the same straight line.
     * @param points 1 <= points.length <= 300
     * points[i].length == 2
     * -104 <= xi, yi <= 104
     * All the points are unique.
     *                points = [[1,1],[3,2],[5,3],[4,1],[2,3],[1,4]]
     * @return
     */
    public int maxPoints(int[][] points) {
        Map<String, Integer> map = new HashMap<>();
        int result = 0;
        for (int i = 0; i < points.length; i++) {
            map.clear();
            int curMaxResult = 0;
            for (int j = i + 1; j < points.length; j++) {
                int x = points[i][0] - points[j][0];
                int y = points[i][1] - points[j][1];
                int gcd = findGcd(x, y);
                String key = x / gcd + "_" + y / gcd;
                int tmpResult = map.getOrDefault(key, 0) + 1;
                map.put(key, tmpResult);
                curMaxResult = Math.max(curMaxResult, tmpResult);
            }
            result = Math.max(result, curMaxResult + 1);
        }
        return result;
    }

    int findGcd(int x, int y) {
        while (y != 0) {
            int tmp = y;
            y = x % y;
            x = tmp;
        }
        return x;
    }



    /**
     * <a href="https://leetcode.com/problems/powx-n/?envType=study-plan-v2&envId=top-interview-150">50. Pow(x, n)</a>
     * Implement pow(x, n), which calculates x raised to the power n (i.e., xn).
     * @param x -100.0 < x < 100.0
     * @param n -231 <= n <= 231-1 Either x is not zero or n > 0.
     * @return
     */
    public double myPow(double x, int n) {
        if (x == 1 || n == 0) {
            return 1;
        }
        if (x == -1) {
            return n % 2 == 0 ? 1 : -1;
        }
        if (n == 1) {
            return x;
        }
        boolean negative = n < 0;
        long absN = Math.abs((long)n);
        double result = myPow(x, (int) (absN / 2));
        result = result * result;
        if (absN % 2 == 1) {
            result *= x;
        }
        return negative ? 1 / result : result;
    }

    /**
     * <a href="https://leetcode.com/problems/sqrtx/?envType=study-plan-v2&envId=top-interview-150">69. Sqrt(x)</a>
     * @param x 0 <= x <= 231 - 1
     * @return
     */
    public static int mySqrt(int x) {
        int low = 0, high = x;
        int mid = 0;
        while (low <= high) {
            mid = low + (high - low) / 2;
            long result = (long) mid * mid;
            if (result == x) {
                return mid;
            }
            if (result > x) {
                high = mid - 1;
            } else {
                low = mid + 1;
                if ((long) low * low > x) {
                    return mid;
                }
            }
        }
        return mid;
    }

    /**
     * <a href="https://leetcode.com/problems/factorial-trailing-zeroes/?envType=study-plan-v2&envId=top-interview-150">172. Factorial Trailing Zeroes</a>
     * Given an integer n, return the number of trailing zeroes in n!.
     *
     * Note that n! = n * (n - 1) * (n - 2) * ... * 3 * 2 * 1.
     * @param n 0 <= n <= 104
     * @return
     */
    public int trailingZeroes(int n) {
        if (n == 0) {
            return 0;
        }

        return n / 5 + trailingZeroes(n / 5);
    }

    /**
     * <a href="https://leetcode.com/problems/plus-one/?envType=study-plan-v2&envId=top-interview-150">66. Plus One</a>
     * @param digits 1 <= digits.length <= 100
     * @return
     */
    public int[] plusOne(int[] digits) {
        int add = 0;
        for (int i = digits.length - 1; i >= 0; i--) {
             int sum = add + digits[i];
             if (i == digits.length - 1) {
                 sum += 1;
             }
             digits[i] = sum % 10;
             add = sum / 10;
        }

        if (add == 1) {
            int[] result = new int[digits.length + 1];
            result[0] = 1;
            for (int i = 0; i < digits.length; i++) {
                result[i + 1] = digits[i];
            }
            return result;
        }

        return digits;
    }

    /**
     * <a href="https://leetcode.com/problems/palindrome-number/?envType=study-plan-v2&envId=top-interview-150">9. Palindrome Number</a>
     *
     * @param x
     * @return
     */
    public boolean isPalindrome(int x) {
        if (x < 0) {
            return false;
        }
        if (x / 10 == 0) {
            return true;
        }
        int n = 0;
        int ori = x;
        while (x > 0) {
            n *= 10;
            n += x % 10;
            x /= 10;
        }
        return n == ori;
    }
}
