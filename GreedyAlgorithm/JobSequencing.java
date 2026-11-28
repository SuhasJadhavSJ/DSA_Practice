package GreedyAlgorithm;

import java.util.Arrays;

public class JobSequencing {
    public static int[] jobSequencing(int[] deadline, int[]profits){

        int n = deadline.length;

        Integer[] jobs = new Integer[n];

        for(int i=0; i<n; i++){
            jobs[i] = i;
        }

        Arrays.sort(jobs,(a,b)-> Integer.compare(profits[b], profits[a]));

        int maxDeadLine = 0;

        for(int i=0; i<n; i++){
            maxDeadLine = Math.max(maxDeadLine, deadline[i]);
        }

        boolean[] slots = new boolean[maxDeadLine + 1];

        int count = 0;
        int totalProfit = 0;

        // Schedule Jobs :
        for(int i=0; i<n; i++){
            int jobIndex = jobs[i];

            for(int j= deadline[jobIndex]; j >= 1; j--){
                if(!slots[j]){
                    slots[j] = true;
                    count++;

                    totalProfit += profits[jobIndex];
                    break;
                }
            }
        }
        return new int[]{count,totalProfit};
    }
    public static void main(String[] args) {
        int[] deadline = {2, 1, 2, 1, 3};
        int[] profit   = {100, 50, 10, 20, 30};

        System.out.println(Arrays.toString(jobSequencing(deadline, profit)));
    }
}
