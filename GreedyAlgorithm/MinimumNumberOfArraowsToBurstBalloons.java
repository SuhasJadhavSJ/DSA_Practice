package GreedyAlgorithm;

import java.util.Arrays;

public class MinimumNumberOfArraowsToBurstBalloons {
    public static int findMinArraowShots(int[][] points){
        int arraows = 1;
        int arraowPosition= points[0][1];

        if(points.length ==0){
            return 0;
        }

        Arrays.sort(points,(a,b)-> Integer.compare(a[1],b[1]));

        for(int i=0; i<points.length; i++){
            int currentStart = points[i][0];

            if(currentStart>arraowPosition){
                arraows++;
                arraowPosition = points[i][1];
            }
        }

        return arraows;
    }
    public static void main(String[] args) {
        int[][] pointers = {
            {1,6},
            {2,8},
            {7,12},
            {10,16}
        };

        System.out.println(findMinArraowShots(pointers));
    }
}
