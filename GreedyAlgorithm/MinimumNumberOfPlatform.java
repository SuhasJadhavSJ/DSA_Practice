package GreedyAlgorithm;

import java.util.Arrays;

public class MinimumNumberOfPlatform {
    public static int findPlatforms(int[] arraival, int[] departure){
        Arrays.sort(arraival);
        Arrays.sort(departure);

        int n = arraival.length;

        int i = 1;
        int j = 0;

        int platform = 1;
        int maxPlatform = 1;

        while (i < n && j < n) {
            if (arraival[i]<=departure[j]) {
                platform++;
                maxPlatform = Math.max(platform, maxPlatform);
                i++;
            }else{
                platform--;
                j++;
            }
        }
        return  maxPlatform;
    }
    public static void main(String[] args) {
        int[] arrival = {900, 940, 950, 1100, 1500, 1800};
        int[] departure = {910, 1200, 1120, 1130, 1900, 2000};

        System.out.println(findPlatforms(arrival, departure));
    }
}
