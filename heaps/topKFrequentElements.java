package heaps;

import java.util.*;
//Leetcode 347 : top K frequent elements 
public class topKFrequentElements {
    class Solution {
        public int[] topKFrequent(int[] nums, int k) {
        // Start here: Count with a HashMap. Bucket distinct values by frequency (1 to n), then scan buckets from high to low until you collect k. Compare with a size-k min-heap.
        Map<Integer, Integer> map = new HashMap<>(); 
        // MIN HEAP bc lambda 
        PriorityQueue<Integer> heap = new PriorityQueue<>((a, b) -> map.get(a) - map.get(b));
            int[] result = new int[k]; 

    
            for(int i = 0; i < nums.length; i++) {
                map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
            }
            // only keep K most frequent 
            for(int key : map.keySet()) {
                heap.add(key);
                if(heap.size() > k) {
                    heap.remove(); 
                }

            }
        return result;
    } // time complexity = O(n log k), Space complexity = O(n + k); 
}
}


// public class MinHeapExample {
//     public static void main(String[] args) {
//         PriorityQueue<Integer> minHeap = new PriorityQueue<>();

//         minHeap.add(10);
//         minHeap.add(5);
//         minHeap.add(20);
//         minHeap.add(1);

//         System.out.println("Top element: " + minHeap.peek()); // 1
//         System.out.println("Removed: " + minHeap.remove());   // 1
//         System.out.println("New top: " + minHeap.peek());     // 5

//         while (!minHeap.isEmpty()) {
//             System.out.print(minHeap.remove() + " "); // 5 10 20
//         }
//     }

