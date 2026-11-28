package BackTracking;

import java.util.Arrays;

public class HouseRobbing {
    public static int rob(int[] houses){
        int dp[] = new int[houses.length];
        Arrays.fill(dp, -1);

        return helper(houses, 0, dp);
    }
    public static int helper(int[] houses, int index, int[] dp){
        if(index>=houses.length){
            return 0;
        }
        if(dp[index] != -1){
            return dp[index];
        }
        int rob = houses[index] + helper(houses, index+2, dp);
        int skip = helper(houses, index, dp);

        dp[index] = Math.max(rob, skip);

        return  dp[index];
    }
}
