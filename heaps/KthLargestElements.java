package heaps;

import java.util.PriorityQueue;
//Leetcode #215 Kth Largest Element in an Array
public class KthLargestElements {
    class Solution {
    public int findKthLargest(int[] nums, int k) {
       // Keep a size-k min-heap. Its smallest retained element is the kth largest. As a follow-up, partition toward sorted index n−k with Quickselect.

        PriorityQueue<Integer> minHeap = new PriorityQueue<>();  
        for(int i = 0; i < nums.length; i++) {
            minHeap.add(nums[i]);
            if(minHeap.size() > k) {
                minHeap.remove(); 
            }
        }
        return minHeap.peek(); 
    }
} // time complexity = O(n log k), Space complexity = O(k);  
}
