package GreedyAlgorithm;

import java.util.Arrays;

public class ActivitySelection {
    public static int activitySelection(int[] start, int[] finish){
        int n = start.length;

        Integer[] activities = new Integer[n];

        for(int i=0; i<n; i++){
            activities[i] = i;
        }

        Arrays.sort(activities,(a,b)-> Integer.compare(finish[a], finish[b]));

        int count = 0;
        int lastFinish = -1;

        for(int i=0; i<n; i++){
            int index = activities[i];

            if (start[index] >= lastFinish) {
                count++;
                lastFinish = finish[index];
            }
        }
        return count;
    }
    public static void main(String[] args) {
        int[]start  = {5, 1, 3, 0, 5, 8};
        int[]finish = {7, 2, 4, 6, 9, 9};

        System.out.println(activitySelection(start, finish));
    }
}
