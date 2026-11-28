package GreedyAlgorithm;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergeIntervals {
    public static int[][] merge(int[][] intervals){
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0], b[0]));

        List<int[]> merged = new ArrayList<>();

        for(int i=0; i<intervals.length; i++){
            int start = intervals[i][0];
            int end = intervals[i][1];

            if(merged.isEmpty() || merged.get(merged.size()-1)[1]<start){
                merged.add(new int[]{start,end});
            }else{
                int[] last = merged.get(merged.size() -1);

                last[1] = Math.max(last[1], end);
            }
        }
        return merged.toArray(new int[merged.size()][]);
    }
    public static void main(String[] args) {
        int[][] intervals = {{1,3},{2,6},{8,10},{15,18}};

        System.out.println(Arrays.deepToString(intervals));
    }
}
