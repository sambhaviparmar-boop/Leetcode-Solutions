class Solution {

    public int fun(int[] cost , int n,  Integer[] dp){

        if(n <= 1) return cost[n];

        if(dp[n] != null) return dp[n];

        return dp[n] = cost[n] + Math.min(fun(cost , n-1 , dp) , fun(cost , n-2 , dp));

        
       
    }


    public int minCostClimbingStairs(int[] cost) {
        
        int n = cost.length;
        Integer[] dp = new Integer[n+1];
       return Math.min(fun(cost , n-1 , dp) , fun(cost , n-2 , dp));
    }
}