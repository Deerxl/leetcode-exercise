package org.example.leetcode.classification;

import org.example.leetcode_sg.common.ListNode;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

public class HeapProblems {

    public static void main(String[] args) {
        HeapProblems problems = new HeapProblems();
        System.out.println(problems.findKthLargest(new int[]{3, 2, 1, 5, 6, 4}, 2));
    }


    /**
     * <a href="https://leetcode.com/problems/find-k-pairs-with-smallest-sums/?envType=study-plan-v2&envId=top-interview-150">373. Find K Pairs with Smallest Sums</a>
     * @param nums1
     * @param nums2
     * @param k
     * @return
     */
    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        List<List<Integer>> result = new ArrayList<>();
        Queue<List<Integer>> queue = new PriorityQueue<>((o1, o2) -> (o1.get(0) + o1.get(1)) - (o2.get(0) + o2.get(1)));
        for (int i = 0; i < nums1.length; i++) {
            List<Integer> list = new ArrayList<>();
            list.add(nums1[i]);
            list.add(nums2[0]);
            list.add(0);
            queue.offer(list);
        }

        while (k > 0 && !queue.isEmpty()) {
            List<Integer> list = queue.poll();
            result.add(list.subList(0, 2));
            if (list.get(2) < nums2.length - 1) {
                List<Integer> newList = new ArrayList<>();
                newList.add(list.get(0));
                newList.add(nums2[list.get(2) + 1]);
                newList.add(list.get(2) + 1);

                queue.offer(newList);
            }
            k--;
        }

        return result;
    }

    /**
     * <a href="https://leetcode.com/problems/kth-largest-element-in-an-array/?envType=study-plan-v2&envId=top-interview-150">215. Kth Largest Element in an Array</a>
     *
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
