package arrays;
import java.util.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

// Leetcode #56 mergeIntervals 
public class mergeIntervals {
    public static void main(String[] args) {
        mergeIntervals solution = new mergeIntervals();
        int[][] intervals = {{9, 10}, {5, 7}, {2, 3}, {1, 5}};
        int[][] result = solution.merge(intervals);
        System.out.println(Arrays.deepToString(result));
    }

    public int[][] merge(int[][] intervals) {
        if (intervals.length == 0) {
            return intervals;
        }

        Arrays.sort(intervals, new Comparator<int[]>() {
            public int compare(int[] first, int[] second) {
                if (first[0] < second[0]) {
                    return -1;
                } else if (first[0] > second[0]) {
                    return 1;
                } else {
                    return 0;
                }
            }
        });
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
