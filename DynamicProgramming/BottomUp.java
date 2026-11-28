package DynamicProgramming;

public class BottomUp {
    public static int fib(int n){
        int[] dp = new int[n];

        dp[0] = 0;
        dp[1] = 1;

        for(int i=2; i<n; i++){
            dp[i] = dp[n-1] + dp[n-2];
        }
        return dp[n-1];
    }
    public static void main(String[] args) {
        System.out.println(fib(5));
    }
}
