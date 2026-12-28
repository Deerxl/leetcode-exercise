package org.example.leetcode.classification;

import java.util.PriorityQueue;
import java.util.Queue;

public class HeapProblems {

    public static void main(String[] args) {
        HeapProblems problems = new HeapProblems();
        System.out.println(problems.findKthLargest(new int[]{3, 2, 1, 5, 6, 4}, 2));
    }

    /**
     * https://leetcode.com/problems/kth-largest-element-in-an-array/?envType=study-plan-v2&envId=top-interview-150
     * 215. Kth Largest Element in an Array
     * @param nums
     * @param k
     * @return
     */
    public int findKthLargest(int[] nums, int k) {
        if (k > nums.length) {
            return -1;
        }
        Queue<Integer> queue = new PriorityQueue<>((o1, o2) -> o2 - o1);
        for (int num : nums) {
            queue.offer(num);
        }
        int count = 0;
        while (count < k) {
            int item = queue.poll();
            count++;
            if (count == k) {
                return item;
            }
        }
        return -1;
    }
}
