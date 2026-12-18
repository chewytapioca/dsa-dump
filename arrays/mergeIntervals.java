package arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// Leetcode #56 Merge Intervals
public class mergeIntervals {

    public static void main(String[] args) {
        mergeIntervals solution = new mergeIntervals();             // make an object so we can call merge
        int[][] intervals = {{9, 10}, {5, 7}, {2, 3}, {1, 5}};      // test input, deliberately unsorted
        int[][] result = solution.merge(intervals);                 // run the algorithm
        System.out.println(Arrays.deepToString(result));            // prints [[1, 7], [9, 10]]
    }

    public int[][] merge(int[][] intervals) {
        if (intervals.length == 0) return intervals;                // no intervals: nothing to merge (avoids intervals[0] crashing)

        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0])); // sort by start time so overlapping intervals end up next to each other

        int currentStart = intervals[0][0];                         // start of the interval we're building
        int currentEnd = intervals[0][1];                           // end of the interval we're building
        List<int[]> merged = new ArrayList<>();                     // finished intervals go here

        for (int i = 1; i < intervals.length; i++) {                // look at each remaining interval in sorted order
            int nextStart = intervals[i][0];                        // start of the interval we're checking
            int nextEnd = intervals[i][1];                          // end of the interval we're checking

            if (nextStart <= currentEnd) {                          // it starts before ours ends, so they overlap
                currentEnd = Math.max(currentEnd, nextEnd);         // stretch our end, using max in case it sits fully inside ours
            } else {                                                // gap between them, so ours is finished
                merged.add(new int[] {currentStart, currentEnd});   // save the finished interval
                currentStart = nextStart;                           // start building from the new interval
                currentEnd = nextEnd;
            }
        }

        merged.add(new int[] {currentStart, currentEnd});           // the last interval never hits the else branch, so save it here
        return merged.toArray(new int[merged.size()][]);            // turn the List into the int[][] the problem expects
    }
}

// Time:  O(n log n). The sort dominates; the loop is O(n).
// Space: O(n) for the merged list (plus the sort's own working space).