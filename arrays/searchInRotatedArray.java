package arrays;

public class searchInRotatedArray {
    //Leetcoed #33 search in rotated sorted array Binary search use bianry search 
   class Solution {
    public int search(int[] nums, int target) {
        // Search from low to high, including both endpoints.
        int low = 0;
        int high = nums.length - 1;

        // Keep searching while there is at least one candidate.
        while (low <= high) {
            int mid = low + (high - low) / 2;

            // Check mid first so we can exclude it from the remaining search.
            if (nums[mid] == target) {
                return mid;
            }

            // At least one half is sorted. Check the left half first.
            // The <= includes the case where low and mid are the same index.
            if (nums[low] <= nums[mid]) {
                // Left half is sorted. Does the target fit in its range?
                if (nums[low] <= target && target < nums[mid]) {
                    high = mid - 1; // Keep the left half.
                } else {
                    low = mid + 1;  // Keep the right half.
                }
            } else {
                // Right half is sorted. Does the target fit in its range?
                if (nums[mid] < target && target <= nums[high]) {
                    low = mid + 1;  // Keep the right half.
                } else {
                    high = mid - 1; // Keep the left half.
                }
            }
        }

        return -1;
    }
    }// O log n time complexity, O 1 space complexity
}
