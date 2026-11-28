package GreedyAlgorithm;

import java.util.Arrays;

public class NonOverlapping {
    public static int eraseOverlapIntervals(int[][] intervals){
        Arrays.sort(intervals, (a, b) ->
            Integer.compare(a[1], b[1])
        );

        int removed = 0;
        int lastEnd = intervals[0][1];

        for (int i = 1; i < intervals.length; i++) {

            int currentStart = intervals[i][0];
            int currentEnd = intervals[i][1];

            if (currentStart >= lastEnd) {
                lastEnd = currentEnd;
            } else {
                removed++;
            }
        }

        return removed;
    }
    public static void main(String[] args) {
        
    }
}
