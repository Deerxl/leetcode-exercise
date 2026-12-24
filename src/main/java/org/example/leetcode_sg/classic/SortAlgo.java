package org.example.leetcode_sg.classic;

import java.util.*;

public class SortAlgo {


    /**
     * https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/description/?envType=study-plan-v2&envId=top-interview-150
     * 153. Find Minimum in Rotated Sorted Array
     * @param nums
     * @return
     */
    public int findMin(int[] nums) {
        int left = 0, right = nums.length - 1;
        if (nums[left] <= nums[right]) {
            return nums[0];
        }

        int mid = left;
        while (left <= right) {
            mid = left + (right - left) / 2;
            if (mid > 0 && nums[mid] < nums[mid - 1]) {
                return nums[mid];
            }
            if (nums[mid] >= nums[left] && nums[mid] > nums[right]) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }

        }
        return -1;
    }

    /**
     * https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/description/?envType=study-plan-v2&envId=top-interview-150
     * 34. Find First and Last Position of Element in Sorted Array
     * @param nums
     * @param target
     * @return
     */
    public int[] searchRange(int[] nums, int target) {

        return searchRange(nums, 0, nums.length - 1, target);
    }

    public int[] searchRange(int[] nums, int left, int right, int target) {
        int mid = 0;
        int point1 = -1, point2 = -1;
        while (left <= right) {
            mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                point1 = mid;
                point2 = mid;

                int i = left, j = mid - 1, tmpMid = i;
                while (i <= j) {
                    tmpMid = i + (j - i) / 2;
                    if (nums[tmpMid] == target) {
                        point1 = tmpMid;
                        j = tmpMid - 1;
                    } else {
                        i = tmpMid + 1;
                    }
                }

                i = mid + 1;
                j = right;
                tmpMid = i;
                while (i <= j) {
                    tmpMid = i + (j - i) / 2;
                    if (nums[tmpMid] == target) {
                        point2 = tmpMid;
                        i = tmpMid + 1;
                    } else {
                        j = tmpMid - 1;
                    }
                }

                break;
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return new int[]{point1, point2};
    }


    /**
     * https://leetcode.com/problems/search-in-rotated-sorted-array/?envType=study-plan-v2&envId=top-interview-150
     * 33. Search in Rotated Sorted Array
     * @param nums 1 <= nums.length <= 5000
     * -104 <= nums[i] <= 104
     * All values of nums are unique.
     * @param target
     * @return
     */
    public int search(int[] nums, int target) {
        int left = 0, right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                return mid;
            }
            if (nums[left] <= nums[mid]) {
                if (target < nums[mid] && target >= nums[left]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } else {
                if (target > nums[mid] && target <= nums[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }
        return -1;
    }


    /**
     * https://leetcode.com/problems/find-peak-element/?envType=study-plan-v2&envId=top-interview-150
     * 162. Find Peak Element
     *
     * 1 <= nums.length <= 1000
     * -231 <= nums[i] <= 231 - 1
     * nums[i] != nums[i + 1] for all valid i.
     * You must write an algorithm that runs in O(log n) time.
     */
    public int findPeakElement(int[] nums) {
        if (nums.length == 1) {
            return 0;
        }
        int left = 0, right = nums.length - 1;
        if (nums[left] > nums[left + 1]) {
            return left;
        }
        if (nums[right] > nums[right - 1]) {
            return right;
        }
        left++;
        right--;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] > nums[mid - 1] && nums[mid] > nums[mid + 1]) {
                return mid;
            } else if (nums[mid] > nums[mid - 1] && nums[mid] < nums[mid + 1]) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return left;
    }

    /**
     * https://leetcode.com/problems/search-a-2d-matrix/?envType=study-plan-v2&envId=top-interview-150
     * 74. Search a 2D Matrix
     * @param matrix
     * @param target
     * @return
     */
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length, n = matrix[0].length;
        int i = 0, j = m - 1;
        while (i <= j) {
            int mid = i + (j - i) / 2;
            if (matrix[mid][n - 1] == target) {
                return true;
            } else if (matrix[mid][n - 1] < target) {
                i = mid + 1;
            } else {
                j = mid - 1;
            }
        }

        if (i < 0 || i >= m) {
            return false;
        }
        int left = 0, right = n - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (matrix[i][mid] == target) {
                return true;
            } else if (matrix[i][mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return false;
    }



    /**
     * 35. Search Insert Position
     * https://leetcode.com/problems/search-insert-position/?envType=study-plan-v2&envId=top-interview-150
     * Given a sorted array of distinct integers and a target value, return the index if the target is found. If not, return the index where it would be if it were inserted in order.
     *
     * You must write an algorithm with O(log n) runtime complexity.
     * @param nums
     * @param target
     * @return
     */
    public int searchInsert(int[] nums, int target) {
        int left = 0, right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                return mid;
            }

            if (target < nums[mid]) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }
}
