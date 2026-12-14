import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//Leetcode #56 Merge Intervals
class Solution {
    public int[][] merge(int[][] intervals) {
        if (intervals.length == 0) {
            return intervals;
        }

        // Sort intervals by their start times. 
        // lambda expression is used to compare the
        //  first element of each interval.
        Arrays.sort(intervals, (first, second) -> Integer.compare(first[0], second[0]));

        int currentStart = intervals[0][0];
        int currentEnd = intervals[0][1];
        List<int[]> merged = new ArrayList<>();

        for (int i = 1; i < intervals.length; i++) {
            int nextStart = intervals[i][0];
            int nextEnd = intervals[i][1];

            if (nextStart <= currentEnd) {
                currentEnd = Math.max(currentEnd, nextEnd);
            } else {
                merged.add(new int[] {currentStart, currentEnd});
                currentStart = nextStart;
                currentEnd = nextEnd;
            }
        }

        merged.add(new int[] {currentStart, currentEnd});
        return merged.toArray(new int[merged.size()][]);
    }
}