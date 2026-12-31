package org.example.leetcode_sg.classic;

import java.util.List;

public class MultiDimensionalDpProblems {



    /**
     * <a href="https://leetcode.com/problems/unique-paths-ii/?envType=study-plan-v2&envId=top-interview-150">63. Unique Paths II</a>
     * @param obstacleGrid
     * @return
     */
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;
        obstacleGrid[0][0] = obstacleGrid[0][0] == 1 ? 0 : 1;
        for (int i = 1; i < m; i++) {
            obstacleGrid[i][0] = obstacleGrid[i][0] == 1 ? 0 : obstacleGrid[i - 1][0];
        }
        for (int j = 1; j < n; j++) {
            obstacleGrid[0][j] = obstacleGrid[0][j] == 1 ? 0 : obstacleGrid[0][j - 1];
        }
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                obstacleGrid[i][j] = obstacleGrid[i][j] == 1 ? 0 : (obstacleGrid[i][j - 1] + obstacleGrid[i - 1][j]);
            }
        }
        return obstacleGrid[m - 1][n - 1];
    }

    /**
     * <a href="https://leetcode.com/problems/minimum-path-sum/?envType=study-plan-v2&envId=top-interview-150">64. Minimum Path Sum</a>
     * Given a m x n grid filled with non-negative numbers, find a path from top left to bottom right, which minimizes the sum of all numbers along its path.
     *
     * Note: You can only move either down or right at any point in time.
     *
     * @param grid
     * m == grid.length
     * n == grid[i].length
     * 1 <= m, n <= 200
     * 0 <= grid[i][j] <= 200
     * @return
     */
    public int minPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (i > 0 && j > 0) {
                    grid[i][j] += Math.min(grid[i][j - 1], grid[i - 1][j]);
                } else if (i > 0) {
                    grid[i][j] += grid[i - 1][j];
                } else if (j > 0) {
                    grid[i][j] += grid[i][j - 1];
                }
            }
        }
        return grid[m - 1][n - 1];
    }

    /**
     * <a href="https://leetcode.com/problems/triangle/?envType=study-plan-v2&envId=top-interview-150">120. Triangle</a>
     * @param triangle 1 <= triangle.length <= 200
     * triangle[0].length == 1
     * triangle[i].length == triangle[i - 1].length + 1
     * -104 <= triangle[i][j] <= 104
     * @return
     */
    public int minimumTotal(List<List<Integer>> triangle) {
        int[] lastDp = new int[triangle.size()];
        int[] curDp = new int[triangle.size()];
        lastDp[0] = triangle.get(0).get(0);
        int result = Integer.MAX_VALUE;
        for (int i = 1; i < triangle.size(); i++) {
            for (int j = 0; j < triangle.get(i).size(); j++) {
                if (j == 0) {
                    curDp[j] = lastDp[j] + triangle.get(i).get(j);
                } else if (j == triangle.get(i).size() - 1) {
                    curDp[j] = lastDp[j - 1] + triangle.get(i).get(j);
                    lastDp[j - 1] = curDp[j - 1];
                    lastDp[j] = curDp[j];
                } else {
                    curDp[j] = Math.min(lastDp[j], lastDp[j - 1]) + triangle.get(i).get(j);
                    lastDp[j - 1] = curDp[j - 1];
                }
            }
        }

        for (int cur : lastDp) {
            result = Math.min(result, cur);
        }

        return result;
    }

}
